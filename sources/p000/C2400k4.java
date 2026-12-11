package p000;

/* JADX INFO: renamed from: k4 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2400k4 implements lb1 {
    public static final C2400k4 INSTANCE;
    private static final ww3 descriptor;

    static {
        C2400k4 c2400k4 = new C2400k4();
        INSTANCE = c2400k4;
        yd3 yd3Var = new yd3("com.music.innertube.models.body.Action.RemoveVideoAction", c2400k4, 3);
        yd3Var.m11591j("action", true);
        yd3Var.m11591j("setVideoId", false);
        yd3Var.m11591j("removedVideoId", false);
        descriptor = yd3Var;
    }

    private C2400k4() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        e74 e74Var = e74.f4140a;
        return new r42[]{e74Var, e74Var, e74Var};
    }

    @Override // p000.r42
    public final C2447l4 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        boolean z = true;
        int i = 0;
        String strMo3021i = null;
        String strMo3021i2 = null;
        String strMo3021i3 = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else if (iMo6241v == 0) {
                strMo3021i = p50VarMo3016c.mo3021i(ww3Var, 0);
                i |= 1;
            } else if (iMo6241v == 1) {
                strMo3021i2 = p50VarMo3016c.mo3021i(ww3Var, 1);
                i |= 2;
            } else {
                if (iMo6241v != 2) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                strMo3021i3 = p50VarMo3016c.mo3021i(ww3Var, 2);
                i |= 4;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new C2447l4(i, strMo3021i, strMo3021i2, strMo3021i3);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, C2447l4 c2447l4) {
        tr0Var.getClass();
        c2447l4.getClass();
        String str = c2447l4.f9666b;
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        if (q50VarMo10107c.mo9037d(ww3Var) || !nz1.m7903b(str, "ACTION_REMOVE_VIDEO")) {
            ((y64) q50VarMo10107c).m11502z(ww3Var, 0, str);
        }
        y64 y64Var = (y64) q50VarMo10107c;
        y64Var.m11502z(ww3Var, 1, c2447l4.f9667c);
        y64Var.m11502z(ww3Var, 2, c2447l4.f9668d);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
