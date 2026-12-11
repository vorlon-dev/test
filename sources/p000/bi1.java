package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final enum bi1 extends ji1 {
    public bi1() {
        super("BeforeHtml", 1);
    }

    @Override // p000.ji1
    /* JADX INFO: renamed from: d */
    public final boolean mo383d(ag4 ag4Var, kh1 kh1Var) {
        if (ag4Var.m363b()) {
            kh1Var.m6802k(this);
            return false;
        }
        if (ag4Var.m362a()) {
            kh1Var.m6814w((tf4) ag4Var);
            return true;
        }
        if (ji1.m6516a(ag4Var)) {
            kh1Var.m6812u((sf4) ag4Var, false);
            return true;
        }
        boolean zM366e = ag4Var.m366e();
        ci1 ci1Var = ji1.f8480c;
        if (zM366e) {
            xf4 xf4Var = (xf4) ag4Var;
            if (xf4Var.m11600l().equals("html")) {
                kh1Var.m6815x(xf4Var);
                kh1Var.f9226l = ci1Var;
                return true;
            }
        }
        if (ag4Var.m365d() && j74.m6345d(((wf4) ag4Var).m11600l(), u30.f16718g)) {
            kh1Var.m6784K("html");
            kh1Var.f9226l = ci1Var;
            return kh1Var.m6782I(ag4Var);
        }
        if (ag4Var.m365d()) {
            kh1Var.m6802k(this);
            return false;
        }
        kh1Var.m6784K("html");
        kh1Var.f9226l = ci1Var;
        return kh1Var.m6782I(ag4Var);
    }
}
