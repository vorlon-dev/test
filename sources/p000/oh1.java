package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final enum oh1 extends ji1 {
    public oh1() {
        super("InTableBody", 12);
    }

    @Override // p000.ji1
    /* JADX INFO: renamed from: d */
    public final boolean mo383d(ag4 ag4Var, kh1 kh1Var) {
        int iM1357C = ba0.m1357C(ag4Var.f299a);
        ii1 ii1Var = ji1.f8486x;
        if (iM1357C == 1) {
            xf4 xf4Var = (xf4) ag4Var;
            String strM11600l = xf4Var.m11600l();
            if (strM11600l.equals("tr")) {
                kh1Var.m6795d("tbody", "tfoot", "thead", "template");
                kh1Var.m6815x(xf4Var);
                kh1Var.f9226l = ji1.f8466C;
                return true;
            }
            if (!j74.m6345d(strM11600l, u30.f16734w)) {
                return j74.m6345d(strM11600l, u30.f16692C) ? m8134e(ag4Var, kh1Var) : ii1Var.mo383d(ag4Var, kh1Var);
            }
            kh1Var.m6802k(this);
            kh1Var.m6784K("tr");
            return kh1Var.m6782I(xf4Var);
        }
        if (iM1357C != 2) {
            return ii1Var.mo383d(ag4Var, kh1Var);
        }
        String strM11600l2 = ((wf4) ag4Var).m11600l();
        if (!j74.m6345d(strM11600l2, u30.f16698I)) {
            if (strM11600l2.equals("table")) {
                return m8134e(ag4Var, kh1Var);
            }
            if (!j74.m6345d(strM11600l2, u30.f16693D)) {
                return ii1Var.mo383d(ag4Var, kh1Var);
            }
            kh1Var.m6802k(this);
            return false;
        }
        if (!kh1Var.m6811t(strM11600l2)) {
            kh1Var.m6802k(this);
            return false;
        }
        kh1Var.m6795d("tbody", "tfoot", "thead", "template");
        kh1Var.m6779F();
        kh1Var.f9226l = ii1Var;
        return true;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m8134e(ag4 ag4Var, kh1 kh1Var) {
        if (!kh1Var.m6811t("tbody") && !kh1Var.m6811t("thead") && !kh1Var.m6808q("tfoot")) {
            kh1Var.m6802k(this);
            return false;
        }
        kh1Var.m6795d("tbody", "tfoot", "thead", "template");
        kh1Var.m6783J(kh1Var.m6799h().f6074d.f7131c);
        return kh1Var.m6782I(ag4Var);
    }
}
