package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final enum wh1 extends ji1 {
    public wh1() {
        super("InFrameset", 19);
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
        if (!ag4Var.m366e()) {
            if (ag4Var.m365d() && ((wf4) ag4Var).m11600l().equals("frameset")) {
                if (!kh1Var.m6800i("frameset")) {
                    kh1Var.m6802k(this);
                    return false;
                }
                kh1Var.m6779F();
                if (!kh1Var.m6800i("frameset")) {
                    kh1Var.f9226l = ji1.f8473J;
                    return true;
                }
            } else {
                if (!ag4Var.m364c()) {
                    kh1Var.m6802k(this);
                    return false;
                }
                if (!kh1Var.m6800i("html")) {
                    kh1Var.m6802k(this);
                }
            }
            return true;
        }
        xf4 xf4Var = (xf4) ag4Var;
        String strM11600l = xf4Var.m11600l();
        strM11600l.getClass();
        switch (strM11600l) {
            case "frameset":
                kh1Var.m6815x(xf4Var);
                return true;
            case "html":
                return ji1.f8484v.mo383d(xf4Var, kh1Var);
            case "frame":
                kh1Var.m6816y(xf4Var);
                return true;
            case "noframes":
                return ji1.f8481d.mo383d(xf4Var, kh1Var);
            default:
                kh1Var.m6802k(this);
                return false;
        }
    }
}
