package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final enum hi1 extends ji1 {
    public hi1() {
        super("Text", 7);
    }

    @Override // p000.ji1
    /* JADX INFO: renamed from: d */
    public final boolean mo383d(ag4 ag4Var, kh1 kh1Var) {
        if (ag4Var.f299a == 5) {
            kh1Var.m6812u((sf4) ag4Var, false);
            return true;
        }
        if (!ag4Var.m364c()) {
            if (!ag4Var.m365d()) {
                return true;
            }
            kh1Var.m6779F();
            kh1Var.f9226l = kh1Var.f9227m;
            return true;
        }
        kh1Var.m6802k(this);
        kh1Var.m6779F();
        ji1 ji1Var = kh1Var.f9227m;
        kh1Var.f9226l = ji1Var;
        if (ji1Var == ji1.f8485w) {
            kh1Var.f9226l = ji1.f8484v;
        }
        return kh1Var.m6782I(ag4Var);
    }
}
