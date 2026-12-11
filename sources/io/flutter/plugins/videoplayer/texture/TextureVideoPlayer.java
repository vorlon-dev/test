package io.flutter.plugins.videoplayer.texture;

import android.content.Context;
import android.view.Surface;
import androidx.media3.common.MediaItem;
import androidx.media3.exoplayer.DefaultLoadControl;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.trackselection.DefaultTrackSelector;
import io.flutter.plugins.videoplayer.ExoPlayerEventListener;
import io.flutter.plugins.videoplayer.VideoAsset;
import io.flutter.plugins.videoplayer.VideoPlayer;
import io.flutter.plugins.videoplayer.VideoPlayerCallbacks;
import io.flutter.plugins.videoplayer.VideoPlayerOptions;
import io.flutter.view.TextureRegistry;
import p000.C0522cg;
import p000.l91;
import p000.si0;
import p000.yb3;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class TextureVideoPlayer extends VideoPlayer implements TextureRegistry.SurfaceProducer.Callback {
    public static final Companion Companion = new Companion(null);
    private boolean needsSurface;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextureVideoPlayer(VideoPlayerCallbacks videoPlayerCallbacks, TextureRegistry.SurfaceProducer surfaceProducer, MediaItem mediaItem, VideoPlayerOptions videoPlayerOptions, l91 l91Var) {
        super(videoPlayerCallbacks, mediaItem, videoPlayerOptions, surfaceProducer, l91Var);
        videoPlayerCallbacks.getClass();
        surfaceProducer.getClass();
        mediaItem.getClass();
        videoPlayerOptions.getClass();
        l91Var.getClass();
        this.needsSurface = true;
        surfaceProducer.setCallback(this);
        Surface surface = surfaceProducer.getSurface();
        getExoPlayer().setVideoSurface(surface);
        this.needsSurface = surface == null;
    }

    @Override // io.flutter.plugins.videoplayer.VideoPlayer
    public ExoPlayerEventListener createExoPlayerEventListener(ExoPlayer exoPlayer, TextureRegistry.SurfaceProducer surfaceProducer) {
        exoPlayer.getClass();
        if (surfaceProducer != null) {
            return new TextureExoPlayerEventListener(exoPlayer, getVideoPlayerEvents(), surfaceProducer.handlesCropAndRotation());
        }
        C0522cg.m1952l("surfaceProducer cannot be null to create an ExoPlayerEventListener for TextureVideoPlayer.");
        return null;
    }

    @Override // io.flutter.plugins.videoplayer.VideoPlayer
    public void dispose() {
        super.dispose();
        if (getSurfaceProducer() != null) {
            getSurfaceProducer().release();
        } else {
            C0522cg.m1953m("Required value was null.");
        }
    }

    @Override // io.flutter.view.TextureRegistry.SurfaceProducer.Callback
    public void onSurfaceAvailable() {
        if (this.needsSurface) {
            if (getSurfaceProducer() == null) {
                C0522cg.m1953m("Required value was null.");
            } else {
                getExoPlayer().setVideoSurface(getSurfaceProducer().getSurface());
                this.needsSurface = false;
            }
        }
    }

    @Override // io.flutter.view.TextureRegistry.SurfaceProducer.Callback
    public void onSurfaceCleanup() {
        getExoPlayer().setVideoSurface(null);
        this.needsSurface = true;
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final ExoPlayer create$lambda$0(Context context, VideoPlayerOptions videoPlayerOptions, VideoAsset videoAsset) {
            ExoPlayer.Builder builder = new ExoPlayer.Builder(context);
            Long l = videoPlayerOptions.backBufferDurationMs;
            if (l != null) {
                if (l.longValue() < 0) {
                    C0522cg.m1952l("backBufferDurationMs must be at least 0");
                    return null;
                }
                if (l.longValue() > 0) {
                    DefaultLoadControl defaultLoadControlBuild = new DefaultLoadControl.Builder().setBackBuffer((int) Math.min(l.longValue(), 2147483647L), true).build();
                    defaultLoadControlBuild.getClass();
                    builder.setLoadControl(defaultLoadControlBuild);
                }
            }
            builder.setTrackSelector(new DefaultTrackSelector(context)).setMediaSourceFactory(videoAsset.getMediaSourceFactory(context));
            ExoPlayer exoPlayerBuild = builder.build();
            exoPlayerBuild.getClass();
            return exoPlayerBuild;
        }

        public final TextureVideoPlayer create(Context context, VideoPlayerCallbacks videoPlayerCallbacks, TextureRegistry.SurfaceProducer surfaceProducer, VideoAsset videoAsset, VideoPlayerOptions videoPlayerOptions) {
            context.getClass();
            videoPlayerCallbacks.getClass();
            surfaceProducer.getClass();
            videoAsset.getClass();
            videoPlayerOptions.getClass();
            return new TextureVideoPlayer(videoPlayerCallbacks, surfaceProducer, videoAsset.getMediaItem(), videoPlayerOptions, new yb3(context, videoPlayerOptions, videoAsset, 1));
        }

        private Companion() {
        }
    }
}
