package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final enum ti4 extends yi4 {
    public ti4() {
        super("CdataSection", 68);
    }

    @Override // p000.yi4
    /* JADX INFO: renamed from: d */
    public final void mo370d(gg4 gg4Var, C2393jy c2393jy) {
        String strM6614o;
        int iM6631f0 = c2393jy.m6631f0("]]>");
        if (iM6631f0 != -1) {
            strM6614o = C2393jy.m6614o(c2393jy.f8787c, c2393jy.f8785a, c2393jy.f8788d, iM6631f0);
            c2393jy.f8788d += iM6631f0;
        } else {
            int i = c2393jy.f8789e;
            int i2 = c2393jy.f8788d;
            if (i - i2 < 3) {
                strM6614o = c2393jy.m6620V();
            } else {
                int i3 = i - 2;
                strM6614o = C2393jy.m6614o(c2393jy.f8787c, c2393jy.f8785a, i2, i3 - i2);
                c2393jy.f8788d = i3;
            }
        }
        gg4Var.f5882f.m1555j(strM6614o);
        if (c2393jy.m6624Z("]]>") || c2393jy.m6622X()) {
            String strM1568x = gg4Var.f5882f.m1568x();
            rf4 rf4Var = new rf4();
            bm0 bm0Var = rf4Var.f15422d;
            bm0Var.m1565u();
            bm0Var.f1636b = strM1568x;
            gg4Var.m4165g(rf4Var);
            gg4Var.m4173o(yi4.f19741a);
        }
    }
}
