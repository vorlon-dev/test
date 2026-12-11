package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final enum ph1 extends ji1 {
    public ph1() {
        super("InRow", 13);
    }

    @Override // p000.ji1
    /* JADX INFO: renamed from: d */
    public final boolean mo383d(ag4 ag4Var, kh1 kh1Var) {
        boolean zM366e = ag4Var.m366e();
        ii1 ii1Var = ji1.f8486x;
        oh1 oh1Var = ji1.f8465B;
        if (zM366e) {
            xf4 xf4Var = (xf4) ag4Var;
            String strM11600l = xf4Var.m11600l();
            if (j74.m6345d(strM11600l, u30.f16734w)) {
                kh1Var.m6797f();
                kh1Var.m6815x(xf4Var);
                kh1Var.f9226l = ji1.f8467D;
                kh1Var.f9231q.add(null);
                return true;
            }
            if (!j74.m6345d(strM11600l, u30.f16694E)) {
                return ii1Var.mo383d(ag4Var, kh1Var);
            }
            if (!kh1Var.m6811t("tr")) {
                kh1Var.m6802k(this);
                return false;
            }
            kh1Var.m6797f();
            kh1Var.m6779F();
            kh1Var.f9226l = oh1Var;
            return kh1Var.m6782I(ag4Var);
        }
        if (!ag4Var.m365d()) {
            return ii1Var.mo383d(ag4Var, kh1Var);
        }
        String strM11600l2 = ((wf4) ag4Var).m11600l();
        if (strM11600l2.equals("tr")) {
            if (!kh1Var.m6811t(strM11600l2)) {
                kh1Var.m6802k(this);
                return false;
            }
            kh1Var.m6797f();
            kh1Var.m6779F();
            kh1Var.f9226l = oh1Var;
            return true;
        }
        if (strM11600l2.equals("table")) {
            if (!kh1Var.m6811t("tr")) {
                kh1Var.m6802k(this);
                return false;
            }
            kh1Var.m6797f();
            kh1Var.m6779F();
            kh1Var.f9226l = oh1Var;
            return kh1Var.m6782I(ag4Var);
        }
        if (!j74.m6345d(strM11600l2, u30.f16731t)) {
            if (!j74.m6345d(strM11600l2, u30.f16695F)) {
                return ii1Var.mo383d(ag4Var, kh1Var);
            }
            kh1Var.m6802k(this);
            return false;
        }
        if (!kh1Var.m6811t(strM11600l2)) {
            kh1Var.m6802k(this);
            return false;
        }
        if (!kh1Var.m6811t("tr")) {
            return false;
        }
        kh1Var.m6797f();
        kh1Var.m6779F();
        kh1Var.f9226l = oh1Var;
        return kh1Var.m6782I(ag4Var);
    }
}
