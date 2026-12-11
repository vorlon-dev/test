package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final enum th1 extends ji1 {
    public th1() {
        super("InTemplate", 17);
    }

    @Override // p000.ji1
    /* JADX INFO: renamed from: d */
    public final boolean mo383d(ag4 ag4Var, kh1 kh1Var) {
        int iM1357C = ba0.m1357C(ag4Var.f299a);
        gi1 gi1Var = ji1.f8484v;
        if (iM1357C != 0) {
            di1 di1Var = ji1.f8481d;
            if (iM1357C == 1) {
                String strM11600l = ((xf4) ag4Var).m11600l();
                if (j74.m6345d(strM11600l, u30.f16701L)) {
                    di1Var.mo383d(ag4Var, kh1Var);
                    return true;
                }
                if (j74.m6345d(strM11600l, u30.f16702M)) {
                    kh1Var.m6781H();
                    ii1 ii1Var = ji1.f8486x;
                    kh1Var.m6785L(ii1Var);
                    kh1Var.f9226l = ii1Var;
                    return kh1Var.m6782I(ag4Var);
                }
                if (strM11600l.equals("col")) {
                    kh1Var.m6781H();
                    nh1 nh1Var = ji1.f8464A;
                    kh1Var.m6785L(nh1Var);
                    kh1Var.f9226l = nh1Var;
                    return kh1Var.m6782I(ag4Var);
                }
                if (strM11600l.equals("tr")) {
                    kh1Var.m6781H();
                    oh1 oh1Var = ji1.f8465B;
                    kh1Var.m6785L(oh1Var);
                    kh1Var.f9226l = oh1Var;
                    return kh1Var.m6782I(ag4Var);
                }
                if (!strM11600l.equals("td") && !strM11600l.equals("th")) {
                    kh1Var.m6781H();
                    kh1Var.m6785L(gi1Var);
                    kh1Var.f9226l = gi1Var;
                    return kh1Var.m6782I(ag4Var);
                }
                kh1Var.m6781H();
                ph1 ph1Var = ji1.f8466C;
                kh1Var.m6785L(ph1Var);
                kh1Var.f9226l = ph1Var;
                return kh1Var.m6782I(ag4Var);
            }
            if (iM1357C == 2) {
                if (((wf4) ag4Var).m11600l().equals("template")) {
                    di1Var.mo383d(ag4Var, kh1Var);
                    return true;
                }
                kh1Var.m6802k(this);
                return false;
            }
            if (iM1357C != 3 && iM1357C != 4) {
                if (iM1357C != 6) {
                    C0522cg.m1953m("Unexpected state: ".concat(vc4.m10673z(ag4Var.f299a)));
                    return false;
                }
                if (kh1Var.m6777C("template")) {
                    kh1Var.m6802k(this);
                    kh1Var.m6780G("template");
                    kh1Var.m6794c();
                    kh1Var.m6781H();
                    kh1Var.m6790Q();
                    if (kh1Var.f9226l != ji1.f8470G && kh1Var.f9232r.size() < 12) {
                        return kh1Var.m6782I(ag4Var);
                    }
                }
                return true;
            }
        }
        gi1Var.mo383d(ag4Var, kh1Var);
        return true;
    }
}
