package io.flutter.plugins.videoplayer;

import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class VideoPlayerOptions {
    public Long backBufferDurationMs;
    public boolean mixWithOthers;

    public /* synthetic */ VideoPlayerOptions(boolean z, Long l, int i, si0 si0Var) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? null : l);
    }

    public VideoPlayerOptions(boolean z, Long l) {
        this.mixWithOthers = z;
        this.backBufferDurationMs = l;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public VideoPlayerOptions() {
        this(false, null, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VideoPlayerOptions(VideoPlayerOptions videoPlayerOptions) {
        this(videoPlayerOptions.mixWithOthers, videoPlayerOptions.backBufferDurationMs);
        videoPlayerOptions.getClass();
    }
}
