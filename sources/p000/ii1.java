package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final enum ii1 extends ji1 {
    public ii1() {
        super("InTable", 8);
    }

    @Override // p000.ji1
    /* JADX INFO: renamed from: d */
    public final boolean mo383d(ag4 ag4Var, kh1 kh1Var) {
        if (ag4Var.f299a == 5 && j74.m6345d(kh1Var.m6799h().f6074d.f7131c, u30.f16691B)) {
            kh1Var.f9233s.clear();
            kh1Var.f9227m = kh1Var.f9226l;
            kh1Var.f9226l = ji1.f8487y;
            return kh1Var.m6782I(ag4Var);
        }
        if (ag4Var.m362a()) {
            kh1Var.m6814w((tf4) ag4Var);
            return true;
        }
        if (ag4Var.m363b()) {
            kh1Var.m6802k(this);
            return false;
        }
        boolean zM366e = ag4Var.m366e();
        di1 di1Var = ji1.f8481d;
        if (!zM366e) {
            if (!ag4Var.m365d()) {
                if (!ag4Var.m364c()) {
                    m4943e(ag4Var, kh1Var);
                    return true;
                }
                if (kh1Var.m6800i("html")) {
                    kh1Var.m6802k(this);
                }
                return true;
            }
            String strM11600l = ((wf4) ag4Var).m11600l();
            if (strM11600l.equals("table")) {
                if (!kh1Var.m6811t(strM11600l)) {
                    kh1Var.m6802k(this);
                    return false;
                }
                kh1Var.m6780G("table");
                kh1Var.m6790Q();
                return true;
            }
            if (j74.m6345d(strM11600l, u30.f16690A)) {
                kh1Var.m6802k(this);
                return false;
            }
            if (strM11600l.equals("template")) {
                di1Var.mo383d(ag4Var, kh1Var);
                return true;
            }
            m4943e(ag4Var, kh1Var);
            return true;
        }
        xf4 xf4Var = (xf4) ag4Var;
        String strM11600l2 = xf4Var.m11600l();
        if (strM11600l2.equals("caption")) {
            kh1Var.m6796e();
            kh1Var.f9231q.add(null);
            kh1Var.m6815x(xf4Var);
            kh1Var.f9226l = ji1.f8488z;
            return true;
        }
        if (strM11600l2.equals("colgroup")) {
            kh1Var.m6796e();
            kh1Var.m6815x(xf4Var);
            kh1Var.f9226l = ji1.f8464A;
            return true;
        }
        if (strM11600l2.equals("col")) {
            kh1Var.m6796e();
            kh1Var.m6784K("colgroup");
            return kh1Var.m6782I(ag4Var);
        }
        if (j74.m6345d(strM11600l2, u30.f16731t)) {
            kh1Var.m6796e();
            kh1Var.m6815x(xf4Var);
            kh1Var.f9226l = ji1.f8465B;
            return true;
        }
        if (j74.m6345d(strM11600l2, u30.f16732u)) {
            kh1Var.m6796e();
            kh1Var.m6784K("tbody");
            return kh1Var.m6782I(ag4Var);
        }
        if (strM11600l2.equals("table")) {
            kh1Var.m6802k(this);
            if (kh1Var.m6811t(strM11600l2)) {
                kh1Var.m6780G(strM11600l2);
                if (kh1Var.m6790Q()) {
                    return kh1Var.m6782I(ag4Var);
                }
                kh1Var.m6815x(xf4Var);
                return true;
            }
        } else {
            if (j74.m6345d(strM11600l2, u30.f16733v)) {
                return di1Var.mo383d(ag4Var, kh1Var);
            }
            if (strM11600l2.equals("input")) {
                C2998xf c2998xf = xf4Var.f19647g;
                if (c2998xf == null || !c2998xf.m11279f("type").equalsIgnoreCase("hidden")) {
                    m4943e(ag4Var, kh1Var);
                    return true;
                }
                kh1Var.m6816y(xf4Var);
                return true;
            }
            if (!strM11600l2.equals("form")) {
                m4943e(ag4Var, kh1Var);
                return true;
            }
            kh1Var.m6802k(this);
            if (kh1Var.f9230p == null && !kh1Var.m6777C("template")) {
                kh1Var.m6776A(xf4Var, false, false);
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public final void m4943e(ag4 ag4Var, kh1 kh1Var) {
        kh1Var.m6802k(this);
        kh1Var.f9236v = true;
        ji1.f8484v.mo383d(ag4Var, kh1Var);
        kh1Var.f9236v = false;
    }
}
