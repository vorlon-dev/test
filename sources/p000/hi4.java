package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final enum hi4 extends yi4 {
    public hi4() {
        super("DoctypePublicIdentifier_doubleQuoted", 57);
    }

    @Override // p000.yi4
    /* JADX INFO: renamed from: d */
    public final void mo370d(gg4 gg4Var, C2393jy c2393jy) {
        char cM6637p = c2393jy.m6637p();
        if (cM6637p == 0) {
            gg4Var.m4171m(this);
            gg4Var.f5888l.f16991f.m1554i((char) 65533);
            return;
        }
        if (cM6637p == '\"') {
            gg4Var.m4173o(yi4.f19771w0);
            return;
        }
        rg4 rg4Var = yi4.f19741a;
        if (cM6637p == '>') {
            gg4Var.m4171m(this);
            gg4Var.f5888l.f16994i = true;
            gg4Var.m4168j();
            gg4Var.m4173o(rg4Var);
            return;
        }
        if (cM6637p != 65535) {
            gg4Var.f5888l.f16991f.m1554i(cM6637p);
            return;
        }
        gg4Var.m4170l(this);
        gg4Var.f5888l.f16994i = true;
        gg4Var.m4168j();
        gg4Var.m4173o(rg4Var);
    }
}
