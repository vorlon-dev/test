package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final enum nh1 extends ji1 {
    public nh1() {
        super("InColumnGroup", 11);
    }

    @Override // p000.ji1
    /* JADX INFO: renamed from: d */
    public final boolean mo383d(ag4 ag4Var, kh1 kh1Var) {
        if (ji1.m6516a(ag4Var)) {
            kh1Var.m6812u((sf4) ag4Var, false);
            return true;
        }
        int iM1357C = ba0.m1357C(ag4Var.f299a);
        if (iM1357C == 0) {
            kh1Var.m6802k(this);
            return true;
        }
        di1 di1Var = ji1.f8481d;
        if (iM1357C != 1) {
            if (iM1357C != 2) {
                if (iM1357C == 3) {
                    kh1Var.m6814w((tf4) ag4Var);
                    return true;
                }
                if (iM1357C != 6) {
                    return m7733e(ag4Var, kh1Var);
                }
                if (kh1Var.m6800i("html")) {
                    return true;
                }
                return m7733e(ag4Var, kh1Var);
            }
            String strM11600l = ((wf4) ag4Var).m11600l();
            strM11600l.getClass();
            if (strM11600l.equals("template")) {
                di1Var.mo383d(ag4Var, kh1Var);
                return true;
            }
            if (!strM11600l.equals("colgroup")) {
                return m7733e(ag4Var, kh1Var);
            }
            if (!kh1Var.m6800i(strM11600l)) {
                kh1Var.m6802k(this);
                return false;
            }
            kh1Var.m6779F();
            kh1Var.f9226l = ji1.f8486x;
            return true;
        }
        xf4 xf4Var = (xf4) ag4Var;
        String strM11600l2 = xf4Var.m11600l();
        strM11600l2.getClass();
        switch (strM11600l2) {
            case "template":
                di1Var.mo383d(ag4Var, kh1Var);
                return true;
            case "col":
                kh1Var.m6816y(xf4Var);
                return true;
            case "html":
                return ji1.f8484v.mo383d(ag4Var, kh1Var);
            default:
                return m7733e(ag4Var, kh1Var);
        }
    }

    /* JADX INFO: renamed from: e */
    public final boolean m7733e(ag4 ag4Var, kh1 kh1Var) {
        if (!kh1Var.m6800i("colgroup")) {
            kh1Var.m6802k(this);
            return false;
        }
        kh1Var.m6779F();
        kh1Var.f9226l = ji1.f8486x;
        kh1Var.m6782I(ag4Var);
        return true;
    }
}
