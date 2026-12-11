package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final enum wh4 extends yi4 {
    public wh4() {
        super("Comment", 47);
    }

    @Override // p000.yi4
    /* JADX INFO: renamed from: d */
    public final void mo370d(gg4 gg4Var, C2393jy c2393jy) {
        char cM6621W = c2393jy.m6621W();
        if (cM6621W == 0) {
            gg4Var.m4171m(this);
            c2393jy.m6626b();
            gg4Var.f5889m.m10013g((char) 65533);
        } else {
            if (cM6621W == '-') {
                gg4Var.m4159a(yi4.f19758l0);
                return;
            }
            if (cM6621W != 65535) {
                tf4 tf4Var = gg4Var.f5889m;
                tf4Var.f16073d.m1555j(c2393jy.m6618T('-', 0));
            } else {
                gg4Var.m4170l(this);
                gg4Var.m4167i();
                gg4Var.m4173o(yi4.f19741a);
            }
        }
    }
}
