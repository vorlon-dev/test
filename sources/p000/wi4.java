package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final enum wi4 extends yi4 {
    public wi4() {
        super("TagOpen", 7);
    }

    @Override // p000.yi4
    /* JADX INFO: renamed from: d */
    public final void mo370d(gg4 gg4Var, C2393jy c2393jy) {
        char cM6621W = c2393jy.m6621W();
        if (cM6621W == '!') {
            gg4Var.m4159a(yi4.f19753g0);
            return;
        }
        if (cM6621W == '/') {
            gg4Var.m4159a(yi4.f19772x);
            return;
        }
        if (cM6621W == '?') {
            if (gg4Var.f5883g == 2) {
                gg4Var.m4159a(yi4.f19754h0);
                return;
            } else {
                gg4Var.f5889m.mo367f();
                gg4Var.m4173o(yi4.f19752f0);
                return;
            }
        }
        if (c2393jy.m6629d0()) {
            gg4Var.m4162d(true);
            gg4Var.m4173o(yi4.f19774y);
        } else {
            gg4Var.m4171m(this);
            gg4Var.m4164f('<');
            gg4Var.m4173o(yi4.f19741a);
        }
    }
}
