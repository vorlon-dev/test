package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class av3 implements lb1 {
    public static final av3 INSTANCE;
    private static final ww3 descriptor;

    static {
        av3 av3Var = new av3();
        INSTANCE = av3Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.SearchSuggestionsSectionRenderer.Content.SearchSuggestionRenderer", av3Var, 2);
        yd3Var.m11591j("suggestion", false);
        yd3Var.m11591j("navigationEndpoint", false);
        descriptor = yd3Var;
    }

    private av3() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        return new r42[]{vr3.INSTANCE, ur2.INSTANCE};
    }

    @Override // p000.r42
    public final bv3 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        boolean z = true;
        int i = 0;
        wr3 wr3Var = null;
        xr2 xr2Var = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else if (iMo6241v == 0) {
                wr3Var = (wr3) p50VarMo3016c.mo3035x(ww3Var, 0, vr3.INSTANCE, wr3Var);
                i |= 1;
            } else {
                if (iMo6241v != 1) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                xr2Var = (xr2) p50VarMo3016c.mo3035x(ww3Var, 1, ur2.INSTANCE, xr2Var);
                i |= 2;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new bv3(i, wr3Var, xr2Var);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, bv3 bv3Var) {
        tr0Var.getClass();
        bv3Var.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        y64 y64Var = (y64) q50VarMo10107c;
        y64Var.m11501y(ww3Var, 0, vr3.INSTANCE, bv3Var.f1793a);
        y64Var.m11501y(ww3Var, 1, ur2.INSTANCE, bv3Var.f1794b);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
