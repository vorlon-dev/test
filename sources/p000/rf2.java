package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class rf2 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f14728a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ eg2 f14729b;

    public /* synthetic */ rf2(eg2 eg2Var, int i) {
        this.f14728a = i;
        this.f14729b = eg2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f14728a) {
            case 0:
                this.f14729b.m3393q(true);
                break;
            case 1:
                eg2 eg2Var = this.f14729b;
                if (!eg2Var.f4324G.get() && eg2Var.f4370x != null) {
                    eg2Var.m3393q(false);
                    eg2.m3383n(eg2Var);
                    break;
                }
                break;
            case 2:
                this.f14729b.m3394r();
                if (this.f14729b.f4371y != null) {
                    this.f14729b.f4371y.getClass();
                }
                xf2 xf2Var = this.f14729b.f4370x;
                if (xf2Var != null) {
                    ((o92) xf2Var.f18927o.f1864b).mo4463e();
                }
                break;
            case 3:
                eg2 eg2Var2 = this.f14729b;
                eg2Var2.f4332O.mo4751q(2, "Entering SHUTDOWN state");
                eg2Var2.f4364r.m187b(x60.f18737e);
                break;
            case 4:
                eg2 eg2Var3 = this.f14729b;
                if (!eg2Var3.f4325H) {
                    eg2Var3.f4325H = true;
                    eg2.m3384o(eg2Var3);
                    break;
                }
                break;
            default:
                eg2 eg2Var4 = this.f14729b;
                if (eg2Var4.f4370x != null) {
                    eg2.m3383n(eg2Var4);
                    break;
                }
                break;
        }
    }
}
