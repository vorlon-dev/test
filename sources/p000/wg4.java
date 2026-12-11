package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final enum wg4 extends yi4 {
    public wg4() {
        super("ScriptDataEscapedDashDash", 23);
    }

    @Override // p000.yi4
    /* JADX INFO: renamed from: d */
    public final void mo370d(gg4 gg4Var, C2393jy c2393jy) {
        if (c2393jy.m6622X()) {
            gg4Var.m4170l(this);
            gg4Var.m4173o(yi4.f19741a);
            return;
        }
        char cM6637p = c2393jy.m6637p();
        ug4 ug4Var = yi4.f19725K;
        if (cM6637p == 0) {
            gg4Var.m4171m(this);
            gg4Var.m4164f((char) 65533);
            gg4Var.m4173o(ug4Var);
        } else {
            if (cM6637p == '-') {
                gg4Var.m4164f(cM6637p);
                return;
            }
            if (cM6637p == '<') {
                gg4Var.m4173o(yi4.f19728N);
            } else if (cM6637p != '>') {
                gg4Var.m4164f(cM6637p);
                gg4Var.m4173o(ug4Var);
            } else {
                gg4Var.m4164f(cM6637p);
                gg4Var.m4173o(yi4.f19751f);
            }
        }
    }
}
