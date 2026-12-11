package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final enum hg4 extends yi4 {
    public hg4() {
        super("TagName", 9);
    }

    @Override // p000.yi4
    /* JADX INFO: renamed from: d */
    public final void mo370d(gg4 gg4Var, C2393jy c2393jy) {
        gg4Var.f5886j.m11597i(c2393jy.m6616Q(new C0522cg(15)));
        char cM6637p = c2393jy.m6637p();
        if (cM6637p == 0) {
            gg4Var.f5886j.m11597i(yi4.f19722I0);
            return;
        }
        if (cM6637p != ' ') {
            if (cM6637p == '/') {
                gg4Var.m4173o(yi4.f19750e0);
                return;
            }
            rg4 rg4Var = yi4.f19741a;
            if (cM6637p == '>') {
                gg4Var.m4169k();
                gg4Var.m4173o(rg4Var);
                return;
            }
            if (cM6637p == 65535) {
                gg4Var.m4170l(this);
                gg4Var.m4173o(rg4Var);
                return;
            } else if (cM6637p != '\t' && cM6637p != '\n' && cM6637p != '\f' && cM6637p != '\r') {
                yf4 yf4Var = gg4Var.f5886j;
                yf4Var.getClass();
                yf4Var.m11597i(String.valueOf(cM6637p));
                return;
            }
        }
        gg4Var.m4173o(yi4.f19737W);
    }
}
