package io.flutter.plugins.videoplayer;

import android.os.Handler;
import android.os.Looper;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.Format;
import androidx.media3.common.MediaItem;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.TrackSelectionOverride;
import androidx.media3.common.Tracks;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.trackselection.DefaultTrackSelector;
import androidx.media3.exoplayer.trackselection.TrackSelector;
import io.flutter.plugins.videoplayer.VideoPlayer;
import io.flutter.view.TextureRegistry;
import java.util.Iterator;
import p000.C0522cg;
import p000.a34;
import p000.a82;
import p000.i10;
import p000.ir1;
import p000.jd1;
import p000.l91;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class VideoPlayer implements VideoPlayerInstanceApi {
    private static final Companion Companion = new Companion(null);
    private l91 disposeHandler;
    private final ExoPlayer exoPlayer;
    private ExoPlayerEventListener exoPlayerEventListener;
    private boolean isDisposed;
    private final Handler mainHandler;
    private final TextureRegistry.SurfaceProducer surfaceProducer;
    private final VideoPlayerCallbacks videoPlayerEvents;

    public VideoPlayer(VideoPlayerCallbacks videoPlayerCallbacks, MediaItem mediaItem, VideoPlayerOptions videoPlayerOptions, TextureRegistry.SurfaceProducer surfaceProducer, l91 l91Var) {
        videoPlayerCallbacks.getClass();
        mediaItem.getClass();
        videoPlayerOptions.getClass();
        l91Var.getClass();
        this.videoPlayerEvents = videoPlayerCallbacks;
        this.surfaceProducer = surfaceProducer;
        ExoPlayer exoPlayer = (ExoPlayer) l91Var.invoke();
        this.exoPlayer = exoPlayer;
        this.mainHandler = new Handler(Looper.getMainLooper());
        exoPlayer.setMediaItem(mediaItem);
        exoPlayer.prepare();
        ExoPlayerEventListener exoPlayerEventListenerCreateExoPlayerEventListener = createExoPlayerEventListener(exoPlayer, surfaceProducer);
        this.exoPlayerEventListener = exoPlayerEventListenerCreateExoPlayerEventListener;
        exoPlayer.addListener(exoPlayerEventListenerCreateExoPlayerEventListener);
        Companion.setAudioAttributes(exoPlayer, videoPlayerOptions.mixWithOthers);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void selectVideoTrack$lambda$4(VideoPlayer videoPlayer, DefaultTrackSelector defaultTrackSelector, TrackSelectionOverride trackSelectionOverride, long j, boolean z) {
        if (videoPlayer.isDisposed) {
            return;
        }
        defaultTrackSelector.setParameters(defaultTrackSelector.buildUponParameters().setTrackTypeDisabled(2, false).setOverrideForType(trackSelectionOverride).build());
        videoPlayer.exoPlayer.seekTo(j);
        if (z) {
            videoPlayer.exoPlayer.play();
        }
    }

    public abstract ExoPlayerEventListener createExoPlayerEventListener(ExoPlayer exoPlayer, TextureRegistry.SurfaceProducer surfaceProducer);

    public void dispose() {
        this.isDisposed = true;
        this.mainHandler.removeCallbacksAndMessages(null);
        l91 l91Var = this.disposeHandler;
        if (l91Var != null) {
            l91Var.invoke();
        }
        ExoPlayerEventListener exoPlayerEventListener = this.exoPlayerEventListener;
        if (exoPlayerEventListener != null) {
            exoPlayerEventListener.dispose();
        }
        this.exoPlayerEventListener = null;
        this.exoPlayer.release();
    }

    @Override // io.flutter.plugins.videoplayer.VideoPlayerInstanceApi
    public void enableAutoVideoQuality() {
        TrackSelector trackSelector = this.exoPlayer.getTrackSelector();
        DefaultTrackSelector defaultTrackSelector = trackSelector instanceof DefaultTrackSelector ? (DefaultTrackSelector) trackSelector : null;
        if (defaultTrackSelector != null) {
            defaultTrackSelector.setParameters(defaultTrackSelector.buildUponParameters().clearOverridesOfType(2).build());
        } else {
            C0522cg.m1953m("Cannot enable auto video quality: track selector is null");
        }
    }

    @Override // io.flutter.plugins.videoplayer.VideoPlayerInstanceApi
    public NativeAudioTrackData getAudioTracks() {
        a82 a82VarM6405E = jd1.m6405E();
        ir1 groups = this.exoPlayer.getCurrentTracks().getGroups();
        groups.getClass();
        Iterator it = groups.iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                i10.m4766s0();
                throw null;
            }
            Tracks.Group group = (Tracks.Group) next;
            if (group.getType() == 1) {
                int i3 = group.length;
                int i4 = 0;
                while (i4 < i3) {
                    Format trackFormat = group.getTrackFormat(i4);
                    trackFormat.getClass();
                    boolean zIsTrackSelected = group.isTrackSelected(i4);
                    String str = trackFormat.label;
                    String str2 = trackFormat.language;
                    Companion companion = Companion;
                    a82VarM6405E.add(new ExoPlayerAudioTrackData(i, i4, str, str2, zIsTrackSelected, companion.getFormatValue(trackFormat.bitrate), companion.getFormatValue(trackFormat.sampleRate), companion.getFormatValue(trackFormat.channelCount), trackFormat.codecs));
                    i4++;
                    it = it;
                }
            }
            i = i2;
            it = it;
        }
        return new NativeAudioTrackData(jd1.m6422c(a82VarM6405E));
    }

    @Override // io.flutter.plugins.videoplayer.VideoPlayerInstanceApi
    public long getBufferedPosition() {
        return this.exoPlayer.getBufferedPosition();
    }

    @Override // io.flutter.plugins.videoplayer.VideoPlayerInstanceApi
    public long getCurrentPosition() {
        return this.exoPlayer.getCurrentPosition();
    }

    public final ExoPlayer getExoPlayer() {
        return this.exoPlayer;
    }

    public final TextureRegistry.SurfaceProducer getSurfaceProducer() {
        return this.surfaceProducer;
    }

    public final VideoPlayerCallbacks getVideoPlayerEvents() {
        return this.videoPlayerEvents;
    }

    @Override // io.flutter.plugins.videoplayer.VideoPlayerInstanceApi
    public NativeVideoTrackData getVideoTracks() {
        a82 a82VarM6405E = jd1.m6405E();
        ir1 groups = this.exoPlayer.getCurrentTracks().getGroups();
        groups.getClass();
        Iterator it = groups.iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                i10.m4766s0();
                throw null;
            }
            Tracks.Group group = (Tracks.Group) next;
            if (group.getType() == 2) {
                int i3 = group.length;
                int i4 = 0;
                while (i4 < i3) {
                    Format trackFormat = group.getTrackFormat(i4);
                    trackFormat.getClass();
                    boolean zIsTrackSelected = group.isTrackSelected(i4);
                    String str = trackFormat.label;
                    Companion companion = Companion;
                    a82VarM6405E.add(new ExoPlayerVideoTrackData(i, i4, str, zIsTrackSelected, companion.getFormatValue(trackFormat.bitrate), companion.getFormatValue(trackFormat.width), companion.getFormatValue(trackFormat.height), companion.getFormatValue(trackFormat.frameRate), trackFormat.codecs));
                    i4++;
                    it = it;
                    i = i;
                    group = group;
                }
            }
            i = i2;
            it = it;
        }
        return new NativeVideoTrackData(jd1.m6422c(a82VarM6405E));
    }

    @Override // io.flutter.plugins.videoplayer.VideoPlayerInstanceApi
    public void pause() {
        this.exoPlayer.pause();
    }

    @Override // io.flutter.plugins.videoplayer.VideoPlayerInstanceApi
    public void play() {
        this.exoPlayer.play();
    }

    @Override // io.flutter.plugins.videoplayer.VideoPlayerInstanceApi
    public void seekTo(long j) {
        this.exoPlayer.seekTo(j);
    }

    @Override // io.flutter.plugins.videoplayer.VideoPlayerInstanceApi
    public void selectAudioTrack(long j, long j2) {
        TrackSelector trackSelector = this.exoPlayer.getTrackSelector();
        DefaultTrackSelector defaultTrackSelector = trackSelector instanceof DefaultTrackSelector ? (DefaultTrackSelector) trackSelector : null;
        if (defaultTrackSelector == null) {
            C0522cg.m1953m("Cannot select audio track: track selector is null");
            return;
        }
        Tracks currentTracks = this.exoPlayer.getCurrentTracks();
        currentTracks.getClass();
        if (j < 0 || j >= currentTracks.getGroups().size()) {
            a34.m133f(currentTracks.getGroups().size(), j, " is out of bounds (available groups: ", "Cannot select audio track: groupIndex ");
            return;
        }
        Tracks.Group group = (Tracks.Group) currentTracks.getGroups().get((int) j);
        if (group.getType() != 1) {
            a34.m133f(group.getType(), j, " is not an audio track (type: ", "Cannot select audio track: group at index ");
            return;
        }
        if (j2 < 0 || j2 >= group.length) {
            a34.m133f(group.length, j2, " is out of bounds (available tracks in group: ", "Cannot select audio track: trackIndex ");
            return;
        }
        TrackGroup mediaTrackGroup = group.getMediaTrackGroup();
        mediaTrackGroup.getClass();
        defaultTrackSelector.setParameters(defaultTrackSelector.buildUponParameters().setOverrideForType(new TrackSelectionOverride(mediaTrackGroup, (int) j2)).build());
    }

    @Override // io.flutter.plugins.videoplayer.VideoPlayerInstanceApi
    public void selectVideoTrack(long j, long j2) {
        TrackSelector trackSelector = this.exoPlayer.getTrackSelector();
        final DefaultTrackSelector defaultTrackSelector = trackSelector instanceof DefaultTrackSelector ? (DefaultTrackSelector) trackSelector : null;
        if (defaultTrackSelector == null) {
            C0522cg.m1953m("Cannot select video track: track selector is null");
            return;
        }
        Tracks currentTracks = this.exoPlayer.getCurrentTracks();
        currentTracks.getClass();
        if (j < 0 || j >= currentTracks.getGroups().size()) {
            a34.m133f(currentTracks.getGroups().size(), j, " is out of bounds (available groups: ", "Cannot select video track: groupIndex ");
            return;
        }
        Tracks.Group group = (Tracks.Group) currentTracks.getGroups().get((int) j);
        if (group.getType() != 2) {
            a34.m133f(group.getType(), j, " is not a video track (type: ", "Cannot select video track: group at index ");
            return;
        }
        if (j2 < 0 || j2 >= group.length) {
            a34.m133f(group.length, j2, " is out of bounds (available tracks in group: ", "Cannot select video track: trackIndex ");
            return;
        }
        TrackGroup mediaTrackGroup = group.getMediaTrackGroup();
        mediaTrackGroup.getClass();
        int i = (int) j2;
        final TrackSelectionOverride trackSelectionOverride = new TrackSelectionOverride(mediaTrackGroup, i);
        Format videoFormat = this.exoPlayer.getVideoFormat();
        Format format = mediaTrackGroup.getFormat(i);
        format.getClass();
        if (videoFormat != null && videoFormat.width == format.width && videoFormat.height == format.height) {
            defaultTrackSelector.setParameters(defaultTrackSelector.buildUponParameters().setOverrideForType(trackSelectionOverride).build());
            return;
        }
        final boolean zIsPlaying = this.exoPlayer.isPlaying();
        final long currentPosition = this.exoPlayer.getCurrentPosition();
        defaultTrackSelector.setParameters(defaultTrackSelector.buildUponParameters().setTrackTypeDisabled(2, true).build());
        this.mainHandler.postDelayed(new Runnable() { // from class: kr4
            @Override // java.lang.Runnable
            public final void run() {
                VideoPlayer.selectVideoTrack$lambda$4(this.f9421a, defaultTrackSelector, trackSelectionOverride, currentPosition, zIsPlaying);
            }
        }, 150L);
    }

    public final void setDisposeHandler(l91 l91Var) {
        this.disposeHandler = l91Var;
    }

    @Override // io.flutter.plugins.videoplayer.VideoPlayerInstanceApi
    public void setLooping(boolean z) {
        this.exoPlayer.setRepeatMode(z ? 2 : 0);
    }

    @Override // io.flutter.plugins.videoplayer.VideoPlayerInstanceApi
    public void setPlaybackSpeed(double d) {
        this.exoPlayer.setPlaybackParameters(new PlaybackParameters((float) d));
    }

    @Override // io.flutter.plugins.videoplayer.VideoPlayerInstanceApi
    public void setVolume(double d) {
        this.exoPlayer.setVolume((float) Math.max(0.0d, Math.min(1.0d, d)));
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        public final Double getFormatValue(double d) {
            if (d == -1.0d) {
                return null;
            }
            return Double.valueOf(d);
        }

        public final void setAudioAttributes(ExoPlayer exoPlayer, boolean z) {
            exoPlayer.getClass();
            exoPlayer.setAudioAttributes(new AudioAttributes.Builder().setContentType(3).build(), !z);
        }

        private Companion() {
        }

        public final Long getFormatValue(int i) {
            if (i != -1) {
                return Long.valueOf(i);
            }
            return null;
        }
    }
}
