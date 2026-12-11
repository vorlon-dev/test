package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final enum kg4 extends yi4 {
    public kg4() {
        super("RCDATAEndTagName", 12);
    }

    /* JADX INFO: renamed from: e */
    public static void m6763e(gg4 gg4Var, C2393jy c2393jy) {
        gg4Var.m4166h("</");
        gg4Var.m4166h(gg4Var.f5882f.m1568x());
        c2393jy.m6636j0();
        gg4Var.m4173o(yi4.f19745c);
    }

    @Override // p000.yi4
    /* JADX INFO: renamed from: d */
    public final void mo370d(gg4 gg4Var, C2393jy c2393jy) {
        if (c2393jy.m6629d0()) {
            String strM6616Q = c2393jy.m6616Q(new C0522cg(15));
            gg4Var.f5886j.m11597i(strM6616Q);
            gg4Var.f5882f.m1555j(strM6616Q);
            return;
        }
        char cM6637p = c2393jy.m6637p();
        if (cM6637p == '\t' || cM6637p == '\n' || cM6637p == '\f' || cM6637p == '\r' || cM6637p == ' ') {
            if (gg4Var.m4172n()) {
                gg4Var.m4173o(yi4.f19737W);
                return;
            } else {
                m6763e(gg4Var, c2393jy);
                return;
            }
        }
        if (cM6637p == '/') {
            if (gg4Var.m4172n()) {
                gg4Var.m4173o(yi4.f19750e0);
                return;
            } else {
                m6763e(gg4Var, c2393jy);
                return;
            }
        }
        if (cM6637p != '>') {
            m6763e(gg4Var, c2393jy);
        } else if (!gg4Var.m4172n()) {
            m6763e(gg4Var, c2393jy);
        } else {
            gg4Var.m4169k();
            gg4Var.m4173o(yi4.f19741a);
        }
    }
}
