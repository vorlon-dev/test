package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class al0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f417a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ r55 f418b;

    public /* synthetic */ al0(r55 r55Var, int i) {
        this.f417a = i;
        this.f418b = r55Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f417a;
        r55 r55Var = this.f418b;
        switch (i) {
            case 0:
                r55Var.m9461n(true);
                break;
            case 1:
                r55Var.m9461n(false);
                break;
            default:
                eg2 eg2Var = (eg2) r55Var.f14600b;
                jd1.m6401A(eg2Var.f4324G.get(), "Channel must have been shut down");
                eg2Var.f4326I = true;
                eg2Var.m3397v(false);
                eg2.m3384o(eg2Var);
                eg2.m3385p(eg2Var);
                break;
        }
    }
}
