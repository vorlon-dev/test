package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final enum ci4 extends yi4 {
    public ci4() {
        super("BeforeDoctypeName", 52);
    }

    @Override // p000.yi4
    /* JADX INFO: renamed from: d */
    public final void mo370d(gg4 gg4Var, C2393jy c2393jy) {
        boolean zM6629d0 = c2393jy.m6629d0();
        di4 di4Var = yi4.f19763q0;
        if (zM6629d0) {
            gg4Var.f5888l.mo367f();
            gg4Var.m4173o(di4Var);
            return;
        }
        char cM6637p = c2393jy.m6637p();
        if (cM6637p == 0) {
            gg4Var.m4171m(this);
            uf4 uf4Var = gg4Var.f5888l;
            uf4Var.mo367f();
            uf4Var.f16989d.m1554i((char) 65533);
            gg4Var.m4173o(di4Var);
            return;
        }
        if (cM6637p != ' ') {
            if (cM6637p == 65535) {
                gg4Var.m4170l(this);
                uf4 uf4Var2 = gg4Var.f5888l;
                uf4Var2.mo367f();
                uf4Var2.f16994i = true;
                gg4Var.m4168j();
                gg4Var.m4173o(yi4.f19741a);
                return;
            }
            if (cM6637p == '\t' || cM6637p == '\n' || cM6637p == '\f' || cM6637p == '\r') {
                return;
            }
            gg4Var.f5888l.mo367f();
            gg4Var.f5888l.f16989d.m1554i(cM6637p);
            gg4Var.m4173o(di4Var);
        }
    }
}
