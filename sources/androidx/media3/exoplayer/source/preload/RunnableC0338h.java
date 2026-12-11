package androidx.media3.exoplayer.source.preload;

/* JADX INFO: renamed from: androidx.media3.exoplayer.source.preload.h */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0338h implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f879a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ PreCacheHelper.ReleasableExecutorSupplier f880b;

    public /* synthetic */ RunnableC0338h(PreCacheHelper.ReleasableExecutorSupplier releasableExecutorSupplier, int i) {
        this.f879a = i;
        this.f880b = releasableExecutorSupplier;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f879a;
        PreCacheHelper.ReleasableExecutorSupplier releasableExecutorSupplier = this.f880b;
        switch (i) {
            case 0:
                releasableExecutorSupplier.lambda$onExecutorReleased$0();
                break;
            default:
                releasableExecutorSupplier.onExecutorReleased();
                break;
        }
    }
}
