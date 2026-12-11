package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class q84 implements lb1 {
    public static final q84 INSTANCE;
    private static final ww3 descriptor;

    static {
        q84 q84Var = new q84();
        INSTANCE = q84Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.SubscriptionButton", q84Var, 1);
        yd3Var.m11591j("subscribeButtonRenderer", false);
        descriptor = yd3Var;
    }

    private q84() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        return new r42[]{r84.INSTANCE};
    }

    @Override // p000.r42
    public final t84 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        boolean z = true;
        int i = 0;
        s84 s84Var = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else {
                if (iMo6241v != 0) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                s84Var = (s84) p50VarMo3016c.mo3035x(ww3Var, 0, r84.INSTANCE, s84Var);
                i = 1;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new t84(i, s84Var);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, t84 t84Var) {
        tr0Var.getClass();
        t84Var.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        ((y64) q50VarMo10107c).m11501y(ww3Var, 0, r84.INSTANCE, t84Var.f15947a);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
