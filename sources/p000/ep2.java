package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ep2 implements lb1 {
    public static final ep2 INSTANCE;
    private static final ww3 descriptor;

    static {
        ep2 ep2Var = new ep2();
        INSTANCE = ep2Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.MusicNavigationButtonRenderer.Solid", ep2Var, 1);
        yd3Var.m11591j("leftStripeColor", false);
        descriptor = yd3Var;
    }

    private ep2() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        return new r42[]{ve2.f17627a};
    }

    @Override // p000.r42
    public final fp2 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        long jMo3029q = 0;
        boolean z = true;
        int i = 0;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else {
                if (iMo6241v != 0) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                jMo3029q = p50VarMo3016c.mo3029q(ww3Var, 0);
                i = 1;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new fp2(i, jMo3029q);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, fp2 fp2Var) {
        tr0Var.getClass();
        fp2Var.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        ((y64) q50VarMo10107c).m11500x(ww3Var, 0, fp2Var.f5304a);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
