package io.flutter.plugins.videoplayer;

import android.content.Context;
import android.util.LongSparseArray;
import io.flutter.FlutterInjector;
import io.flutter.Log;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugins.videoplayer.platformview.PlatformVideoViewFactory;
import io.flutter.plugins.videoplayer.platformview.PlatformViewVideoPlayer;
import io.flutter.plugins.videoplayer.texture.TextureVideoPlayer;
import io.flutter.view.TextureRegistry;
import kotlin.Unit;
import p000.C0522cg;
import p000.ba1;
import p000.ca1;
import p000.ea1;
import p000.fa1;
import p000.is0;
import p000.jp4;
import p000.la1;
import p000.n32;
import p000.n91;
import p000.nz1;
import p000.oa1;
import p000.s70;
import p000.si0;
import p000.v74;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class VideoPlayerPlugin implements FlutterPlugin, AndroidVideoPlayerApi {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "VideoPlayerPlugin";
    private final ea1 createPlatformViewPlayer;
    private final fa1 createTexturePlayer;
    private FlutterState flutterState;
    private long nextPlayerIdentifier;
    private final VideoPlayerOptions sharedOptions;
    private final LongSparseArray<VideoPlayer> videoPlayers;

    /* JADX INFO: renamed from: io.flutter.plugins.videoplayer.VideoPlayerPlugin$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final /* synthetic */ class C17881 extends oa1 implements ea1 {
        public C17881(Object obj) {
            super(4, obj, PlatformViewVideoPlayer.Companion.class, "create", "create(Landroid/content/Context;Lio/flutter/plugins/videoplayer/VideoPlayerCallbacks;Lio/flutter/plugins/videoplayer/VideoAsset;Lio/flutter/plugins/videoplayer/VideoPlayerOptions;)Lio/flutter/plugins/videoplayer/platformview/PlatformViewVideoPlayer;", 0);
        }

        @Override // p000.ea1
        public final PlatformViewVideoPlayer invoke(Context context, VideoPlayerCallbacks videoPlayerCallbacks, VideoAsset videoAsset, VideoPlayerOptions videoPlayerOptions) {
            context.getClass();
            videoPlayerCallbacks.getClass();
            videoAsset.getClass();
            videoPlayerOptions.getClass();
            return ((PlatformViewVideoPlayer.Companion) this.receiver).create(context, videoPlayerCallbacks, videoAsset, videoPlayerOptions);
        }
    }

    /* JADX INFO: renamed from: io.flutter.plugins.videoplayer.VideoPlayerPlugin$2 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final /* synthetic */ class C17892 extends oa1 implements fa1 {
        public C17892(Object obj) {
            super(5, obj, TextureVideoPlayer.Companion.class, "create", "create(Landroid/content/Context;Lio/flutter/plugins/videoplayer/VideoPlayerCallbacks;Lio/flutter/view/TextureRegistry$SurfaceProducer;Lio/flutter/plugins/videoplayer/VideoAsset;Lio/flutter/plugins/videoplayer/VideoPlayerOptions;)Lio/flutter/plugins/videoplayer/texture/TextureVideoPlayer;", 0);
        }

        @Override // p000.fa1
        public final TextureVideoPlayer invoke(Context context, VideoPlayerCallbacks videoPlayerCallbacks, TextureRegistry.SurfaceProducer surfaceProducer, VideoAsset videoAsset, VideoPlayerOptions videoPlayerOptions) {
            context.getClass();
            videoPlayerCallbacks.getClass();
            surfaceProducer.getClass();
            videoAsset.getClass();
            videoPlayerOptions.getClass();
            return ((TextureVideoPlayer.Companion) this.receiver).create(context, videoPlayerCallbacks, surfaceProducer, videoAsset, videoPlayerOptions);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class FlutterState {
        private final Context applicationContext;
        private final BinaryMessenger binaryMessenger;
        private final n91 keyForAsset;
        private final ba1 keyForAssetAndPackageName;
        private final TextureRegistry textureRegistry;

        public FlutterState(Context context, BinaryMessenger binaryMessenger, n91 n91Var, ba1 ba1Var, TextureRegistry textureRegistry) {
            context.getClass();
            binaryMessenger.getClass();
            n91Var.getClass();
            ba1Var.getClass();
            textureRegistry.getClass();
            this.applicationContext = context;
            this.binaryMessenger = binaryMessenger;
            this.keyForAsset = n91Var;
            this.keyForAssetAndPackageName = ba1Var;
            this.textureRegistry = textureRegistry;
        }

        public final Context getApplicationContext() {
            return this.applicationContext;
        }

        public final BinaryMessenger getBinaryMessenger() {
            return this.binaryMessenger;
        }

        public final n91 getKeyForAsset() {
            return this.keyForAsset;
        }

        public final ba1 getKeyForAssetAndPackageName() {
            return this.keyForAssetAndPackageName;
        }

        public final TextureRegistry getTextureRegistry() {
            return this.textureRegistry;
        }

        public final void startListening(VideoPlayerPlugin videoPlayerPlugin, BinaryMessenger binaryMessenger) {
            binaryMessenger.getClass();
            AndroidVideoPlayerApi.Companion.setUp$default(AndroidVideoPlayerApi.Companion, binaryMessenger, videoPlayerPlugin, null, 4, null);
        }

        public final void stopListening(BinaryMessenger binaryMessenger) {
            binaryMessenger.getClass();
            AndroidVideoPlayerApi.Companion.setUp$default(AndroidVideoPlayerApi.Companion, binaryMessenger, null, null, 4, null);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PlatformVideoFormat.values().length];
            try {
                iArr[PlatformVideoFormat.SS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PlatformVideoFormat.DASH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PlatformVideoFormat.HLS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: io.flutter.plugins.videoplayer.VideoPlayerPlugin$onAttachedToEngine$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final /* synthetic */ class C17901 implements PlatformVideoViewFactory.VideoPlayerProvider, la1 {
        final /* synthetic */ LongSparseArray<VideoPlayer> $tmp0;

        public C17901(LongSparseArray<VideoPlayer> longSparseArray) {
            this.$tmp0 = longSparseArray;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof PlatformVideoViewFactory.VideoPlayerProvider) && (obj instanceof la1)) {
                return nz1.m7903b(getFunctionDelegate(), ((la1) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p000.la1
        public final ca1 getFunctionDelegate() {
            return new oa1(1, this.$tmp0, LongSparseArray.class, "get", "get(J)Ljava/lang/Object;", 0);
        }

        @Override // io.flutter.plugins.videoplayer.platformview.PlatformVideoViewFactory.VideoPlayerProvider
        public final VideoPlayer getVideoPlayer(long j) {
            return this.$tmp0.get(j);
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }
    }

    public VideoPlayerPlugin(ea1 ea1Var, fa1 fa1Var) {
        this.videoPlayers = new LongSparseArray<>();
        this.sharedOptions = new VideoPlayerOptions(false, null, 3, null);
        this.nextPlayerIdentifier = 1L;
        this.createPlatformViewPlayer = ea1Var == null ? new C17881(PlatformViewVideoPlayer.Companion) : ea1Var;
        this.createTexturePlayer = fa1Var == null ? new C17892(TextureVideoPlayer.Companion) : fa1Var;
    }

    private final void disposeAllPlayers() {
        LongSparseArray<VideoPlayer> longSparseArray = this.videoPlayers;
        int size = longSparseArray.size();
        for (int i = 0; i < size; i++) {
            longSparseArray.keyAt(i);
            longSparseArray.valueAt(i).dispose();
        }
        this.videoPlayers.clear();
    }

    private final VideoPlayer getPlayer(long j) {
        VideoPlayer videoPlayer = this.videoPlayers.get(j);
        if (videoPlayer != null) {
            return videoPlayer;
        }
        String strM7631g = n32.m7631g(j, "No player found with playerId <", ">");
        if (this.videoPlayers.size() == 0) {
            strM7631g = strM7631g.concat(" and no active players created by the plugin.");
        }
        C0522cg.m1953m(strM7631g);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String onAttachedToEngine$lambda$0(FlutterInjector flutterInjector, String str) {
        str.getClass();
        String lookupKeyForAsset = flutterInjector.flutterLoader().getLookupKeyForAsset(str);
        lookupKeyForAsset.getClass();
        return lookupKeyForAsset;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String onAttachedToEngine$lambda$1(FlutterInjector flutterInjector, String str, String str2) {
        str.getClass();
        str2.getClass();
        String lookupKeyForAsset = flutterInjector.flutterLoader().getLookupKeyForAsset(str, str2);
        lookupKeyForAsset.getClass();
        return lookupKeyForAsset;
    }

    private final void registerPlayerInstance(VideoPlayer videoPlayer, long j, BinaryMessenger binaryMessenger) {
        String strValueOf = String.valueOf(j);
        VideoPlayerInstanceApi.Companion.setUp(binaryMessenger, videoPlayer, strValueOf);
        videoPlayer.setDisposeHandler(new is0(12, binaryMessenger, strValueOf));
        this.videoPlayers.put(j, videoPlayer);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit registerPlayerInstance$lambda$0(BinaryMessenger binaryMessenger, String str) {
        VideoPlayerInstanceApi.Companion.setUp(binaryMessenger, null, str);
        return Unit.INSTANCE;
    }

    private final VideoAsset videoAssetWithOptions(CreationOptions creationOptions) {
        VideoAsset.StreamingFormat streamingFormat;
        String uri = creationOptions.getUri();
        if (v74.m10604R0(uri, "asset:", false)) {
            return VideoAsset.Companion.fromAssetUrl(uri);
        }
        if (v74.m10604R0(uri, "rtsp:", false)) {
            return VideoAsset.Companion.fromRtspUrl(uri);
        }
        PlatformVideoFormat formatHint = creationOptions.getFormatHint();
        int i = formatHint == null ? -1 : WhenMappings.$EnumSwitchMapping$0[formatHint.ordinal()];
        if (i == -1) {
            streamingFormat = VideoAsset.StreamingFormat.UNKNOWN;
        } else if (i == 1) {
            streamingFormat = VideoAsset.StreamingFormat.SMOOTH;
        } else if (i == 2) {
            streamingFormat = VideoAsset.StreamingFormat.DYNAMIC_ADAPTIVE;
        } else {
            if (i != 3) {
                C0522cg.m1945e();
                return null;
            }
            streamingFormat = VideoAsset.StreamingFormat.HTTP_LIVE;
        }
        return VideoAsset.Companion.fromRemoteUrl(uri, streamingFormat, creationOptions.getHttpHeaders(), creationOptions.getUserAgent());
    }

    @Override // io.flutter.plugins.videoplayer.AndroidVideoPlayerApi
    public long createForPlatformView(CreationOptions creationOptions) {
        creationOptions.getClass();
        FlutterState flutterState = this.flutterState;
        if (flutterState == null) {
            C0522cg.m1953m("Cannot create a player when no engine is attached");
            return 0L;
        }
        VideoAsset videoAssetVideoAssetWithOptions = videoAssetWithOptions(creationOptions);
        long j = this.nextPlayerIdentifier;
        this.nextPlayerIdentifier = 1 + j;
        String strValueOf = String.valueOf(j);
        VideoPlayerOptions videoPlayerOptions = new VideoPlayerOptions(this.sharedOptions);
        videoPlayerOptions.backBufferDurationMs = creationOptions.getBackBufferDurationMs();
        registerPlayerInstance((VideoPlayer) this.createPlatformViewPlayer.invoke(flutterState.getApplicationContext(), VideoPlayerEventCallbacks.Companion.bindTo(flutterState.getBinaryMessenger(), strValueOf), videoAssetVideoAssetWithOptions, videoPlayerOptions), j, flutterState.getBinaryMessenger());
        return j;
    }

    @Override // io.flutter.plugins.videoplayer.AndroidVideoPlayerApi
    public TexturePlayerIds createForTextureView(CreationOptions creationOptions) {
        creationOptions.getClass();
        FlutterState flutterState = this.flutterState;
        if (flutterState == null) {
            C0522cg.m1953m("Cannot create a player when no engine is attached");
            return null;
        }
        VideoAsset videoAssetVideoAssetWithOptions = videoAssetWithOptions(creationOptions);
        long j = this.nextPlayerIdentifier;
        this.nextPlayerIdentifier = 1 + j;
        String strValueOf = String.valueOf(j);
        TextureRegistry.SurfaceProducer surfaceProducerCreateSurfaceProducer = flutterState.getTextureRegistry().createSurfaceProducer();
        surfaceProducerCreateSurfaceProducer.getClass();
        VideoPlayerOptions videoPlayerOptions = new VideoPlayerOptions(this.sharedOptions);
        videoPlayerOptions.backBufferDurationMs = creationOptions.getBackBufferDurationMs();
        registerPlayerInstance((VideoPlayer) this.createTexturePlayer.invoke(flutterState.getApplicationContext(), VideoPlayerEventCallbacks.Companion.bindTo(flutterState.getBinaryMessenger(), strValueOf), surfaceProducerCreateSurfaceProducer, videoAssetVideoAssetWithOptions, videoPlayerOptions), j, flutterState.getBinaryMessenger());
        return new TexturePlayerIds(j, surfaceProducerCreateSurfaceProducer.mo5035id());
    }

    @Override // io.flutter.plugins.videoplayer.AndroidVideoPlayerApi
    public void dispose(long j) {
        getPlayer(j).dispose();
        this.videoPlayers.remove(j);
    }

    @Override // io.flutter.plugins.videoplayer.AndroidVideoPlayerApi
    public String getLookupKeyForAsset(String str, String str2) {
        str.getClass();
        FlutterState flutterState = this.flutterState;
        if (flutterState != null) {
            return str2 == null ? (String) flutterState.getKeyForAsset().invoke(str) : (String) flutterState.getKeyForAssetAndPackageName().invoke(str, str2);
        }
        Log.wtf(TAG, "Called lookupKeyForAsset without an engine attached.");
        return "";
    }

    @Override // io.flutter.plugins.videoplayer.AndroidVideoPlayerApi
    public void initialize() {
        disposeAllPlayers();
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        flutterPluginBinding.getClass();
        FlutterInjector flutterInjectorInstance = FlutterInjector.instance();
        Context applicationContext = flutterPluginBinding.getApplicationContext();
        applicationContext.getClass();
        BinaryMessenger binaryMessenger = flutterPluginBinding.getBinaryMessenger();
        binaryMessenger.getClass();
        jp4 jp4Var = new jp4(flutterInjectorInstance, 1);
        s70 s70Var = new s70(flutterInjectorInstance, 6);
        TextureRegistry textureRegistry = flutterPluginBinding.getTextureRegistry();
        textureRegistry.getClass();
        FlutterState flutterState = new FlutterState(applicationContext, binaryMessenger, jp4Var, s70Var, textureRegistry);
        this.flutterState = flutterState;
        BinaryMessenger binaryMessenger2 = flutterPluginBinding.getBinaryMessenger();
        binaryMessenger2.getClass();
        flutterState.startListening(this, binaryMessenger2);
        flutterPluginBinding.getPlatformViewRegistry().registerViewFactory("plugins.flutter.dev/video_player_android", new PlatformVideoViewFactory(new C17901(this.videoPlayers)));
    }

    public final void onDestroy() {
        disposeAllPlayers();
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        flutterPluginBinding.getClass();
        if (this.flutterState == null) {
            Log.wtf(TAG, "Detached from the engine before registering to it.");
        }
        FlutterState flutterState = this.flutterState;
        if (flutterState != null) {
            BinaryMessenger binaryMessenger = flutterPluginBinding.getBinaryMessenger();
            binaryMessenger.getClass();
            flutterState.stopListening(binaryMessenger);
        }
        this.flutterState = null;
        onDestroy();
    }

    @Override // io.flutter.plugins.videoplayer.AndroidVideoPlayerApi
    public void setMixWithOthers(boolean z) {
        this.sharedOptions.mixWithOthers = z;
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        private Companion() {
        }
    }

    public VideoPlayerPlugin() {
        this(null, null);
    }
}
