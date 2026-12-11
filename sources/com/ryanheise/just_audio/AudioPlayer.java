package com.ryanheise.just_audio;

import android.content.Context;
import android.media.audiofx.AudioEffect;
import android.media.audiofx.Equalizer;
import android.media.audiofx.LoudnessEnhancer;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.C0104C;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Metadata;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.Player;
import androidx.media3.common.Timeline;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.TrackSelectionParameters;
import androidx.media3.common.Tracks;
import androidx.media3.common.audio.AudioProcessor;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.DefaultDataSource;
import androidx.media3.datasource.DefaultHttpDataSource;
import androidx.media3.exoplayer.DefaultLivePlaybackSpeedControl;
import androidx.media3.exoplayer.DefaultLoadControl;
import androidx.media3.exoplayer.DefaultRenderersFactory;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.LivePlaybackSpeedControl;
import androidx.media3.exoplayer.LoadControl;
import androidx.media3.exoplayer.NoSampleRenderer;
import androidx.media3.exoplayer.Renderer;
import androidx.media3.exoplayer.RenderersFactory;
import androidx.media3.exoplayer.audio.AudioRendererEventListener;
import androidx.media3.exoplayer.audio.AudioSink;
import androidx.media3.exoplayer.audio.DefaultAudioSink;
import androidx.media3.exoplayer.dash.DashMediaSource;
import androidx.media3.exoplayer.hls.HlsMediaSource;
import androidx.media3.exoplayer.metadata.MetadataOutput;
import androidx.media3.exoplayer.rtsp.RtspHeaders;
import androidx.media3.exoplayer.source.ClippingMediaSource;
import androidx.media3.exoplayer.source.ConcatenatingMediaSource;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.source.ProgressiveMediaSource;
import androidx.media3.exoplayer.source.ShuffleOrder;
import androidx.media3.exoplayer.source.SilenceMediaSource;
import androidx.media3.exoplayer.text.TextOutput;
import androidx.media3.exoplayer.video.VideoRendererEventListener;
import androidx.media3.extractor.DefaultExtractorsFactory;
import androidx.media3.extractor.metadata.icy.IcyHeaders;
import androidx.media3.extractor.metadata.icy.IcyInfo;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.ryanheise.just_audio.AudioPlayer;
import com.zen.music.zenmusic.lossless.NativeAudioEngine;
import com.zen.music.zenmusic.lossless.SpatialAudioProcessor;
import com.zen.music.zenmusic.lossless.VocalRemoverAudioProcessor;
import com.zen.music.zenmusic.lossless.ZenNativePcmAudioProcessor;
import io.flutter.Log;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.editing.SpellCheckPlugin;
import io.flutter.plugins.firebase.analytics.Constants;
import io.flutter.plugins.urllauncher.WebViewActivity;
import io.ktor.http.LinkHeader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import org.json.JSONObject;
import p000.a73;
import p000.k61;
import p000.n32;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class AudioPlayer implements MethodChannel.MethodCallHandler, Player.Listener, MetadataOutput {
    public static final int ERROR_ABORT = 10000000;
    static final String TAG = "AudioPlayer";
    private static Random random = new Random();
    private TrackSelectionParameters.AudioOffloadPreferences audioOffloadPreferences;
    private Integer audioSessionId;
    private long bufferedPosition;
    private final Context context;
    private Integer currentIndex;
    private final BetterEventChannel dataEventChannel;
    private Integer errorCode;
    private String errorMessage;
    private final BetterEventChannel eventChannel;
    private IcyHeaders icyHeaders;
    private IcyInfo icyInfo;
    private LivePlaybackSpeedControl livePlaybackSpeedControl;
    private LoadControl loadControl;
    private final MethodChannel methodChannel;
    private ZenNativePcmAudioProcessor nativeProcessor;
    private boolean offloadSchedulingEnabled;
    private AudioAttributes pendingAudioAttributes;
    private Map<String, Object> pendingPlaybackEvent;
    private MethodChannel.Result playResult;
    private ExoPlayer player;
    private MethodChannel.Result prepareResult;
    private ProcessingState processingState;
    private List<Object> rawAudioEffects;
    private Long seekPos;
    private MethodChannel.Result seekResult;
    private long updatePosition;
    private long updateTime;
    private boolean useLazyPreparation;
    private Map<String, MediaSource> mediaSources = new HashMap();
    private List<AudioEffect> audioEffects = new ArrayList();
    private Map<String, AudioEffect> audioEffectsMap = new HashMap();
    private int lastPlaylistLength = 0;
    private final NativeAudioEngine nativeEngine = new NativeAudioEngine();
    private final Handler handler = new Handler(Looper.getMainLooper());
    private final Runnable bufferWatcher = new Runnable() { // from class: com.ryanheise.just_audio.AudioPlayer.1
        @Override // java.lang.Runnable
        public void run() {
            if (AudioPlayer.this.player == null) {
                return;
            }
            if (AudioPlayer.this.player.getBufferedPosition() != AudioPlayer.this.bufferedPosition) {
                AudioPlayer.this.broadcastImmediatePlaybackEvent();
            }
            int playbackState = AudioPlayer.this.player.getPlaybackState();
            if (playbackState == 2) {
                AudioPlayer.this.handler.postDelayed(this, 200L);
                return;
            }
            if (playbackState != 3) {
                return;
            }
            boolean playWhenReady = AudioPlayer.this.player.getPlayWhenReady();
            AudioPlayer audioPlayer = AudioPlayer.this;
            if (playWhenReady) {
                audioPlayer.handler.postDelayed(this, 500L);
            } else {
                audioPlayer.handler.postDelayed(this, 1000L);
            }
        }
    };

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public class ObserverRenderer extends NoSampleRenderer {
        private long lastPosUs = 0;
        private int consecutivePosCount = 0;

        public ObserverRenderer() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$render$0() {
            if (AudioPlayer.this.updatePositionIfChanged()) {
                AudioPlayer.this.broadcastImmediatePlaybackEvent();
            }
        }

        @Override // androidx.media3.exoplayer.Renderer
        public String getName() {
            return "ObserverRenderer";
        }

        @Override // androidx.media3.exoplayer.Renderer
        public void render(long j, long j2) {
            long j3 = this.lastPosUs;
            int i = this.consecutivePosCount;
            if (j == j3) {
                this.consecutivePosCount = i + 1;
            } else {
                if (i >= 3) {
                    AudioPlayer.this.handler.post(new k61(this, 7));
                }
                this.consecutivePosCount = 0;
            }
            this.lastPosUs = j;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public enum ProcessingState {
        idle,
        loading,
        buffering,
        ready,
        completed
    }

    public AudioPlayer(Context context, BinaryMessenger binaryMessenger, String str, Map<?, ?> map, List<Object> list, Map<?, ?> map2, Boolean bool, boolean z) {
        this.context = context;
        this.rawAudioEffects = list;
        this.offloadSchedulingEnabled = bool != null ? bool.booleanValue() : false;
        this.useLazyPreparation = z;
        if (map2 != null) {
            this.audioOffloadPreferences = new TrackSelectionParameters.AudioOffloadPreferences.Builder().setIsGaplessSupportRequired(((Boolean) map2.get("isGaplessSupportRequired")).booleanValue()).setIsSpeedChangeSupportRequired(((Boolean) map2.get("isSpeedChangeSupportRequired")).booleanValue()).setAudioOffloadMode(((Integer) map2.get("audioOffloadMode")).intValue()).build();
        } else {
            this.audioOffloadPreferences = new TrackSelectionParameters.AudioOffloadPreferences.Builder().setIsGaplessSupportRequired(!bool.booleanValue()).setIsSpeedChangeSupportRequired(!bool.booleanValue()).setAudioOffloadMode(bool.booleanValue() ? 1 : 0).build();
        }
        MethodChannel methodChannel = new MethodChannel(binaryMessenger, n32.m7632h("com.ryanheise.just_audio.methods.", str));
        this.methodChannel = methodChannel;
        methodChannel.setMethodCallHandler(this);
        this.eventChannel = new BetterEventChannel(binaryMessenger, n32.m7632h("com.ryanheise.just_audio.events.", str));
        this.dataEventChannel = new BetterEventChannel(binaryMessenger, n32.m7632h("com.ryanheise.just_audio.data.", str));
        this.processingState = ProcessingState.idle;
        if (map != null) {
            Map map3 = (Map) map.get("androidLoadControl");
            if (map3 != null) {
                DefaultLoadControl.Builder backBuffer = new DefaultLoadControl.Builder().setBufferDurationsMs((int) (getLong(map3.get("minBufferDuration")).longValue() / 1000), (int) (getLong(map3.get("maxBufferDuration")).longValue() / 1000), (int) (getLong(map3.get("bufferForPlaybackDuration")).longValue() / 1000), (int) (getLong(map3.get("bufferForPlaybackAfterRebufferDuration")).longValue() / 1000)).setPrioritizeTimeOverSizeThresholds(((Boolean) map3.get("prioritizeTimeOverSizeThresholds")).booleanValue()).setBackBuffer((int) (getLong(map3.get("backBufferDuration")).longValue() / 1000), false);
                if (map3.get("targetBufferBytes") != null) {
                    backBuffer.setTargetBufferBytes(((Integer) map3.get("targetBufferBytes")).intValue());
                }
                this.loadControl = backBuffer.build();
            }
            Map map4 = (Map) map.get("androidLivePlaybackSpeedControl");
            if (map4 != null) {
                this.livePlaybackSpeedControl = new DefaultLivePlaybackSpeedControl.Builder().setFallbackMinPlaybackSpeed((float) ((Double) map4.get("fallbackMinPlaybackSpeed")).doubleValue()).setFallbackMaxPlaybackSpeed((float) ((Double) map4.get("fallbackMaxPlaybackSpeed")).doubleValue()).setMinUpdateIntervalMs(getLong(map4.get("minUpdateInterval")).longValue() / 1000).setProportionalControlFactor((float) ((Double) map4.get("proportionalControlFactor")).doubleValue()).setMaxLiveOffsetErrorMsForUnitSpeed(getLong(map4.get("maxLiveOffsetErrorForUnitSpeed")).longValue() / 1000).setTargetLiveOffsetIncrementOnRebufferMs(getLong(map4.get("targetLiveOffsetIncrementOnRebuffer")).longValue() / 1000).setMinPossibleLiveOffsetSmoothingFactor((float) ((Double) map4.get("minPossibleLiveOffsetSmoothingFactor")).doubleValue()).build();
            }
        }
    }

    private void abortExistingConnection(boolean z) {
        sendError(ERROR_ABORT, "Connection aborted", null, z);
    }

    private void abortSeek() {
        MethodChannel.Result result = this.seekResult;
        if (result != null) {
            try {
                result.success(new HashMap());
            } catch (RuntimeException unused) {
            }
            this.seekResult = null;
            this.seekPos = null;
        }
    }

    private void audioEffectSetEnabled(String str, boolean z) {
        this.audioEffectsMap.get(str).setEnabled(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void broadcastImmediatePlaybackEvent() {
        enqueuePlaybackEvent();
        broadcastPendingPlaybackEvent();
    }

    private void broadcastPendingPlaybackEvent() {
        Map<String, Object> map = this.pendingPlaybackEvent;
        if (map != null) {
            this.eventChannel.success(map);
            this.pendingPlaybackEvent = null;
        }
    }

    private DataSource.Factory buildDataSourceFactory(Map<?, ?> map) {
        String userAgent;
        Map<String, String> mapCastToStringMap = castToStringMap(map);
        if (mapCastToStringMap != null) {
            userAgent = mapCastToStringMap.remove(RtspHeaders.USER_AGENT);
            if (userAgent == null) {
                userAgent = mapCastToStringMap.remove("user-agent");
            }
        } else {
            userAgent = null;
        }
        if (userAgent == null) {
            userAgent = Util.getUserAgent(this.context, "just_audio");
        }
        DefaultHttpDataSource.Factory readTimeoutMs = new DefaultHttpDataSource.Factory().setUserAgent(userAgent).setAllowCrossProtocolRedirects(true).setConnectTimeoutMs(15000).setReadTimeoutMs(15000);
        if (mapCastToStringMap != null && mapCastToStringMap.size() > 0) {
            readTimeoutMs.setDefaultRequestProperties(mapCastToStringMap);
        }
        return new DefaultDataSource.Factory(this.context, readTimeoutMs);
    }

    private DefaultExtractorsFactory buildExtractorsFactory(Map<?, ?> map) {
        boolean zBooleanValue;
        boolean zBooleanValue2;
        int iIntValue;
        Map map2;
        DefaultExtractorsFactory defaultExtractorsFactory = new DefaultExtractorsFactory();
        if (map == null || (map2 = (Map) map.get("androidExtractorOptions")) == null) {
            zBooleanValue = true;
            zBooleanValue2 = false;
            iIntValue = 0;
        } else {
            zBooleanValue = ((Boolean) map2.get("constantBitrateSeekingEnabled")).booleanValue();
            zBooleanValue2 = ((Boolean) map2.get("constantBitrateSeekingAlwaysEnabled")).booleanValue();
            iIntValue = ((Integer) map2.get("mp3Flags")).intValue();
        }
        defaultExtractorsFactory.setConstantBitrateSeekingEnabled(zBooleanValue);
        defaultExtractorsFactory.setConstantBitrateSeekingAlwaysEnabled(zBooleanValue2);
        defaultExtractorsFactory.setMp3ExtractorFlags(iIntValue);
        return defaultExtractorsFactory;
    }

    public static Map<String, String> castToStringMap(Map<?, ?> map) {
        if (map == null) {
            return null;
        }
        HashMap map2 = new HashMap();
        for (Object obj : map.keySet()) {
            map2.put((String) obj, (String) map.get(obj));
        }
        return map2;
    }

    private void clearAudioEffects() {
        Iterator<AudioEffect> it = this.audioEffects.iterator();
        while (it.hasNext()) {
            it.next().release();
            it.remove();
        }
        this.audioEffectsMap.clear();
    }

    private Map<String, Object> collectIcyMetadata() {
        HashMap map = new HashMap();
        if (this.icyInfo != null) {
            HashMap map2 = new HashMap();
            map2.put(LinkHeader.Parameters.Title, this.icyInfo.title);
            map2.put(WebViewActivity.URL_EXTRA, this.icyInfo.url);
            map.put("info", map2);
        }
        if (this.icyHeaders != null) {
            HashMap map3 = new HashMap();
            map3.put("bitrate", Integer.valueOf(this.icyHeaders.bitrate));
            map3.put("genre", this.icyHeaders.genre);
            map3.put("name", this.icyHeaders.name);
            map3.put("metadataInterval", Integer.valueOf(this.icyHeaders.metadataInterval));
            map3.put(WebViewActivity.URL_EXTRA, this.icyHeaders.url);
            map3.put("isPublic", Boolean.valueOf(this.icyHeaders.isPublic));
            map.put("headers", map3);
        }
        return map;
    }

    private void completeSeek() {
        this.seekPos = null;
        this.seekResult.success(new HashMap());
        this.seekResult = null;
    }

    private ConcatenatingMediaSource concatenating(Object obj) {
        return (ConcatenatingMediaSource) this.mediaSources.get((String) obj);
    }

    private Map<String, Object> createPlaybackEvent() {
        HashMap map = new HashMap();
        Long lValueOf = getDuration() == C0104C.TIME_UNSET ? null : Long.valueOf(getDuration() * 1000);
        ExoPlayer exoPlayer = this.player;
        this.bufferedPosition = exoPlayer != null ? exoPlayer.getBufferedPosition() : 0L;
        map.put("processingState", Integer.valueOf(this.processingState.ordinal()));
        map.put("updatePosition", Long.valueOf(this.updatePosition * 1000));
        map.put("updateTime", Long.valueOf(this.updateTime));
        map.put("bufferedPosition", Long.valueOf(Math.max(this.updatePosition, this.bufferedPosition) * 1000));
        map.put("icyMetadata", collectIcyMetadata());
        map.put("duration", lValueOf);
        map.put("currentIndex", this.currentIndex);
        map.put("androidAudioSessionId", this.audioSessionId);
        map.put("errorCode", this.errorCode);
        map.put("errorMessage", this.errorMessage);
        return map;
    }

    private AudioEffect decodeAudioEffect(Object obj, int i) {
        Map map = (Map) obj;
        String str = (String) map.get("type");
        str.getClass();
        if (str.equals("AndroidEqualizer")) {
            return new Equalizer(0, i);
        }
        if (!str.equals("AndroidLoudnessEnhancer")) {
            a73.m205p(map.get("type"), "Unknown AudioEffect type: ");
            return null;
        }
        int iRound = (int) Math.round(((Double) map.get("targetGain")).doubleValue() * 100.0d);
        LoudnessEnhancer loudnessEnhancer = new LoudnessEnhancer(i);
        loudnessEnhancer.setTargetGain(iRound);
        return loudnessEnhancer;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private MediaSource decodeAudioSource(Object obj) {
        HashMap map;
        Map map2 = (Map) obj;
        String str = (String) map2.get(TtmlNode.ATTR_ID);
        String str2 = (String) map2.get("type");
        str2.getClass();
        byte b = -1;
        switch (str2.hashCode()) {
            case -445916622:
                if (str2.equals("concatenating")) {
                    b = 0;
                }
                break;
            case 103407:
                if (str2.equals("hls")) {
                    b = 1;
                }
                break;
            case 3075986:
                if (str2.equals("dash")) {
                    b = 2;
                }
                break;
            case 349937342:
                if (str2.equals("looping")) {
                    b = 3;
                }
                break;
            case 918617282:
                if (str2.equals("clipping")) {
                    b = 4;
                }
                break;
            case 1131547531:
                if (str2.equals("progressive")) {
                    b = 5;
                }
                break;
            case 2092627105:
                if (str2.equals("silence")) {
                    b = 6;
                }
                break;
        }
        String str3 = null;
        HashMap map3 = null;
        str3 = null;
        switch (b) {
            case 0:
                return new ConcatenatingMediaSource(false, ((Boolean) map2.get("useLazyPreparation")).booleanValue(), decodeShuffleOrder((List) mapGet(map2, "shuffleOrder")), getAudioSourcesArray(map2.get("children")));
            case 1:
                return new HlsMediaSource.Factory(buildDataSourceFactory((Map) mapGet(map2, "headers"))).createMediaSource(new MediaItem.Builder().setUri(Uri.parse((String) map2.get("uri"))).setMimeType(MimeTypes.APPLICATION_M3U8).build());
            case 2:
                return new DashMediaSource.Factory(buildDataSourceFactory((Map) mapGet(map2, "headers"))).createMediaSource(new MediaItem.Builder().setUri(Uri.parse((String) map2.get("uri"))).setMimeType(MimeTypes.APPLICATION_MPD).setTag(str).build());
            case 3:
                Integer num = (Integer) map2.get("count");
                MediaSource audioSource = getAudioSource(map2.get("child"));
                int iIntValue = num.intValue();
                MediaSource[] mediaSourceArr = new MediaSource[iIntValue];
                for (int i = 0; i < iIntValue; i++) {
                    mediaSourceArr[i] = audioSource;
                }
                return new ConcatenatingMediaSource(mediaSourceArr);
            case 4:
                Long l = getLong(map2.get(TtmlNode.START));
                Long l2 = getLong(map2.get(TtmlNode.END));
                return new ClippingMediaSource(getAudioSource(map2.get("child")), l != null ? l.longValue() : 0L, l2 != null ? l2.longValue() : Long.MIN_VALUE);
            case 5:
                Map<String, String> mapCastToStringMap = castToStringMap((Map) mapGet(map2, "headers"));
                HashMap map4 = mapCastToStringMap == null ? new HashMap() : new HashMap(mapCastToStringMap);
                Object objRemove = map4.remove("x-zen-drm");
                if (!(objRemove instanceof String) || ((String) objRemove).isEmpty()) {
                    map = null;
                } else {
                    try {
                        JSONObject jSONObject = new JSONObject((String) objRemove);
                        String strOptString = jSONObject.isNull("licenseUri") ? null : jSONObject.optString("licenseUri");
                        try {
                            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("headers");
                            if (jSONObjectOptJSONObject != null) {
                                map = new HashMap();
                                try {
                                    Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                                    while (itKeys.hasNext()) {
                                        String next = itKeys.next();
                                        map.put(next, jSONObjectOptJSONObject.isNull(next) ? "" : jSONObjectOptJSONObject.optString(next));
                                        break;
                                    }
                                    map3 = map;
                                } catch (Exception e) {
                                    e = e;
                                    str3 = strOptString;
                                    Log.m5017w(TAG, "ZenDrm: failed to parse x-zen-drm marker", e);
                                }
                            }
                            map = map3;
                            str3 = strOptString;
                        } catch (Exception e2) {
                            e = e2;
                            map = null;
                        }
                    } catch (Exception e3) {
                        e = e3;
                        map = null;
                    }
                }
                MediaItem.Builder tag = new MediaItem.Builder().setUri(Uri.parse((String) map2.get("uri"))).setTag(str);
                if (str3 != null && !str3.isEmpty()) {
                    MediaItem.DrmConfiguration.Builder licenseUri = new MediaItem.DrmConfiguration.Builder(C0104C.WIDEVINE_UUID).setLicenseUri(Uri.parse(str3));
                    if (map != null && !map.isEmpty()) {
                        licenseUri.setLicenseRequestHeaders(map);
                    }
                    tag.setDrmConfiguration(licenseUri.build());
                }
                return new ProgressiveMediaSource.Factory(buildDataSourceFactory(map4), buildExtractorsFactory((Map) mapGet(map2, "options"))).createMediaSource(tag.build());
            case 6:
                return new SilenceMediaSource.Factory().setDurationUs(getLong(map2.get("duration")).longValue()).setTag(str).createMediaSource();
            default:
                a73.m205p(map2.get("type"), "Unknown AudioSource type: ");
                return null;
        }
    }

    private ShuffleOrder decodeShuffleOrder(List<Integer> list) {
        int size = list.size();
        int[] iArr = new int[size];
        for (int i = 0; i < size; i++) {
            iArr[i] = list.get(i).intValue();
        }
        return new ShuffleOrder.DefaultShuffleOrder(iArr, random.nextLong());
    }

    private void enqueuePlaybackEvent() {
        this.pendingPlaybackEvent = createPlaybackEvent();
    }

    private void ensurePlayerInitialized() {
        if (this.player == null) {
            ExoPlayer.Builder builder = new ExoPlayer.Builder(this.context, new RenderersFactory() { // from class: eg
                @Override // androidx.media3.exoplayer.RenderersFactory
                public final Renderer[] createRenderers(Handler handler, VideoRendererEventListener videoRendererEventListener, AudioRendererEventListener audioRendererEventListener, TextOutput textOutput, MetadataOutput metadataOutput) {
                    return this.f4304a.lambda$ensurePlayerInitialized$3(handler, videoRendererEventListener, audioRendererEventListener, textOutput, metadataOutput);
                }
            });
            builder.setUseLazyPreparation(this.useLazyPreparation);
            LoadControl loadControl = this.loadControl;
            if (loadControl != null) {
                builder.setLoadControl(loadControl);
            }
            LivePlaybackSpeedControl livePlaybackSpeedControl = this.livePlaybackSpeedControl;
            if (livePlaybackSpeedControl != null) {
                builder.setLivePlaybackSpeedControl(livePlaybackSpeedControl);
            }
            ExoPlayer exoPlayerBuild = builder.build();
            this.player = exoPlayerBuild;
            exoPlayerBuild.setTrackSelectionParameters(exoPlayerBuild.getTrackSelectionParameters().buildUpon().setAudioOffloadPreferences(this.audioOffloadPreferences).build());
            setAudioSessionId(this.player.getAudioSessionId());
            this.player.addListener(this);
        }
    }

    private Map<String, Object> equalizerAudioEffectGetParameters() {
        Equalizer equalizer = (Equalizer) this.audioEffectsMap.get("AndroidEqualizer");
        ArrayList arrayList = new ArrayList();
        for (short s = 0; s < equalizer.getNumberOfBands(); s = (short) (s + 1)) {
            arrayList.add(mapOf("index", Short.valueOf(s), "lowerFrequency", Double.valueOf(((double) equalizer.getBandFreqRange(s)[0]) / 1000.0d), "upperFrequency", Double.valueOf(((double) equalizer.getBandFreqRange(s)[1]) / 1000.0d), "centerFrequency", Double.valueOf(((double) equalizer.getCenterFreq(s)) / 1000.0d), "gain", Double.valueOf(((double) equalizer.getBandLevel(s)) / 100.0d)));
        }
        return mapOf(Constants.PARAMETERS, mapOf("minDecibels", Double.valueOf(((double) equalizer.getBandLevelRange()[0]) / 100.0d), "maxDecibels", Double.valueOf(((double) equalizer.getBandLevelRange()[1]) / 100.0d), "bands", arrayList));
    }

    private void equalizerBandSetGain(int i, double d) {
        ((Equalizer) this.audioEffectsMap.get("AndroidEqualizer")).setBandLevel((short) i, (short) Math.round(d * 100.0d));
    }

    private MediaSource getAudioSource(Object obj) {
        Map map = (Map) obj;
        String str = (String) map.get(TtmlNode.ATTR_ID);
        MediaSource mediaSource = this.mediaSources.get(str);
        if (mediaSource != null) {
            return mediaSource;
        }
        MediaSource mediaSourceDecodeAudioSource = decodeAudioSource(map);
        this.mediaSources.put(str, mediaSourceDecodeAudioSource);
        return mediaSourceDecodeAudioSource;
    }

    private List<MediaSource> getAudioSources(Object obj) {
        if (!(obj instanceof List)) {
            throw new RuntimeException("List expected: " + obj);
        }
        List list = (List) obj;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            arrayList.add(getAudioSource(list.get(i)));
        }
        return arrayList;
    }

    private MediaSource[] getAudioSourcesArray(Object obj) {
        List<MediaSource> audioSources = getAudioSources(obj);
        MediaSource[] mediaSourceArr = new MediaSource[audioSources.size()];
        audioSources.toArray(mediaSourceArr);
        return mediaSourceArr;
    }

    private long getCurrentPosition() {
        ProcessingState processingState = this.processingState;
        if (processingState != ProcessingState.idle && processingState != ProcessingState.loading) {
            Long l = this.seekPos;
            return (l == null || l.longValue() == C0104C.TIME_UNSET) ? this.player.getCurrentPosition() : this.seekPos.longValue();
        }
        long currentPosition = this.player.getCurrentPosition();
        if (currentPosition < 0) {
            return 0L;
        }
        return currentPosition;
    }

    private long getDuration() {
        ExoPlayer exoPlayer;
        ProcessingState processingState = this.processingState;
        return (processingState == ProcessingState.idle || processingState == ProcessingState.loading || (exoPlayer = this.player) == null) ? C0104C.TIME_UNSET : exoPlayer.getDuration();
    }

    public static Long getLong(Object obj) {
        return (obj == null || (obj instanceof Long)) ? (Long) obj : Long.valueOf(((Integer) obj).intValue());
    }

    private String getLowerCaseExtension(Uri uri) {
        String fragment = uri.getFragment();
        if (fragment == null || !fragment.contains(".")) {
            fragment = uri.getPath();
        }
        return fragment.replaceAll("^.*\\.", "").toLowerCase();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Renderer[] lambda$ensurePlayerInitialized$3(Handler handler, VideoRendererEventListener videoRendererEventListener, AudioRendererEventListener audioRendererEventListener, TextOutput textOutput, MetadataOutput metadataOutput) {
        Renderer[] rendererArrCreateRenderers = new DefaultRenderersFactory(this.context) { // from class: com.ryanheise.just_audio.AudioPlayer.2
            @Override // androidx.media3.exoplayer.DefaultRenderersFactory
            public AudioSink buildAudioSink(Context context, boolean z, boolean z2) {
                if (AudioPlayer.this.nativeEngine.isAvailable()) {
                    try {
                        AudioPlayer.this.nativeProcessor = new ZenNativePcmAudioProcessor(AudioPlayer.this.nativeEngine);
                        DefaultAudioSink defaultAudioSinkBuild = new DefaultAudioSink.Builder(context).setEnableFloatOutput(z).setEnableAudioTrackPlaybackParams(z2).setAudioProcessors(new AudioProcessor[]{AudioPlayer.this.nativeProcessor, new VocalRemoverAudioProcessor(), new SpatialAudioProcessor()}).build();
                        Log.m5012i(AudioPlayer.TAG, "ZenNative: native DSP processor attached to audio sink");
                        return defaultAudioSinkBuild;
                    } catch (Throwable th) {
                        Log.m5017w(AudioPlayer.TAG, "ZenNative: native sink build failed; using default", th);
                        AudioPlayer.this.nativeProcessor = null;
                    }
                } else {
                    Log.m5016w(AudioPlayer.TAG, "ZenNative: engine unavailable; stock sink (playback unaffected)");
                }
                return new DefaultAudioSink.Builder(context).setEnableFloatOutput(z).setEnableAudioTrackPlaybackParams(z2).setAudioProcessors(new AudioProcessor[]{new VocalRemoverAudioProcessor(), new SpatialAudioProcessor()}).build();
            }
        }.createRenderers(handler, videoRendererEventListener, audioRendererEventListener, textOutput, metadataOutput);
        Renderer[] rendererArr = (Renderer[]) Arrays.copyOf(rendererArrCreateRenderers, rendererArrCreateRenderers.length + 1);
        rendererArr[rendererArrCreateRenderers.length] = new ObserverRenderer();
        return rendererArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onMethodCall$0(MethodChannel.Result result) {
        result.success(new HashMap());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onMethodCall$1(MethodChannel.Result result) {
        result.success(new HashMap());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onMethodCall$2(MethodChannel.Result result) {
        result.success(new HashMap());
    }

    private void load(List<MediaSource> list, ShuffleOrder shuffleOrder, long j, Integer num, MethodChannel.Result result) {
        this.currentIndex = Integer.valueOf(num != null ? num.intValue() : 0);
        int iOrdinal = this.processingState.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                this.player.stop();
            } else {
                abortExistingConnection(false);
                this.player.stop();
            }
        }
        this.prepareResult = result;
        updatePosition();
        this.processingState = ProcessingState.loading;
        this.errorCode = null;
        this.errorMessage = null;
        enqueuePlaybackEvent();
        this.player.setMediaSources(list, num != null ? num.intValue() : 0, j);
        this.player.setShuffleOrder(shuffleOrder);
        this.player.prepare();
    }

    private void loudnessEnhancerSetTargetGain(double d) {
        ((LoudnessEnhancer) this.audioEffectsMap.get("AndroidLoudnessEnhancer")).setTargetGain((int) Math.round(d * 100.0d));
    }

    public static <T> T mapGet(Object obj, String str) {
        if (obj instanceof Map) {
            return (T) ((Map) obj).get(str);
        }
        return null;
    }

    public static Map<String, Object> mapOf(Object... objArr) {
        HashMap map = new HashMap();
        for (int i = 0; i < objArr.length; i += 2) {
            map.put((String) objArr[i], objArr[i + 1]);
        }
        return map;
    }

    private void sendError(int i, String str, Object obj, boolean z) {
        this.eventChannel.error(String.valueOf(i), str, obj);
        this.errorCode = Integer.valueOf(i);
        this.errorMessage = str;
        if (z) {
            this.processingState = ProcessingState.idle;
        }
        broadcastImmediatePlaybackEvent();
        MethodChannel.Result result = this.prepareResult;
        if (result != null) {
            result.error(String.valueOf(i), str, obj);
            this.prepareResult = null;
        }
    }

    private void setAudioAttributes(int i, int i2, int i3) {
        AudioAttributes.Builder builder = new AudioAttributes.Builder();
        builder.setContentType(i);
        builder.setFlags(i2);
        builder.setUsage(i3);
        AudioAttributes audioAttributesBuild = builder.build();
        if (this.processingState == ProcessingState.loading) {
            this.pendingAudioAttributes = audioAttributesBuild;
        } else {
            this.player.setAudioAttributes(audioAttributesBuild, false);
        }
    }

    private void setAudioSessionId(int i) {
        if (i == 0) {
            this.audioSessionId = null;
        } else {
            this.audioSessionId = Integer.valueOf(i);
        }
        clearAudioEffects();
        if (this.audioSessionId != null) {
            for (Object obj : this.rawAudioEffects) {
                Map map = (Map) obj;
                AudioEffect audioEffectDecodeAudioEffect = decodeAudioEffect(obj, this.audioSessionId.intValue());
                if (((Boolean) map.get("enabled")).booleanValue()) {
                    audioEffectDecodeAudioEffect.setEnabled(true);
                }
                this.audioEffects.add(audioEffectDecodeAudioEffect);
                this.audioEffectsMap.put((String) map.get("type"), audioEffectDecodeAudioEffect);
            }
        }
        enqueuePlaybackEvent();
    }

    private void setShuffleOrder(Object obj) {
        Map map = (Map) obj;
        MediaSource mediaSource = this.mediaSources.get((String) mapGet(map, TtmlNode.ATTR_ID));
        if (mediaSource == null) {
            return;
        }
        String str = (String) mapGet(map, "type");
        str.getClass();
        if (!str.equals("concatenating")) {
            if (str.equals("looping")) {
                setShuffleOrder(mapGet(map, "child"));
            }
        } else {
            ((ConcatenatingMediaSource) mediaSource).setShuffleOrder(decodeShuffleOrder((List) mapGet(map, "shuffleOrder")));
            Iterator it = ((List) mapGet(map, "children")).iterator();
            while (it.hasNext()) {
                setShuffleOrder(it.next());
            }
        }
    }

    private void startWatchingBuffer() {
        this.handler.removeCallbacks(this.bufferWatcher);
        this.handler.post(this.bufferWatcher);
    }

    private boolean updateCurrentIndex() {
        Integer numValueOf = Integer.valueOf(this.player.getCurrentMediaItemIndex());
        if (numValueOf.equals(this.currentIndex)) {
            return false;
        }
        this.currentIndex = numValueOf;
        return true;
    }

    private void updatePosition() {
        this.updatePosition = getCurrentPosition();
        this.updateTime = System.currentTimeMillis();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean updatePositionIfChanged() {
        ExoPlayer exoPlayer = this.player;
        if (exoPlayer == null) {
            return false;
        }
        if (!(exoPlayer.getPlayWhenReady() && this.processingState == ProcessingState.ready) && getCurrentPosition() == this.updatePosition) {
            return false;
        }
        this.updatePosition = getCurrentPosition();
        this.updateTime = System.currentTimeMillis();
        return true;
    }

    public void dispose() {
        if (this.processingState == ProcessingState.loading) {
            abortExistingConnection(true);
        }
        MethodChannel.Result result = this.playResult;
        if (result != null) {
            result.success(new HashMap());
            this.playResult = null;
        }
        this.mediaSources.clear();
        clearAudioEffects();
        ExoPlayer exoPlayer = this.player;
        if (exoPlayer != null) {
            exoPlayer.release();
            this.player = null;
            this.processingState = ProcessingState.idle;
            broadcastImmediatePlaybackEvent();
        }
        ZenNativePcmAudioProcessor zenNativePcmAudioProcessor = this.nativeProcessor;
        if (zenNativePcmAudioProcessor != null) {
            try {
                zenNativePcmAudioProcessor.reset();
            } catch (Throwable th) {
                Log.m5017w(TAG, "ZenNative: processor release failed", th);
            }
            this.nativeProcessor = null;
        }
        try {
            this.nativeEngine.close();
        } catch (Throwable th2) {
            Log.m5017w(TAG, "ZenNative: engine close failed", th2);
        }
        ZenNativePcmAudioProcessor zenNativePcmAudioProcessor2 = this.nativeProcessor;
        if (zenNativePcmAudioProcessor2 != null) {
            try {
                zenNativePcmAudioProcessor2.reset();
            } catch (Throwable th3) {
                Log.m5017w(TAG, "ZenNative: processor release failed", th3);
            }
            this.nativeProcessor = null;
        }
        try {
            this.nativeEngine.close();
        } catch (Throwable th4) {
            Log.m5017w(TAG, "ZenNative: engine close failed", th4);
        }
        this.eventChannel.endOfStream();
        this.dataEventChannel.endOfStream();
    }

    @Override // androidx.media3.common.Player.Listener
    public void onAudioSessionIdChanged(int i) {
        setAudioSessionId(i);
        broadcastPendingPlaybackEvent();
    }

    @Override // androidx.media3.common.Player.Listener
    public void onMetadata(Metadata metadata) {
        for (int i = 0; i < metadata.length(); i++) {
            Metadata.Entry entry = metadata.get(i);
            if (entry instanceof IcyInfo) {
                this.icyInfo = (IcyInfo) entry;
                broadcastImmediatePlaybackEvent();
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:102:0x042f A[Catch: all -> 0x0050, Exception -> 0x0053, IllegalStateException -> 0x0056, Merged into TryCatch #0 {all -> 0x0050, IllegalStateException -> 0x0056, Exception -> 0x0053, blocks: (B:3:0x000e, B:7:0x0029, B:9:0x0031, B:16:0x0059, B:18:0x0061, B:19:0x006b, B:21:0x0073, B:22:0x007c, B:24:0x0084, B:25:0x008e, B:27:0x0096, B:28:0x00b0, B:30:0x00b8, B:31:0x00d2, B:33:0x00da, B:36:0x00ea, B:37:0x011c, B:38:0x015a, B:40:0x0162, B:43:0x0172, B:44:0x01a4, B:45:0x01e1, B:47:0x01e9, B:48:0x0203, B:50:0x020b, B:51:0x0218, B:53:0x0220, B:57:0x023e, B:56:0x0238, B:58:0x0243, B:60:0x024b, B:61:0x0250, B:63:0x0258, B:68:0x0299, B:67:0x0291, B:69:0x029e, B:71:0x02a6, B:72:0x02bf, B:74:0x02c7, B:75:0x02f8, B:77:0x0300, B:78:0x0319, B:80:0x0321, B:81:0x032b, B:83:0x0333, B:84:0x0344, B:86:0x034c, B:88:0x0358, B:89:0x0388, B:90:0x03c2, B:92:0x03ca, B:93:0x03e0, B:95:0x03e8, B:98:0x03f7, B:99:0x0403, B:101:0x040b, B:102:0x042f, B:105:0x0436, B:107:0x0450), top: B:112:0x000e }, TRY_LEAVE] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public void onMethodCall(MethodCall methodCall, final MethodChannel.Result result) {
        ensurePlayerInitialized();
        try {
            String str = methodCall.method;
            Object[] objArr = 0;
            final int i = 1;
            switch (str.hashCode()) {
                case -2058172951:
                    if (!str.equals("androidEqualizerBandSetGain")) {
                        result.notImplemented();
                    } else {
                        equalizerBandSetGain(((Integer) methodCall.argument("bandIndex")).intValue(), ((Double) methodCall.argument("gain")).doubleValue());
                        result.success(new HashMap());
                    }
                    break;
                case -1987605894:
                    if (!str.equals("setShuffleMode")) {
                        result.notImplemented();
                    } else {
                        setShuffleModeEnabled(((Integer) methodCall.argument("shuffleMode")).intValue() == 1);
                        result.success(new HashMap());
                    }
                    break;
                case -1875704736:
                    if (!str.equals("setSkipSilence")) {
                        result.notImplemented();
                    } else {
                        setSkipSilenceEnabled(((Boolean) methodCall.argument("enabled")).booleanValue());
                        result.success(new HashMap());
                    }
                    break;
                case -1540835818:
                    if (!str.equals("concatenatingInsertAll")) {
                        result.notImplemented();
                    } else if (((String) methodCall.argument(TtmlNode.ATTR_ID)).length() != 0) {
                        ConcatenatingMediaSource concatenatingMediaSourceConcatenating = concatenating(methodCall.argument(TtmlNode.ATTR_ID));
                        int iIntValue = ((Integer) methodCall.argument("index")).intValue();
                        List<MediaSource> audioSources = getAudioSources(methodCall.argument("children"));
                        Handler handler = this.handler;
                        final Object[] objArr2 = objArr == true ? 1 : 0;
                        concatenatingMediaSourceConcatenating.addMediaSources(iIntValue, audioSources, handler, new Runnable() { // from class: dg
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i2 = objArr2;
                                MethodChannel.Result result2 = result;
                                switch (i2) {
                                    case 0:
                                        AudioPlayer.lambda$onMethodCall$0(result2);
                                        break;
                                    case 1:
                                        AudioPlayer.lambda$onMethodCall$1(result2);
                                        break;
                                    default:
                                        AudioPlayer.lambda$onMethodCall$2(result2);
                                        break;
                                }
                            }
                        });
                        concatenating(methodCall.argument(TtmlNode.ATTR_ID)).setShuffleOrder(decodeShuffleOrder((List) methodCall.argument("shuffleOrder")));
                    } else {
                        this.player.addMediaSources(((Integer) methodCall.argument("index")).intValue(), getAudioSources(methodCall.argument("children")));
                        this.player.setShuffleOrder(decodeShuffleOrder((List) methodCall.argument("shuffleOrder")));
                        result.success(new HashMap());
                    }
                    break;
                case -1484304041:
                    if (!str.equals("setShuffleOrder")) {
                        result.notImplemented();
                    } else {
                        setShuffleOrder(methodCall.argument("audioSource"));
                        result.success(new HashMap());
                    }
                    break;
                case -704119678:
                    if (!str.equals("setCanUseNetworkResourcesForLiveStreamingWhilePaused")) {
                        result.notImplemented();
                    } else {
                        result.success(new HashMap());
                    }
                    break;
                case -345307082:
                    if (!str.equals("androidLoudnessEnhancerSetTargetGain")) {
                        result.notImplemented();
                    } else {
                        loudnessEnhancerSetTargetGain(((Double) methodCall.argument("targetGain")).doubleValue());
                        result.success(new HashMap());
                    }
                    break;
                case -104999328:
                    if (!str.equals("setAndroidAudioAttributes")) {
                        result.notImplemented();
                    } else {
                        setAudioAttributes(((Integer) methodCall.argument("contentType")).intValue(), ((Integer) methodCall.argument("flags")).intValue(), ((Integer) methodCall.argument("usage")).intValue());
                        result.success(new HashMap());
                    }
                    break;
                case -48357143:
                    if (!str.equals("setLoopMode")) {
                        result.notImplemented();
                    } else {
                        setLoopMode(((Integer) methodCall.argument("loopMode")).intValue());
                        result.success(new HashMap());
                    }
                    break;
                case 3327206:
                    if (!str.equals("load")) {
                        result.notImplemented();
                    } else {
                        Long l = getLong(methodCall.argument("initialPosition"));
                        Integer num = (Integer) methodCall.argument("initialIndex");
                        Map map = (Map) methodCall.argument("audioSource");
                        load(Arrays.asList(getAudioSourcesArray(map.get("children"))), decodeShuffleOrder((List) mapGet(map, "shuffleOrder")), l == null ? C0104C.TIME_UNSET : l.longValue() / 1000, num, result);
                    }
                    break;
                case 3443508:
                    if (!str.equals("play")) {
                        result.notImplemented();
                    } else {
                        play(result);
                    }
                    break;
                case 3526264:
                    if (!str.equals("seek")) {
                        result.notImplemented();
                    } else {
                        Long l2 = getLong(methodCall.argument("position"));
                        seek(l2 == null ? C0104C.TIME_UNSET : l2.longValue() / 1000, (Integer) methodCall.argument("index"), result);
                    }
                    break;
                case 106440182:
                    if (!str.equals("pause")) {
                        result.notImplemented();
                    } else {
                        pause();
                        result.success(new HashMap());
                    }
                    break;
                case 670514716:
                    if (!str.equals("setVolume")) {
                        result.notImplemented();
                    } else {
                        setVolume((float) ((Double) methodCall.argument("volume")).doubleValue());
                        result.success(new HashMap());
                    }
                    break;
                case 845471111:
                    if (!str.equals("concatenatingRemoveRange")) {
                        result.notImplemented();
                    } else if (((String) methodCall.argument(TtmlNode.ATTR_ID)).length() != 0) {
                        concatenating(methodCall.argument(TtmlNode.ATTR_ID)).removeMediaSourceRange(((Integer) methodCall.argument(SpellCheckPlugin.START_INDEX_KEY)).intValue(), ((Integer) methodCall.argument(SpellCheckPlugin.END_INDEX_KEY)).intValue(), this.handler, new Runnable() { // from class: dg
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i2 = i;
                                MethodChannel.Result result2 = result;
                                switch (i2) {
                                    case 0:
                                        AudioPlayer.lambda$onMethodCall$0(result2);
                                        break;
                                    case 1:
                                        AudioPlayer.lambda$onMethodCall$1(result2);
                                        break;
                                    default:
                                        AudioPlayer.lambda$onMethodCall$2(result2);
                                        break;
                                }
                            }
                        });
                        concatenating(methodCall.argument(TtmlNode.ATTR_ID)).setShuffleOrder(decodeShuffleOrder((List) methodCall.argument("shuffleOrder")));
                    } else {
                        this.player.removeMediaItems(((Integer) methodCall.argument(SpellCheckPlugin.START_INDEX_KEY)).intValue(), ((Integer) methodCall.argument(SpellCheckPlugin.END_INDEX_KEY)).intValue());
                        this.player.setShuffleOrder(decodeShuffleOrder((List) methodCall.argument("shuffleOrder")));
                        result.success(new HashMap());
                    }
                    break;
                case 986980643:
                    if (!str.equals("concatenatingMove")) {
                        result.notImplemented();
                    } else if (((String) methodCall.argument(TtmlNode.ATTR_ID)).length() != 0) {
                        final int i2 = 2;
                        concatenating(methodCall.argument(TtmlNode.ATTR_ID)).moveMediaSource(((Integer) methodCall.argument("currentIndex")).intValue(), ((Integer) methodCall.argument("newIndex")).intValue(), this.handler, new Runnable() { // from class: dg
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i3 = i2;
                                MethodChannel.Result result2 = result;
                                switch (i3) {
                                    case 0:
                                        AudioPlayer.lambda$onMethodCall$0(result2);
                                        break;
                                    case 1:
                                        AudioPlayer.lambda$onMethodCall$1(result2);
                                        break;
                                    default:
                                        AudioPlayer.lambda$onMethodCall$2(result2);
                                        break;
                                }
                            }
                        });
                        concatenating(methodCall.argument(TtmlNode.ATTR_ID)).setShuffleOrder(decodeShuffleOrder((List) methodCall.argument("shuffleOrder")));
                    } else {
                        this.player.moveMediaItem(((Integer) methodCall.argument("currentIndex")).intValue(), ((Integer) methodCall.argument("newIndex")).intValue());
                        this.player.setShuffleOrder(decodeShuffleOrder((List) methodCall.argument("shuffleOrder")));
                        result.success(new HashMap());
                    }
                    break;
                case 1401390078:
                    if (!str.equals("setPitch")) {
                        result.notImplemented();
                    } else {
                        setPitch((float) ((Double) methodCall.argument("pitch")).doubleValue());
                        result.success(new HashMap());
                    }
                    break;
                case 1404354821:
                    if (!str.equals("setSpeed")) {
                        result.notImplemented();
                    } else {
                        setSpeed((float) ((Double) methodCall.argument("speed")).doubleValue());
                        result.success(new HashMap());
                    }
                    break;
                case 1454606831:
                    if (!str.equals("setPreferredPeakBitRate")) {
                        result.notImplemented();
                    } else {
                        result.success(new HashMap());
                    }
                    break;
                case 1624925565:
                    if (!str.equals("androidEqualizerGetParameters")) {
                        result.notImplemented();
                    } else {
                        result.success(equalizerAudioEffectGetParameters());
                    }
                    break;
                case 1631191096:
                    if (!str.equals("setAutomaticallyWaitsToMinimizeStalling")) {
                        result.notImplemented();
                    } else {
                        result.success(new HashMap());
                    }
                    break;
                case 2117606630:
                    if (!str.equals("audioEffectSetEnabled")) {
                        result.notImplemented();
                    } else {
                        audioEffectSetEnabled((String) methodCall.argument("type"), ((Boolean) methodCall.argument("enabled")).booleanValue());
                        result.success(new HashMap());
                    }
                    break;
                default:
                    result.notImplemented();
                    break;
            }
        } catch (IllegalStateException e) {
            e.printStackTrace();
            result.error("Illegal state: " + e.getMessage(), e.toString(), null);
        } catch (Exception e2) {
            e2.printStackTrace();
            result.error("Error: " + e2, e2.toString(), null);
        } finally {
            broadcastPendingPlaybackEvent();
        }
    }

    @Override // androidx.media3.common.Player.Listener
    public void onPlaybackStateChanged(int i) {
        if (i == 2) {
            updatePositionIfChanged();
            ProcessingState processingState = this.processingState;
            ProcessingState processingState2 = ProcessingState.buffering;
            if (processingState != processingState2 && processingState != ProcessingState.loading) {
                this.processingState = processingState2;
                this.errorCode = null;
                this.errorMessage = null;
                broadcastImmediatePlaybackEvent();
            }
            startWatchingBuffer();
            return;
        }
        if (i == 3) {
            if (this.player.getPlayWhenReady()) {
                updatePosition();
            }
            this.processingState = ProcessingState.ready;
            this.errorCode = null;
            this.errorMessage = null;
            broadcastImmediatePlaybackEvent();
            if (this.prepareResult != null) {
                HashMap map = new HashMap();
                map.put("duration", getDuration() == C0104C.TIME_UNSET ? null : Long.valueOf(getDuration() * 1000));
                this.prepareResult.success(map);
                this.prepareResult = null;
                AudioAttributes audioAttributes = this.pendingAudioAttributes;
                if (audioAttributes != null) {
                    this.player.setAudioAttributes(audioAttributes, false);
                    this.pendingAudioAttributes = null;
                }
            }
            if (this.seekResult != null) {
                completeSeek();
                return;
            }
            return;
        }
        if (i != 4) {
            return;
        }
        ProcessingState processingState3 = this.processingState;
        ProcessingState processingState4 = ProcessingState.completed;
        if (processingState3 != processingState4) {
            updatePosition();
            this.processingState = processingState4;
            this.errorCode = null;
            this.errorMessage = null;
            broadcastImmediatePlaybackEvent();
        }
        if (this.prepareResult != null) {
            HashMap map2 = new HashMap();
            map2.put("duration", getDuration() == C0104C.TIME_UNSET ? null : Long.valueOf(getDuration() * 1000));
            this.prepareResult.success(map2);
            this.prepareResult = null;
            AudioAttributes audioAttributes2 = this.pendingAudioAttributes;
            if (audioAttributes2 != null) {
                this.player.setAudioAttributes(audioAttributes2, false);
                this.pendingAudioAttributes = null;
            }
        }
        MethodChannel.Result result = this.playResult;
        if (result != null) {
            result.success(new HashMap());
            this.playResult = null;
        }
    }

    @Override // androidx.media3.common.Player.Listener
    public void onPlayerError(PlaybackException playbackException) {
        if (!(playbackException instanceof ExoPlaybackException)) {
            Log.m5010e(TAG, "default PlaybackException: " + playbackException.getMessage());
            sendError(playbackException.errorCode, playbackException.getMessage(), mapOf("index", this.currentIndex));
            return;
        }
        ExoPlaybackException exoPlaybackException = (ExoPlaybackException) playbackException;
        int i = exoPlaybackException.type;
        if (i == 0) {
            Log.m5010e(TAG, "TYPE_SOURCE: " + exoPlaybackException.getSourceException().getMessage());
        } else if (i == 1) {
            Log.m5010e(TAG, "TYPE_RENDERER: " + exoPlaybackException.getRendererException().getMessage());
        } else if (i != 2) {
            Log.m5010e(TAG, "default ExoPlaybackException: " + exoPlaybackException.getUnexpectedException().getMessage());
        } else {
            Log.m5010e(TAG, "TYPE_UNEXPECTED: " + exoPlaybackException.getUnexpectedException().getMessage());
        }
        sendError(exoPlaybackException.type, exoPlaybackException.getMessage(), mapOf("index", this.currentIndex));
    }

    @Override // androidx.media3.common.Player.Listener
    public void onPositionDiscontinuity(Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, int i) {
        updatePosition();
        if (i == 0 || i == 1) {
            updateCurrentIndex();
        }
        broadcastImmediatePlaybackEvent();
    }

    @Override // androidx.media3.common.Player.Listener
    public void onTimelineChanged(Timeline timeline, int i) {
        if (updateCurrentIndex()) {
            broadcastImmediatePlaybackEvent();
        }
        if (this.player.getPlaybackState() == 4) {
            try {
                if (this.player.getPlayWhenReady()) {
                    if (this.lastPlaylistLength == 0 && this.player.getMediaItemCount() > 0) {
                        this.player.seekTo(0, 0L);
                    } else if (this.player.hasNextMediaItem()) {
                        this.player.seekToNextMediaItem();
                    }
                } else if (this.player.getCurrentMediaItemIndex() < this.player.getMediaItemCount()) {
                    ExoPlayer exoPlayer = this.player;
                    exoPlayer.seekTo(exoPlayer.getCurrentMediaItemIndex(), 0L);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        this.lastPlaylistLength = this.player.getMediaItemCount();
    }

    @Override // androidx.media3.common.Player.Listener
    public void onTracksChanged(Tracks tracks) {
        for (int i = 0; i < tracks.getGroups().size(); i++) {
            TrackGroup mediaTrackGroup = ((Tracks.Group) tracks.getGroups().get(i)).getMediaTrackGroup();
            for (int i2 = 0; i2 < mediaTrackGroup.length; i2++) {
                Metadata metadata = mediaTrackGroup.getFormat(i2).metadata;
                if (metadata != null) {
                    for (int i3 = 0; i3 < metadata.length(); i3++) {
                        Metadata.Entry entry = metadata.get(i3);
                        if (entry instanceof IcyHeaders) {
                            this.icyHeaders = (IcyHeaders) entry;
                            broadcastImmediatePlaybackEvent();
                        }
                    }
                }
            }
        }
    }

    public void pause() {
        if (this.player.getPlayWhenReady()) {
            this.player.setPlayWhenReady(false);
            updatePosition();
            enqueuePlaybackEvent();
            MethodChannel.Result result = this.playResult;
            if (result != null) {
                result.success(new HashMap());
                this.playResult = null;
            }
        }
    }

    public void play(MethodChannel.Result result) {
        MethodChannel.Result result2;
        if (this.player.getPlayWhenReady()) {
            result.success(new HashMap());
            return;
        }
        MethodChannel.Result result3 = this.playResult;
        if (result3 != null) {
            result3.success(new HashMap());
        }
        this.playResult = result;
        this.player.setPlayWhenReady(true);
        updatePosition();
        if (this.processingState != ProcessingState.completed || (result2 = this.playResult) == null) {
            return;
        }
        result2.success(new HashMap());
        this.playResult = null;
    }

    public void seek(long j, Integer num, MethodChannel.Result result) {
        ProcessingState processingState = this.processingState;
        if (processingState == ProcessingState.idle || processingState == ProcessingState.loading) {
            result.success(new HashMap());
            return;
        }
        abortSeek();
        this.seekPos = Long.valueOf(j);
        this.seekResult = result;
        try {
            this.player.seekTo(num != null ? num.intValue() : this.player.getCurrentMediaItemIndex(), j);
        } catch (RuntimeException e) {
            this.seekResult = null;
            this.seekPos = null;
            throw e;
        }
    }

    public void setLoopMode(int i) {
        this.player.setRepeatMode(i);
    }

    public void setPitch(float f) {
        PlaybackParameters playbackParameters = this.player.getPlaybackParameters();
        if (playbackParameters.pitch == f) {
            return;
        }
        this.player.setPlaybackParameters(new PlaybackParameters(playbackParameters.speed, f));
        enqueuePlaybackEvent();
    }

    public void setShuffleModeEnabled(boolean z) {
        this.player.setShuffleModeEnabled(z);
    }

    public void setSkipSilenceEnabled(boolean z) {
        this.player.setSkipSilenceEnabled(z);
    }

    public void setSpeed(float f) {
        PlaybackParameters playbackParameters = this.player.getPlaybackParameters();
        if (playbackParameters.speed == f) {
            return;
        }
        this.player.setPlaybackParameters(new PlaybackParameters(f, playbackParameters.pitch));
        if (this.player.getPlayWhenReady()) {
            updatePosition();
        }
        enqueuePlaybackEvent();
    }

    public void setVolume(float f) {
        this.player.setVolume(f);
    }

    private void sendError(int i, String str, Object obj) {
        sendError(i, str, obj, true);
    }
}
