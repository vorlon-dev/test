package androidx.media3.exoplayer.video;

/* JADX INFO: renamed from: androidx.media3.exoplayer.video.c */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0371c implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f903a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f904b;

    public /* synthetic */ RunnableC0371c(Object obj, int i) {
        this.f903a = i;
        this.f904b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f903a;
        Object obj = this.f904b;
        switch (i) {
            case 0:
                ((DefaultVideoSink) obj).lambda$handleInputFrame$2();
                break;
            default:
                ((VideoFrameReleaseHelper.VSyncSamplerV33) obj).lambda$onVsync$0();
                break;
        }
    }
}
