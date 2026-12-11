package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final enum eh4 extends yi4 {
    public eh4() {
        super("ScriptDataDoubleEscapedDashDash", 30);
    }

    @Override // p000.yi4
    /* JADX INFO: renamed from: d */
    public final void mo370d(gg4 gg4Var, C2393jy c2393jy) {
        char cM6637p = c2393jy.m6637p();
        bh4 bh4Var = yi4.f19732R;
        if (cM6637p == 0) {
            gg4Var.m4171m(this);
            gg4Var.m4164f((char) 65533);
            gg4Var.m4173o(bh4Var);
            return;
        }
        if (cM6637p == '-') {
            gg4Var.m4164f(cM6637p);
            return;
        }
        if (cM6637p == '<') {
            gg4Var.m4164f(cM6637p);
            gg4Var.m4173o(yi4.f19735U);
        } else if (cM6637p == '>') {
            gg4Var.m4164f(cM6637p);
            gg4Var.m4173o(yi4.f19751f);
        } else if (cM6637p != 65535) {
            gg4Var.m4164f(cM6637p);
            gg4Var.m4173o(bh4Var);
        } else {
            gg4Var.m4170l(this);
            gg4Var.m4173o(yi4.f19741a);
        }
    }
}
