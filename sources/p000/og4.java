package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final enum og4 extends yi4 {
    public og4() {
        super("ScriptDataLessthanSign", 16);
    }

    @Override // p000.yi4
    /* JADX INFO: renamed from: d */
    public final void mo370d(gg4 gg4Var, C2393jy c2393jy) {
        char cM6637p = c2393jy.m6637p();
        if (cM6637p == '!') {
            gg4Var.m4166h("<!");
            gg4Var.m4173o(yi4.f19721I);
            return;
        }
        if (cM6637p == '/') {
            gg4Var.m4163e();
            gg4Var.m4173o(yi4.f19717G);
        } else if (cM6637p != 65535) {
            gg4Var.m4164f('<');
            c2393jy.m6636j0();
            gg4Var.m4173o(yi4.f19751f);
        } else {
            gg4Var.m4164f('<');
            gg4Var.m4170l(this);
            gg4Var.m4173o(yi4.f19741a);
        }
    }
}
