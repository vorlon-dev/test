package androidx.media3.exoplayer.drm;

/* JADX INFO: renamed from: androidx.media3.exoplayer.drm.d */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0206d implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f737a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f738b;

    public /* synthetic */ RunnableC0206d(Object obj, int i) {
        this.f737a = i;
        this.f738b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f737a;
        Object obj = this.f738b;
        switch (i) {
            case 0:
                ((DefaultDrmSessionManager.PreacquiredSessionReference) obj).lambda$release$1();
                break;
            default:
                ((DefaultDrmSession) obj).release(null);
                break;
        }
    }
}
