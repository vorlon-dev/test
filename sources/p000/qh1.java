package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final enum qh1 extends ji1 {
    public qh1() {
        super("InCell", 14);
    }

    @Override // p000.ji1
    /* JADX INFO: renamed from: d */
    public final boolean mo383d(ag4 ag4Var, kh1 kh1Var) {
        boolean zM365d = ag4Var.m365d();
        gi1 gi1Var = ji1.f8484v;
        if (!zM365d) {
            if (!ag4Var.m366e() || !j74.m6345d(((xf4) ag4Var).m11600l(), u30.f16737z)) {
                return gi1Var.mo383d(ag4Var, kh1Var);
            }
            if (!kh1Var.m6811t("td") && !kh1Var.m6811t("th")) {
                kh1Var.m6802k(this);
                return false;
            }
            if (kh1Var.m6811t("td")) {
                kh1Var.m6783J("td");
            } else {
                kh1Var.m6783J("th");
            }
            return kh1Var.m6782I(ag4Var);
        }
        String strM11600l = ((wf4) ag4Var).m11600l();
        if (!j74.m6345d(strM11600l, u30.f16734w)) {
            if (j74.m6345d(strM11600l, u30.f16735x)) {
                kh1Var.m6802k(this);
                return false;
            }
            if (!j74.m6345d(strM11600l, u30.f16736y)) {
                return gi1Var.mo383d(ag4Var, kh1Var);
            }
            if (!kh1Var.m6811t(strM11600l)) {
                kh1Var.m6802k(this);
                return false;
            }
            if (kh1Var.m6811t("td")) {
                kh1Var.m6783J("td");
            } else {
                kh1Var.m6783J("th");
            }
            return kh1Var.m6782I(ag4Var);
        }
        boolean zM6811t = kh1Var.m6811t(strM11600l);
        ph1 ph1Var = ji1.f8466C;
        if (!zM6811t) {
            kh1Var.m6802k(this);
            kh1Var.f9226l = ph1Var;
            return false;
        }
        kh1Var.m6805n(false);
        if (!kh1Var.m6800i(strM11600l)) {
            kh1Var.m6802k(this);
        }
        kh1Var.m6780G(strM11600l);
        kh1Var.m6794c();
        kh1Var.f9226l = ph1Var;
        return true;
    }
}
