package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final enum ih4 extends yi4 {
    public ih4() {
        super("AttributeName", 34);
    }

    @Override // p000.yi4
    /* JADX INFO: renamed from: d */
    public final void mo370d(gg4 gg4Var, C2393jy c2393jy) {
        c2393jy.m6632g0();
        String strM6619U = c2393jy.m6619U(yi4.f19718G0);
        yf4 yf4Var = gg4Var.f5886j;
        yf4Var.getClass();
        yf4Var.f19648h.m1555j(strM6619U.replace((char) 0, (char) 65533));
        char cM6637p = c2393jy.m6637p();
        jh4 jh4Var = yi4.f19739Y;
        if (cM6637p == '\t' || cM6637p == '\n' || cM6637p == '\f' || cM6637p == '\r' || cM6637p == ' ') {
            gg4Var.m4173o(jh4Var);
            return;
        }
        if (cM6637p != '\"' && cM6637p != '\'') {
            if (cM6637p == '/') {
                gg4Var.m4173o(yi4.f19750e0);
                return;
            }
            rg4 rg4Var = yi4.f19741a;
            if (cM6637p == 65535) {
                gg4Var.m4170l(this);
                gg4Var.m4173o(rg4Var);
                return;
            }
            switch (cM6637p) {
                case '=':
                    gg4Var.m4173o(yi4.f19740Z);
                    return;
                case '>':
                    gg4Var.m4169k();
                    gg4Var.m4173o(rg4Var);
                    return;
                case '?':
                    if (gg4Var.f5883g == 2 && (gg4Var.f5886j instanceof zf4)) {
                        gg4Var.m4173o(jh4Var);
                        return;
                    }
                    break;
            }
            gg4Var.f5886j.f19648h.m1554i(cM6637p);
            return;
        }
        gg4Var.m4171m(this);
        gg4Var.f5886j.f19648h.m1554i(cM6637p);
    }
}
