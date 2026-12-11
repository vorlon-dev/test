package io.flutter.plugins.videoplayer.platformview;

import androidx.media3.common.Format;
import androidx.media3.exoplayer.ExoPlayer;
import io.flutter.plugins.videoplayer.ExoPlayerEventListener;
import io.flutter.plugins.videoplayer.VideoPlayerCallbacks;
import p000.C0522cg;
import p000.oq4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class PlatformViewExoPlayerEventListener extends ExoPlayerEventListener {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlatformViewExoPlayerEventListener(ExoPlayer exoPlayer, VideoPlayerCallbacks videoPlayerCallbacks) {
        super(exoPlayer, videoPlayerCallbacks);
        exoPlayer.getClass();
        videoPlayerCallbacks.getClass();
    }

    @Override // io.flutter.plugins.videoplayer.ExoPlayerEventListener
    public void sendInitialized() {
        int i;
        Format videoFormat = getExoPlayer().getVideoFormat();
        if (videoFormat == null) {
            C0522cg.m1953m("sendInitialized called with no video playing");
            return;
        }
        ExoPlayerEventListener.RotationDegrees rotationDegreesFromDegrees = ExoPlayerEventListener.RotationDegrees.Companion.fromDegrees(videoFormat.rotationDegrees);
        int iMax = videoFormat.width;
        int i2 = videoFormat.height;
        float f = videoFormat.pixelWidthHeightRatio;
        if (iMax > 0 && f > 0.0f && f != 1.0f) {
            iMax = Math.max(1, oq4.m8572L(iMax * f));
        }
        if (rotationDegreesFromDegrees == ExoPlayerEventListener.RotationDegrees.ROTATE_90 || rotationDegreesFromDegrees == ExoPlayerEventListener.RotationDegrees.ROTATE_270) {
            rotationDegreesFromDegrees = ExoPlayerEventListener.RotationDegrees.ROTATE_0;
            i = iMax;
        } else {
            i = i2;
            i2 = iMax;
        }
        getEvents().onInitialized(i2, i, getExoPlayer().getDuration(), rotationDegreesFromDegrees.getDegrees());
    }
}
