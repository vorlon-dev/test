package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final enum sh1 extends ji1 {
    public sh1() {
        super("InSelectInTable", 16);
    }

    @Override // p000.ji1
    /* JADX INFO: renamed from: d */
    public final boolean mo383d(ag4 ag4Var, kh1 kh1Var) {
        String[] strArr = u30.f16697H;
        if (ag4Var.m366e() && j74.m6345d(((xf4) ag4Var).m11600l(), strArr)) {
            kh1Var.m6802k(this);
            kh1Var.m6780G("select");
            kh1Var.m6790Q();
            return kh1Var.m6782I(ag4Var);
        }
        if (ag4Var.m365d()) {
            wf4 wf4Var = (wf4) ag4Var;
            if (j74.m6345d(wf4Var.m11600l(), strArr)) {
                kh1Var.m6802k(this);
                if (!kh1Var.m6811t(wf4Var.m11600l())) {
                    return false;
                }
                kh1Var.m6780G("select");
                kh1Var.m6790Q();
                return kh1Var.m6782I(ag4Var);
            }
        }
        return ji1.f8468E.mo383d(ag4Var, kh1Var);
    }
}
