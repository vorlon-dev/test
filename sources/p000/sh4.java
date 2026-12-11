package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final enum sh4 extends yi4 {
    public sh4() {
        super("MarkupDeclarationOpen", 43);
    }

    @Override // p000.yi4
    /* JADX INFO: renamed from: d */
    public final void mo370d(gg4 gg4Var, C2393jy c2393jy) {
        if (c2393jy.m6624Z("--")) {
            gg4Var.f5889m.mo367f();
            gg4Var.m4173o(yi4.f19755i0);
            return;
        }
        if (c2393jy.m6625a0("DOCTYPE")) {
            gg4Var.m4173o(yi4.f19761o0);
            return;
        }
        if (c2393jy.m6624Z("[CDATA[")) {
            gg4Var.m4163e();
            gg4Var.m4173o(yi4.f19716F0);
            return;
        }
        if (gg4Var.f5883g != 2 || !c2393jy.m6629d0()) {
            gg4Var.m4171m(this);
            gg4Var.f5889m.mo367f();
            gg4Var.m4173o(yi4.f19752f0);
        } else {
            zf4 zf4Var = gg4Var.f5890n;
            zf4Var.mo367f();
            zf4Var.f20485k = true;
            gg4Var.f5886j = zf4Var;
            gg4Var.m4173o(yi4.f19774y);
        }
    }
}
