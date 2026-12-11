package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final enum uh1 extends ji1 {
    public uh1() {
        super("AfterBody", 18);
    }

    @Override // p000.ji1
    /* JADX INFO: renamed from: d */
    public final boolean mo383d(ag4 ag4Var, kh1 kh1Var) {
        gq0 gq0VarM6806o = kh1Var.m6806o("html");
        boolean zM6516a = ji1.m6516a(ag4Var);
        gi1 gi1Var = ji1.f8484v;
        if (zM6516a) {
            if (gq0VarM6806o != null) {
                kh1Var.m6813v((sf4) ag4Var, gq0VarM6806o);
                return true;
            }
            gi1Var.mo383d(ag4Var, kh1Var);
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
            return gi1Var.mo383d(ag4Var, kh1Var);
        }
        if (ag4Var.m365d() && ((wf4) ag4Var).m11600l().equals("html")) {
            kh1Var.f9226l = ji1.f8474K;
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
