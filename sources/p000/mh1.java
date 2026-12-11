package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final enum mh1 extends ji1 {
    public mh1() {
        super("InCaption", 10);
    }

    @Override // p000.ji1
    /* JADX INFO: renamed from: d */
    public final boolean mo383d(ag4 ag4Var, kh1 kh1Var) {
        boolean zM365d = ag4Var.m365d();
        ii1 ii1Var = ji1.f8486x;
        if (zM365d && ((wf4) ag4Var).m11600l().equals("caption")) {
            if (!kh1Var.m6811t("caption")) {
                kh1Var.m6802k(this);
                return false;
            }
            kh1Var.m6805n(false);
            if (!kh1Var.m6800i("caption")) {
                kh1Var.m6802k(this);
            }
            kh1Var.m6780G("caption");
            kh1Var.m6794c();
            kh1Var.f9226l = ii1Var;
            return true;
        }
        if ((!ag4Var.m366e() || !j74.m6345d(((xf4) ag4Var).m11600l(), u30.f16737z)) && (!ag4Var.m365d() || !((wf4) ag4Var).m11600l().equals("table"))) {
            if (!ag4Var.m365d() || !j74.m6345d(((wf4) ag4Var).m11600l(), u30.f16700K)) {
                return ji1.f8484v.mo383d(ag4Var, kh1Var);
            }
            kh1Var.m6802k(this);
            return false;
        }
        if (!kh1Var.m6811t("caption")) {
            kh1Var.m6802k(this);
            return false;
        }
        kh1Var.m6805n(false);
        if (!kh1Var.m6800i("caption")) {
            kh1Var.m6802k(this);
        }
        kh1Var.m6780G("caption");
        kh1Var.m6794c();
        kh1Var.f9226l = ii1Var;
        ii1Var.mo383d(ag4Var, kh1Var);
        return true;
    }
}
