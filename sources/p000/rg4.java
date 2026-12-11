package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final enum rg4 extends yi4 {
    public rg4() {
        super("Data", 0);
    }

    @Override // p000.yi4
    /* JADX INFO: renamed from: d */
    public final void mo370d(gg4 gg4Var, C2393jy c2393jy) {
        char cM6621W = c2393jy.m6621W();
        if (cM6621W == 0) {
            gg4Var.m4171m(this);
            gg4Var.m4164f(c2393jy.m6637p());
        } else {
            if (cM6621W == '&') {
                gg4Var.m4159a(yi4.f19743b);
                return;
            }
            if (cM6621W == '<') {
                gg4Var.m4159a(yi4.f19770w);
            } else if (cM6621W != 65535) {
                gg4Var.m4166h(c2393jy.m6638z());
            } else {
                gg4Var.m4165g(new vf4());
            }
        }
    }
}
