package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final enum yh1 extends ji1 {
    public yh1() {
        super("AfterAfterBody", 21);
    }

    @Override // p000.ji1
    /* JADX INFO: renamed from: d */
    public final boolean mo383d(ag4 ag4Var, kh1 kh1Var) {
        if (ag4Var.m362a()) {
            kh1Var.m6814w((tf4) ag4Var);
            return true;
        }
        if (ag4Var.m363b() || (ag4Var.m366e() && ((xf4) ag4Var).m11600l().equals("html"))) {
            return ji1.f8484v.mo383d(ag4Var, kh1Var);
        }
        if (ji1.m6516a(ag4Var)) {
            kh1Var.m6813v((sf4) ag4Var, kh1Var.f9218d);
            return true;
        }
        if (ag4Var.m364c()) {
            return true;
        }
        kh1Var.m6802k(this);
        kh1Var.m6789P();
        return kh1Var.m6782I(ag4Var);
    }
}
