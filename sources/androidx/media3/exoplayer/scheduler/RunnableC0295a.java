package androidx.media3.exoplayer.scheduler;

/* JADX INFO: renamed from: androidx.media3.exoplayer.scheduler.a */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0295a implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f839a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ RequirementsWatcher.NetworkCallback f840b;

    public /* synthetic */ RunnableC0295a(RequirementsWatcher.NetworkCallback networkCallback, int i) {
        this.f839a = i;
        this.f840b = networkCallback;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f839a;
        RequirementsWatcher.NetworkCallback networkCallback = this.f840b;
        switch (i) {
            case 0:
                networkCallback.lambda$postCheckRequirements$0();
                break;
            default:
                networkCallback.lambda$postRecheckNotMetNetworkRequirements$1();
                break;
        }
    }
}
