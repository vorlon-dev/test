package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final enum zh4 extends yi4 {
    public zh4() {
        super("CommentEnd", 49);
    }

    @Override // p000.yi4
    /* JADX INFO: renamed from: d */
    public final void mo370d(gg4 gg4Var, C2393jy c2393jy) {
        char cM6637p = c2393jy.m6637p();
        wh4 wh4Var = yi4.f19757k0;
        if (cM6637p == 0) {
            gg4Var.m4171m(this);
            tf4 tf4Var = gg4Var.f5889m;
            tf4Var.f16073d.m1555j("--");
            tf4Var.m10013g((char) 65533);
            gg4Var.m4173o(wh4Var);
            return;
        }
        if (cM6637p == '!') {
            gg4Var.m4173o(yi4.f19760n0);
            return;
        }
        if (cM6637p == '-') {
            gg4Var.f5889m.m10013g('-');
            return;
        }
        rg4 rg4Var = yi4.f19741a;
        if (cM6637p == '>') {
            gg4Var.m4167i();
            gg4Var.m4173o(rg4Var);
        } else if (cM6637p == 65535) {
            gg4Var.m4170l(this);
            gg4Var.m4167i();
            gg4Var.m4173o(rg4Var);
        } else {
            tf4 tf4Var2 = gg4Var.f5889m;
            tf4Var2.f16073d.m1555j("--");
            tf4Var2.m10013g(cM6637p);
            gg4Var.m4173o(wh4Var);
        }
    }
}
