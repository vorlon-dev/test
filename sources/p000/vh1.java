package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final enum vh1 extends ji1 {
    public vh1() {
        super("Initial", 0);
    }

    @Override // p000.ji1
    /* JADX INFO: renamed from: d */
    public final boolean mo383d(ag4 ag4Var, kh1 kh1Var) {
        if (ji1.m6516a(ag4Var)) {
            return true;
        }
        if (ag4Var.m362a()) {
            kh1Var.m6814w((tf4) ag4Var);
            return true;
        }
        boolean zM363b = ag4Var.m363b();
        bi1 bi1Var = ji1.f8479b;
        if (!zM363b) {
            kh1Var.f9218d.f17086A = 2;
            kh1Var.f9226l = bi1Var;
            return kh1Var.m6782I(ag4Var);
        }
        uf4 uf4Var = (uf4) ag4Var;
        v93 v93Var = kh1Var.f9222h;
        String strM1568x = uf4Var.f16989d.m1568x();
        v93Var.getClass();
        String strTrim = strM1568x.trim();
        if (!v93Var.f17547a) {
            strTrim = nz1.m7919y(strTrim);
        }
        String strM1568x2 = uf4Var.f16991f.m1568x();
        String strM1568x3 = uf4Var.f16992g.m1568x();
        bo0 bo0Var = new bo0(strTrim);
        oq4.m8563C(strM1568x2);
        oq4.m8563C(strM1568x3);
        C2998xf c2998xfMo4254e = bo0Var.mo4254e();
        c2998xfMo4254e.m11276a("name", strTrim);
        c2998xfMo4254e.m11276a("publicId", strM1568x2);
        c2998xfMo4254e.m11276a("systemId", strM1568x3);
        if (bo0Var.m1587F("publicId")) {
            bo0Var.mo4254e().m11276a("pubSysKey", "PUBLIC");
        } else if (bo0Var.m1587F("systemId")) {
            bo0Var.mo4254e().m11276a("pubSysKey", "SYSTEM");
        }
        String str = uf4Var.f16990e;
        if (str != null) {
            bo0Var.mo6326d("pubSysKey", str);
        }
        kh1Var.f9218d.m4242D(bo0Var);
        if (uf4Var.f16994i || !bo0Var.mo6325c("name").equals("html") || bo0Var.mo6325c("publicId").equalsIgnoreCase("HTML")) {
            kh1Var.f9218d.f17086A = 2;
        }
        kh1Var.f9226l = bi1Var;
        return true;
    }
}
