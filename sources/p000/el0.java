package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class el0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4459a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ gl0 f4460b;

    public /* synthetic */ el0(gl0 gl0Var, int i) {
        this.f4459a = i;
        this.f4460b = gl0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f4459a;
        gl0 gl0Var = this.f4460b;
        switch (i) {
            case 0:
                gl0Var.f5992c.mo3247i();
                break;
            case 1:
                gl0Var.m4227o();
                break;
            case 2:
                gl0Var.f5992c.flush();
                break;
            default:
                gl0Var.f5992c.mo3250l();
                break;
        }
    }
}
