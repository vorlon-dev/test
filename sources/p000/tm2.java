package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class tm2 extends AbstractC2503m0 implements Runnable {

    /* JADX INFO: renamed from: w */
    public final Runnable f16277w;

    public tm2(Runnable runnable) {
        runnable.getClass();
        this.f16277w = runnable;
    }

    @Override // p000.AbstractC2856u0
    /* JADX INFO: renamed from: j */
    public final String mo6376j() {
        return "task=[" + this.f16277w + "]";
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f16277w.run();
        } catch (Throwable th) {
            m10224m(th);
            throw th;
        }
    }
}
