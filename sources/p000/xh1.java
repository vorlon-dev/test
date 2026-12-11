package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final enum xh1 extends ji1 {
    public xh1() {
        super("AfterFrameset", 20);
    }

    @Override // p000.ji1
    /* JADX INFO: renamed from: d */
    public final boolean mo383d(ag4 ag4Var, kh1 kh1Var) {
        if (ji1.m6516a(ag4Var)) {
            kh1Var.m6812u((sf4) ag4Var, false);
            return true;
        }
        if (ag4Var.m362a()) {
            kh1Var.m6814w((tf4) ag4Var);
            return true;
        }
        if (ag4Var.m363b()) {
            kh1Var.m6802k(this);
            return false;
        }
        if (ag4Var.m366e() && ((xf4) ag4Var).m11600l().equals("html")) {
            return ji1.f8484v.mo383d(ag4Var, kh1Var);
        }
        if (ag4Var.m365d() && ((wf4) ag4Var).m11600l().equals("html")) {
            kh1Var.f9226l = ji1.f8475L;
            return true;
        }
        if (ag4Var.m366e() && ((xf4) ag4Var).m11600l().equals("noframes")) {
            return ji1.f8481d.mo383d(ag4Var, kh1Var);
        }
        if (ag4Var.m364c()) {
            return true;
        }
        kh1Var.m6802k(this);
        return false;
    }
}
