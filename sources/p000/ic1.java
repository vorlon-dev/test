package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ic1 implements lb1 {
    public static final ic1 INSTANCE;
    private static final ww3 descriptor;

    static {
        ic1 ic1Var = new ic1();
        INSTANCE = ic1Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.body.GetTranscriptBody", ic1Var, 2);
        yd3Var.m11591j("context", false);
        yd3Var.m11591j("params", false);
        descriptor = yd3Var;
    }

    private ic1() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        return new r42[]{a80.INSTANCE, e74.f4140a};
    }

    @Override // p000.r42
    public final jc1 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        boolean z = true;
        int i = 0;
        n80 n80Var = null;
        String strMo3021i = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else if (iMo6241v == 0) {
                n80Var = (n80) p50VarMo3016c.mo3035x(ww3Var, 0, a80.INSTANCE, n80Var);
                i |= 1;
            } else {
                if (iMo6241v != 1) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                strMo3021i = p50VarMo3016c.mo3021i(ww3Var, 1);
                i |= 2;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new jc1(i, n80Var, strMo3021i);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, jc1 jc1Var) {
        tr0Var.getClass();
        jc1Var.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        y64 y64Var = (y64) q50VarMo10107c;
        y64Var.m11501y(ww3Var, 0, a80.INSTANCE, jc1Var.f8329a);
        y64Var.m11502z(ww3Var, 1, jc1Var.f8330b);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
