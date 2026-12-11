package io.flutter.plugins.videoplayer.platformview;

import android.content.Context;
import android.os.Build;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import androidx.media3.exoplayer.ExoPlayer;
import io.flutter.plugin.platform.PlatformView;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class PlatformVideoView implements PlatformView {
    private static final Companion Companion = new Companion(null);
    private final SurfaceView surfaceView;

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class VideoSurfaceView extends SurfaceView {
        private final ExoPlayer exoPlayer;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VideoSurfaceView(Context context, ExoPlayer exoPlayer) {
            super(context);
            exoPlayer.getClass();
            this.exoPlayer = exoPlayer;
        }

        @Override // android.view.View
        public void onVisibilityChanged(View view, int i) {
            view.getClass();
            super.onVisibilityChanged(view, i);
            if (i == 0 && isShown()) {
                Companion companion = PlatformVideoView.Companion;
                ExoPlayer exoPlayer = this.exoPlayer;
                Surface surface = getHolder().getSurface();
                surface.getClass();
                companion.bindPlayerToSurface(exoPlayer, surface);
            }
        }
    }

    public PlatformVideoView(Context context, ExoPlayer exoPlayer) {
        context.getClass();
        exoPlayer.getClass();
        VideoSurfaceView videoSurfaceView = new VideoSurfaceView(context, exoPlayer);
        this.surfaceView = videoSurfaceView;
        setupSurfaceWithCallback(exoPlayer);
        if (Build.VERSION.SDK_INT <= 25) {
            videoSurfaceView.setZOrderMediaOverlay(true);
        }
    }

    private final void setupSurfaceWithCallback(final ExoPlayer exoPlayer) {
        this.surfaceView.getHolder().addCallback(new SurfaceHolder.Callback() { // from class: io.flutter.plugins.videoplayer.platformview.PlatformVideoView.setupSurfaceWithCallback.1
            @Override // android.view.SurfaceHolder.Callback
            public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
                surfaceHolder.getClass();
            }

            @Override // android.view.SurfaceHolder.Callback
            public void surfaceCreated(SurfaceHolder surfaceHolder) {
                surfaceHolder.getClass();
                Companion companion = PlatformVideoView.Companion;
                ExoPlayer exoPlayer2 = exoPlayer;
                Surface surface = surfaceHolder.getSurface();
                surface.getClass();
                companion.bindPlayerToSurface(exoPlayer2, surface);
                PlatformVideoView.Companion.forceFirstFrameForAndroid9(exoPlayer);
            }

            @Override // android.view.SurfaceHolder.Callback
            public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
                surfaceHolder.getClass();
                exoPlayer.clearVideoSurface(surfaceHolder.getSurface());
            }
        });
    }

    @Override // io.flutter.plugin.platform.PlatformView
    public void dispose() {
        this.surfaceView.getHolder().getSurface().release();
    }

    @Override // io.flutter.plugin.platform.PlatformView
    public View getView() {
        return this.surfaceView;
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        public final void bindPlayerToSurface(ExoPlayer exoPlayer, Surface surface) {
            exoPlayer.getClass();
            surface.getClass();
            if (surface.isValid()) {
                exoPlayer.setVideoSurface(surface);
            }
        }

        public final void forceFirstFrameForAndroid9(ExoPlayer exoPlayer) {
            exoPlayer.getClass();
            if (Build.VERSION.SDK_INT != 28 || exoPlayer.getPlayWhenReady()) {
                return;
            }
            long currentPosition = exoPlayer.getCurrentPosition();
            if (currentPosition == 0) {
                currentPosition = 1;
            }
            exoPlayer.seekTo(currentPosition);
        }

        private Companion() {
        }
    }
}
