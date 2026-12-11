package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class xx4 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final yx4 f19269a;

    /* JADX INFO: renamed from: b */
    public final gx4 f19270b;

    public xx4(yx4 yx4Var, gx4 gx4Var) {
        this.f19269a = yx4Var;
        this.f19270b = gx4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f19269a.f20113d) {
            try {
                if (((xx4) this.f19269a.f20111b.remove(this.f19270b)) != null) {
                    tk0 tk0Var = (tk0) this.f19269a.f20112c.remove(this.f19270b);
                    if (tk0Var != null) {
                        gx4 gx4Var = this.f19270b;
                        xc2.m11246h().m11249c(tk0.f16153B, "Exceeded time limits on execution for " + gx4Var);
                        tk0Var.f16162w.execute(new sk0(tk0Var, 0));
                    }
                } else {
                    xc2.m11246h().m11249c("WrkTimerRunnable", "Timer with " + this.f19270b + " is already marked as complete.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
