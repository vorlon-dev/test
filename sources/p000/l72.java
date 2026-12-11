package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class l72 implements lb1 {
    public static final l72 INSTANCE;
    private static final ww3 descriptor;

    static {
        l72 l72Var = new l72();
        INSTANCE = l72Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.body.LikeBody", l72Var, 2);
        yd3Var.m11591j("context", false);
        yd3Var.m11591j("target", false);
        descriptor = yd3Var;
    }

    private l72() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.lb1
    public final r42[] childSerializers() {
        return new r42[]{a80.INSTANCE, r72.f14632c[1].getValue()};
    }

    @Override // p000.r42
    public final r72 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        w52[] w52VarArr = r72.f14632c;
        boolean z = true;
        int i = 0;
        n80 n80Var = null;
        q72 q72Var = null;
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
                q72Var = (q72) p50VarMo3016c.mo3035x(ww3Var, 1, (r42) w52VarArr[1].getValue(), q72Var);
                i |= 2;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new r72(i, n80Var, q72Var);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, r72 r72Var) {
        tr0Var.getClass();
        r72Var.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        w52[] w52VarArr = r72.f14632c;
        y64 y64Var = (y64) q50VarMo10107c;
        y64Var.m11501y(ww3Var, 0, a80.INSTANCE, r72Var.f14633a);
        y64Var.m11501y(ww3Var, 1, (r42) w52VarArr[1].getValue(), r72Var.f14634b);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
