package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final enum vi4 extends yi4 {
    public vi4() {
        super("PLAINTEXT", 6);
    }

    @Override // p000.yi4
    /* JADX INFO: renamed from: d */
    public final void mo370d(gg4 gg4Var, C2393jy c2393jy) {
        char cM6621W = c2393jy.m6621W();
        if (cM6621W == 0) {
            gg4Var.m4171m(this);
            c2393jy.m6626b();
            gg4Var.m4164f((char) 65533);
        } else if (cM6621W != 65535) {
            gg4Var.m4166h(c2393jy.m6617S((char) 0));
        } else {
            gg4Var.m4165g(new vf4());
        }
    }
}
