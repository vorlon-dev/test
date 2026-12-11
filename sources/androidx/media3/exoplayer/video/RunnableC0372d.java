package androidx.media3.exoplayer.video;

/* JADX INFO: renamed from: androidx.media3.exoplayer.video.d */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0372d implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f905a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ DefaultVideoSink.FrameRendererImpl f906b;

    public /* synthetic */ RunnableC0372d(DefaultVideoSink.FrameRendererImpl frameRendererImpl, int i) {
        this.f905a = i;
        this.f906b = frameRendererImpl;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f905a;
        DefaultVideoSink.FrameRendererImpl frameRendererImpl = this.f906b;
        switch (i) {
            case 0:
                frameRendererImpl.lambda$renderFrame$1();
                break;
            default:
                frameRendererImpl.lambda$dropFrame$2();
                break;
        }
    }
}
