package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class hc3 implements lb1 {
    public static final hc3 INSTANCE;
    private static final ww3 descriptor;

    static {
        hc3 hc3Var = new hc3();
        INSTANCE = hc3Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.body.PlayerBody.PlaybackContext.ContentPlaybackContext", hc3Var, 1);
        yd3Var.m11591j("signatureTimestamp", false);
        descriptor = yd3Var;
    }

    private hc3() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        return new r42[]{fy1.f5452a};
    }

    @Override // p000.r42
    public final ic3 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        boolean z = true;
        int i = 0;
        int iMo3024l = 0;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else {
                if (iMo6241v != 0) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                iMo3024l = p50VarMo3016c.mo3024l(ww3Var, 0);
                i = 1;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new ic3(i, iMo3024l);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, ic3 ic3Var) {
        tr0Var.getClass();
        ic3Var.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        ((y64) q50VarMo10107c).m11499w(0, ic3Var.f7128a, ww3Var);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
