package androidx.media3.exoplayer.source;

/* JADX INFO: renamed from: androidx.media3.exoplayer.source.d */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0323d implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f860a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ProgressiveMediaPeriod f861b;

    public /* synthetic */ RunnableC0323d(ProgressiveMediaPeriod progressiveMediaPeriod, int i) {
        this.f860a = i;
        this.f861b = progressiveMediaPeriod;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f860a;
        ProgressiveMediaPeriod progressiveMediaPeriod = this.f861b;
        switch (i) {
            case 0:
                progressiveMediaPeriod.lambda$onLengthKnown$2();
                break;
            case 1:
                progressiveMediaPeriod.maybeFinishPrepare();
                break;
            default:
                progressiveMediaPeriod.lambda$new$0();
                break;
        }
    }
}
