package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final enum rh1 extends ji1 {
    public rh1() {
        super("InSelect", 15);
    }

    @Override // p000.ji1
    /* JADX INFO: renamed from: d */
    public final boolean mo383d(ag4 ag4Var, kh1 kh1Var) {
        int iM1357C = ba0.m1357C(ag4Var.f299a);
        if (iM1357C == 0) {
            kh1Var.m6802k(this);
            return false;
        }
        di1 di1Var = ji1.f8481d;
        if (iM1357C == 1) {
            xf4 xf4Var = (xf4) ag4Var;
            String strM11600l = xf4Var.m11600l();
            if (strM11600l.equals("html")) {
                return ji1.f8484v.mo383d(xf4Var, kh1Var);
            }
            if (strM11600l.equals("option")) {
                if (kh1Var.m6800i("option")) {
                    kh1Var.m6783J("option");
                }
                kh1Var.m6815x(xf4Var);
                return true;
            }
            if (strM11600l.equals("optgroup")) {
                if (kh1Var.m6800i("option")) {
                    kh1Var.m6783J("option");
                }
                if (kh1Var.m6800i("optgroup")) {
                    kh1Var.m6783J("optgroup");
                }
                kh1Var.m6815x(xf4Var);
                return true;
            }
            if (strM11600l.equals("select")) {
                kh1Var.m6802k(this);
                return kh1Var.m6783J("select");
            }
            if (!j74.m6345d(strM11600l, u30.f16696G)) {
                if (strM11600l.equals("script") || strM11600l.equals("template")) {
                    return di1Var.mo383d(ag4Var, kh1Var);
                }
                kh1Var.m6802k(this);
                return false;
            }
            kh1Var.m6802k(this);
            if (!kh1Var.m6809r("select")) {
                return false;
            }
            do {
                kh1Var.m6780G("select");
                kh1Var.m6790Q();
            } while (kh1Var.m6809r("select"));
            return kh1Var.m6782I(xf4Var);
        }
        if (iM1357C != 2) {
            if (iM1357C == 3) {
                kh1Var.m6814w((tf4) ag4Var);
                return true;
            }
            if (iM1357C == 4) {
                kh1Var.m6812u((sf4) ag4Var, false);
                return true;
            }
            if (iM1357C != 6) {
                kh1Var.m6802k(this);
                return false;
            }
            if (!kh1Var.m6800i("html")) {
                kh1Var.m6802k(this);
            }
            return true;
        }
        String strM11600l2 = ((wf4) ag4Var).m11600l();
        strM11600l2.getClass();
        switch (strM11600l2) {
            case "template":
                return di1Var.mo383d(ag4Var, kh1Var);
            case "option":
                if (kh1Var.m6800i("option")) {
                    kh1Var.m6779F();
                    return true;
                }
                kh1Var.m6802k(this);
                return true;
            case "select":
                if (!kh1Var.m6809r(strM11600l2)) {
                    kh1Var.m6802k(this);
                    return false;
                }
                kh1Var.m6780G(strM11600l2);
                kh1Var.m6790Q();
                return true;
            case "optgroup":
                if (kh1Var.m6800i("option") && kh1Var.m6792a(kh1Var.m6799h()) != null && kh1Var.m6792a(kh1Var.m6799h()).m11747o("optgroup")) {
                    kh1Var.m6783J("option");
                }
                if (kh1Var.m6800i("optgroup")) {
                    kh1Var.m6779F();
                    return true;
                }
                kh1Var.m6802k(this);
                return true;
            default:
                kh1Var.m6802k(this);
                return false;
        }
    }
}
