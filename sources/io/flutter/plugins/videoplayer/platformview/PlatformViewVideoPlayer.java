package io.flutter.plugins.videoplayer.platformview;

import android.content.Context;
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
public final class PlatformViewVideoPlayer extends VideoPlayer {
    public static final Companion Companion = new Companion(null);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlatformViewVideoPlayer(VideoPlayerCallbacks videoPlayerCallbacks, MediaItem mediaItem, VideoPlayerOptions videoPlayerOptions, l91 l91Var) {
        super(videoPlayerCallbacks, mediaItem, videoPlayerOptions, null, l91Var);
        videoPlayerCallbacks.getClass();
        mediaItem.getClass();
        videoPlayerOptions.getClass();
        l91Var.getClass();
    }

    @Override // io.flutter.plugins.videoplayer.VideoPlayer
    public ExoPlayerEventListener createExoPlayerEventListener(ExoPlayer exoPlayer, TextureRegistry.SurfaceProducer surfaceProducer) {
        exoPlayer.getClass();
        return new PlatformViewExoPlayerEventListener(exoPlayer, getVideoPlayerEvents());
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

        public final PlatformViewVideoPlayer create(Context context, VideoPlayerCallbacks videoPlayerCallbacks, VideoAsset videoAsset, VideoPlayerOptions videoPlayerOptions) {
            context.getClass();
            videoPlayerCallbacks.getClass();
            videoAsset.getClass();
            videoPlayerOptions.getClass();
            return new PlatformViewVideoPlayer(videoPlayerCallbacks, videoAsset.getMediaItem(), videoPlayerOptions, new yb3(context, videoPlayerOptions, videoAsset, 0));
        }

        private Companion() {
        }
    }
}
