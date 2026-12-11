package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final enum lh4 extends yi4 {
    public lh4() {
        super("AttributeValue_doubleQuoted", 37);
    }

    @Override // p000.yi4
    /* JADX INFO: renamed from: d */
    public final void mo370d(gg4 gg4Var, C2393jy c2393jy) {
        char c;
        c2393jy.m6632g0();
        c2393jy.m6634i();
        int i = c2393jy.f8788d;
        int i2 = c2393jy.f8789e;
        char[] cArr = c2393jy.f8787c;
        int i3 = i;
        while (i3 < i2 && (c = cArr[i3]) != 0 && c != '&' && c != '\"') {
            i3++;
        }
        c2393jy.f8788d = i3;
        String strM6614o = i3 > i ? C2393jy.m6614o(c2393jy.f8787c, c2393jy.f8785a, i, i3 - i) : "";
        if (strM6614o.length() > 0) {
            gg4Var.f5886j.f19649i.m1555j(strM6614o);
        } else {
            gg4Var.f5886j.f19650j = true;
        }
        int iM6632g0 = c2393jy.m6632g0();
        char cM6637p = c2393jy.m6637p();
        if (cM6637p == 0) {
            gg4Var.m4171m(this);
            gg4Var.f5886j.m11595g((char) 65533, iM6632g0, c2393jy.m6632g0());
            return;
        }
        if (cM6637p == '\"') {
            gg4Var.m4173o(yi4.f19748d0);
            return;
        }
        if (cM6637p != '&') {
            if (cM6637p != 65535) {
                gg4Var.f5886j.m11595g(cM6637p, iM6632g0, c2393jy.m6632g0());
                return;
            } else {
                gg4Var.m4170l(this);
                gg4Var.m4173o(yi4.f19741a);
                return;
            }
        }
        int[] iArrM4161c = gg4Var.m4161c('\"', true);
        yf4 yf4Var = gg4Var.f5886j;
        if (iArrM4161c != null) {
            yf4Var.m11596h(iM6632g0, c2393jy.m6632g0(), iArrM4161c);
        } else {
            yf4Var.m11595g('&', iM6632g0, c2393jy.m6632g0());
        }
    }
}
