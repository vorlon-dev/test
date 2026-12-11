package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final enum yg4 extends yi4 {
    public yg4() {
        super("ScriptDataEscapedEndTagOpen", 25);
    }

    @Override // p000.yi4
    /* JADX INFO: renamed from: d */
    public final void mo370d(gg4 gg4Var, C2393jy c2393jy) {
        if (!c2393jy.m6629d0()) {
            gg4Var.m4166h("</");
            gg4Var.m4173o(yi4.f19725K);
            return;
        }
        gg4Var.m4162d(false);
        yf4 yf4Var = gg4Var.f5886j;
        char cM6621W = c2393jy.m6621W();
        yf4Var.getClass();
        yf4Var.m11597i(String.valueOf(cM6621W));
        gg4Var.f5882f.m1554i(c2393jy.m6621W());
        gg4Var.m4159a(yi4.f19730P);
    }
}
