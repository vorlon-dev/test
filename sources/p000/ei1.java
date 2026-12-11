package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final enum ei1 extends ji1 {
    public ei1() {
        super("InHeadNoscript", 4);
    }

    @Override // p000.ji1
    /* JADX INFO: renamed from: d */
    public final boolean mo383d(ag4 ag4Var, kh1 kh1Var) {
        if (ag4Var.m363b()) {
            kh1Var.m6802k(this);
            return true;
        }
        if (ag4Var.m366e() && ((xf4) ag4Var).m11600l().equals("html")) {
            return ji1.f8484v.mo383d(ag4Var, kh1Var);
        }
        boolean zM365d = ag4Var.m365d();
        di1 di1Var = ji1.f8481d;
        if (zM365d && ((wf4) ag4Var).m11600l().equals("noscript")) {
            kh1Var.m6779F();
            kh1Var.f9226l = di1Var;
            return true;
        }
        if (ji1.m6516a(ag4Var) || ag4Var.m362a() || (ag4Var.m366e() && j74.m6345d(((xf4) ag4Var).m11600l(), u30.f16719h))) {
            return di1Var.mo383d(ag4Var, kh1Var);
        }
        if (ag4Var.m365d() && ((wf4) ag4Var).m11600l().equals("br")) {
            kh1Var.m6802k(this);
            sf4 sf4Var = new sf4();
            String string = ag4Var.toString();
            bm0 bm0Var = sf4Var.f15422d;
            bm0Var.m1565u();
            bm0Var.f1636b = string;
            kh1Var.m6812u(sf4Var, false);
            return true;
        }
        if ((ag4Var.m366e() && j74.m6345d(((xf4) ag4Var).m11600l(), u30.f16699J)) || ag4Var.m365d()) {
            kh1Var.m6802k(this);
            return false;
        }
        kh1Var.m6802k(this);
        sf4 sf4Var2 = new sf4();
        String string2 = ag4Var.toString();
        bm0 bm0Var2 = sf4Var2.f15422d;
        bm0Var2.m1565u();
        bm0Var2.f1636b = string2;
        kh1Var.m6812u(sf4Var2, false);
        return true;
    }
}
