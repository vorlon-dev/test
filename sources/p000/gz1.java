package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class gz1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6254a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ pe6 f6255b;

    public /* synthetic */ gz1(pe6 pe6Var, int i) {
        this.f6254a = i;
        this.f6255b = pe6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6254a) {
            case 0:
                pe6 pe6Var = this.f6255b;
                iz1 iz1Var = (iz1) pe6Var.f13395c;
                iz1Var.f7657n = null;
                if (iz1Var.f7667x == null) {
                    ez1 ez1Var = iz1Var.f7664u;
                    ez1 ez1Var2 = (ez1) pe6Var.f13394b;
                    if (ez1Var == ez1Var2) {
                        iz1Var.f7665v = ez1Var2;
                        iz1 iz1Var2 = (iz1) this.f6255b.f13395c;
                        iz1Var2.f7664u = null;
                        iz1.m5809f(iz1Var2, x60.f18734b);
                    }
                } else {
                    jd1.m6401A(iz1Var.f7665v == null, "Unexpected non-null activeTransport");
                    pe6 pe6Var2 = this.f6255b;
                    ((ez1) pe6Var2.f13394b).mo1995b(((iz1) pe6Var2.f13395c).f7667x);
                }
                break;
            default:
                pe6 pe6Var3 = this.f6255b;
                ((iz1) pe6Var3.f13395c).f7662s.remove((ez1) pe6Var3.f13394b);
                if (((iz1) this.f6255b.f13395c).f7666w.f19441a == x60.f18737e && ((iz1) this.f6255b.f13395c).f7662s.isEmpty()) {
                    iz1 iz1Var3 = (iz1) this.f6255b.f13395c;
                    iz1Var3.f7654k.execute(new az1(iz1Var3, 2));
                    break;
                }
                break;
        }
    }
}
