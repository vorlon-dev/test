package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final enum xi4 extends yi4 {
    public xi4() {
        super("EndTagOpen", 8);
    }

    @Override // p000.yi4
    /* JADX INFO: renamed from: d */
    public final void mo370d(gg4 gg4Var, C2393jy c2393jy) {
        boolean zM6622X = c2393jy.m6622X();
        rg4 rg4Var = yi4.f19741a;
        if (zM6622X) {
            gg4Var.m4170l(this);
            gg4Var.m4166h("</");
            gg4Var.m4173o(rg4Var);
        } else if (c2393jy.m6629d0()) {
            gg4Var.m4162d(false);
            gg4Var.m4173o(yi4.f19774y);
        } else {
            if (c2393jy.m6627b0('>')) {
                gg4Var.m4171m(this);
                gg4Var.m4159a(rg4Var);
                return;
            }
            gg4Var.m4171m(this);
            tf4 tf4Var = gg4Var.f5889m;
            tf4Var.mo367f();
            tf4Var.m10013g('/');
            gg4Var.m4173o(yi4.f19752f0);
        }
    }
}
