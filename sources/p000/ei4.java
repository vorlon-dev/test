package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final enum ei4 extends yi4 {
    public ei4() {
        super("AfterDoctypeName", 54);
    }

    @Override // p000.yi4
    /* JADX INFO: renamed from: d */
    public final void mo370d(gg4 gg4Var, C2393jy c2393jy) {
        boolean zM6622X = c2393jy.m6622X();
        rg4 rg4Var = yi4.f19741a;
        if (zM6622X) {
            gg4Var.m4170l(this);
            gg4Var.f5888l.f16994i = true;
            gg4Var.m4168j();
            gg4Var.m4173o(rg4Var);
            return;
        }
        if (c2393jy.m6628c0('\t', '\n', '\r', '\f', ' ')) {
            c2393jy.m6626b();
            return;
        }
        if (c2393jy.m6627b0('>')) {
            gg4Var.m4168j();
            gg4Var.m4159a(rg4Var);
            return;
        }
        int i = gg4Var.f5883g;
        uf4 uf4Var = gg4Var.f5888l;
        if (i == 2 && c2393jy.m6627b0('[')) {
            uf4Var.getClass();
            gg4Var.m4159a(yi4.f19714E0);
            return;
        }
        if (c2393jy.m6625a0("PUBLIC")) {
            uf4Var.f16990e = "PUBLIC";
            gg4Var.m4173o(yi4.f19765s0);
        } else if (c2393jy.m6625a0("SYSTEM")) {
            uf4Var.f16990e = "SYSTEM";
            gg4Var.m4173o(yi4.f19775y0);
        } else {
            gg4Var.m4171m(this);
            uf4Var.f16994i = true;
            gg4Var.m4159a(yi4.f19712D0);
        }
    }
}
