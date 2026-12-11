package io.flutter.plugins.videoplayer.texture;

import androidx.media3.common.Format;
import androidx.media3.common.VideoSize;
import androidx.media3.exoplayer.ExoPlayer;
import io.flutter.plugins.videoplayer.ExoPlayerEventListener;
import io.flutter.plugins.videoplayer.VideoPlayerCallbacks;
import p000.oq4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class TextureExoPlayerEventListener extends ExoPlayerEventListener {
    private final boolean surfaceProducerHandlesCropAndRotation;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextureExoPlayerEventListener(ExoPlayer exoPlayer, VideoPlayerCallbacks videoPlayerCallbacks, boolean z) {
        super(exoPlayer, videoPlayerCallbacks);
        exoPlayer.getClass();
        videoPlayerCallbacks.getClass();
        this.surfaceProducerHandlesCropAndRotation = z;
    }

    private final int getRotationCorrectionFromFormat(ExoPlayer exoPlayer) {
        Format videoFormat = exoPlayer.getVideoFormat();
        if (videoFormat != null) {
            return videoFormat.rotationDegrees;
        }
        return 0;
    }

    @Override // io.flutter.plugins.videoplayer.ExoPlayerEventListener
    public void sendInitialized() {
        ExoPlayerEventListener.RotationDegrees rotationDegreesFromDegrees;
        VideoSize videoSize = getExoPlayer().getVideoSize();
        videoSize.getClass();
        ExoPlayerEventListener.RotationDegrees rotationDegrees = ExoPlayerEventListener.RotationDegrees.ROTATE_0;
        int iMax = videoSize.width;
        int i = videoSize.height;
        if (iMax != 0 && i != 0) {
            float f = videoSize.pixelWidthHeightRatio;
            if (f > 0.0f && f != 1.0f) {
                iMax = Math.max(1, oq4.m8572L(iMax * f));
            }
            if (!this.surfaceProducerHandlesCropAndRotation) {
                try {
                    rotationDegreesFromDegrees = ExoPlayerEventListener.RotationDegrees.Companion.fromDegrees(getRotationCorrectionFromFormat(getExoPlayer()));
                } catch (IllegalArgumentException unused) {
                    rotationDegreesFromDegrees = ExoPlayerEventListener.RotationDegrees.ROTATE_0;
                }
                rotationDegrees = rotationDegreesFromDegrees;
            }
        }
        getEvents().onInitialized(iMax, i, getExoPlayer().getDuration(), rotationDegrees.getDegrees());
    }
}
