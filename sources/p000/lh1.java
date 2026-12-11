package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final enum lh1 extends ji1 {
    public lh1() {
        super("InTableText", 9);
    }

    @Override // p000.ji1
    /* JADX INFO: renamed from: d */
    public final boolean mo383d(ag4 ag4Var, kh1 kh1Var) {
        if (ag4Var.f299a == 5) {
            kh1Var.f9233s.add(new sf4((sf4) ag4Var));
            return true;
        }
        if (kh1Var.f9233s.size() > 0) {
            ag4 ag4Var2 = kh1Var.f9221g;
            for (sf4 sf4Var : kh1Var.f9233s) {
                kh1Var.f9221g = sf4Var;
                if (ji1.m6516a(sf4Var)) {
                    kh1Var.m6812u(sf4Var, false);
                } else {
                    kh1Var.m6802k(this);
                    boolean zM6345d = j74.m6345d(kh1Var.m6799h().f6074d.f7131c, u30.f16691B);
                    gi1 gi1Var = ji1.f8484v;
                    if (zM6345d) {
                        kh1Var.f9236v = true;
                        gi1Var.mo383d(sf4Var, kh1Var);
                        kh1Var.f9236v = false;
                    } else {
                        gi1Var.mo383d(sf4Var, kh1Var);
                    }
                }
            }
            kh1Var.f9221g = ag4Var2;
            kh1Var.f9233s.clear();
        }
        kh1Var.f9226l = kh1Var.f9227m;
        return kh1Var.m6782I(ag4Var);
    }
}
