package androidx.media3.exoplayer.video;

import androidx.media3.common.VideoSize;

/* JADX INFO: renamed from: androidx.media3.exoplayer.video.e */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0373e implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f907a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ VideoSize f908b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f909c;

    public /* synthetic */ RunnableC0373e(Object obj, VideoSize videoSize, int i) {
        this.f907a = i;
        this.f909c = obj;
        this.f908b = videoSize;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f907a;
        VideoSize videoSize = this.f908b;
        Object obj = this.f909c;
        switch (i) {
            case 0:
                ((DefaultVideoSink.FrameRendererImpl) obj).lambda$onVideoSizeChanged$0(videoSize);
                break;
            default:
                ((VideoSink.Listener) obj).onVideoSizeChanged(videoSize);
                break;
        }
    }
}
