package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class az1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1227a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ iz1 f1228b;

    public /* synthetic */ az1(iz1 iz1Var, int i) {
        this.f1227a = i;
        this.f1228b = iz1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1227a) {
            case 0:
                iz1 iz1Var = this.f1228b;
                iz1Var.f7659p = null;
                iz1Var.f7652i.mo4751q(2, "CONNECTING after backoff");
                iz1.m5809f(iz1Var, x60.f18733a);
                iz1.m5810g(iz1Var);
                break;
            case 1:
                if (this.f1228b.f7666w.f19441a == x60.f18736d) {
                    this.f1228b.f7652i.mo4751q(2, "CONNECTING as requested");
                    iz1.m5809f(this.f1228b, x60.f18733a);
                    iz1.m5810g(this.f1228b);
                }
                break;
            default:
                iz1 iz1Var2 = this.f1228b;
                iz1Var2.f7652i.mo4751q(2, "Terminated");
                eg2 eg2Var = ((dg2) iz1Var2.f7647d.f18596c).f3663C;
                eg2Var.f4318A.remove(iz1Var2);
                eg2.m3385p(eg2Var);
                break;
        }
    }
}
