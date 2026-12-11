package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class w05 implements lb1 {
    public static final w05 INSTANCE;
    private static final ww3 descriptor;

    static {
        w05 w05Var = new w05();
        INSTANCE = w05Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.YouTubeLocale", w05Var, 2);
        yd3Var.m11591j("gl", false);
        yd3Var.m11591j("hl", false);
        descriptor = yd3Var;
    }

    private w05() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        e74 e74Var = e74.f4140a;
        return new r42[]{e74Var, e74Var};
    }

    @Override // p000.r42
    public final x05 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        boolean z = true;
        int i = 0;
        String strMo3021i = null;
        String strMo3021i2 = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else if (iMo6241v == 0) {
                strMo3021i = p50VarMo3016c.mo3021i(ww3Var, 0);
                i |= 1;
            } else {
                if (iMo6241v != 1) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                strMo3021i2 = p50VarMo3016c.mo3021i(ww3Var, 1);
                i |= 2;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new x05(i, strMo3021i, strMo3021i2);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, x05 x05Var) {
        tr0Var.getClass();
        x05Var.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        y64 y64Var = (y64) q50VarMo10107c;
        y64Var.m11502z(ww3Var, 0, x05Var.f18644a);
        y64Var.m11502z(ww3Var, 1, x05Var.f18645b);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
