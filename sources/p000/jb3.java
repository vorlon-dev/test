package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class jb3 extends m92 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8321a = 0;

    /* JADX INFO: renamed from: b */
    public final Object f8322b;

    public jb3(k92 k92Var) {
        jd1.m6448t(k92Var, "result");
        this.f8322b = k92Var;
    }

    @Override // p000.m92
    /* JADX INFO: renamed from: a */
    public final k92 mo3351a(mb3 mb3Var) {
        int i = this.f8321a;
        Object obj = this.f8322b;
        switch (i) {
            case 0:
                return (k92) obj;
            default:
                k92 k92VarMo3351a = ((m92) obj).mo3351a(mb3Var);
                rl5 rl5Var = k92VarMo3351a.f9030a;
                if (rl5Var == null) {
                    return k92VarMo3351a;
                }
                C3045yf c3045yfMo3078l = rl5Var.mo3078l();
                return k92.m6703b(rl5Var, new o83((i83) c3045yfMo3078l.f19636a.get(q83.f13985n), k92VarMo3351a.f9031b));
        }
    }

    public String toString() {
        switch (this.f8321a) {
            case 0:
                u11 u11Var = new u11(jb3.class.getSimpleName());
                u11Var.m10230b((k92) this.f8322b, "result");
                return u11Var.toString();
            default:
                return super.toString();
        }
    }

    public jb3(m92 m92Var) {
        this.f8322b = m92Var;
    }
}
