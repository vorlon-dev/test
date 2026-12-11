package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class yf3 implements lb1 {
    public static final yf3 INSTANCE;
    private static final ww3 descriptor;

    static {
        yf3 yf3Var = new yf3();
        INSTANCE = yf3Var;
        yd3 yd3Var = new yd3("com.google.firebase.sessions.ProcessData", yf3Var, 2);
        yd3Var.m11591j("pid", false);
        yd3Var.m11591j("uuid", false);
        descriptor = yd3Var;
    }

    private yf3() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        return new r42[]{fy1.f5452a, e74.f4140a};
    }

    @Override // p000.r42
    public final zf3 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        boolean z = true;
        int i = 0;
        int iMo3024l = 0;
        String strMo3021i = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else if (iMo6241v == 0) {
                iMo3024l = p50VarMo3016c.mo3024l(ww3Var, 0);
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
        return new zf3(i, iMo3024l, strMo3021i);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, zf3 zf3Var) {
        tr0Var.getClass();
        zf3Var.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        y64 y64Var = (y64) q50VarMo10107c;
        y64Var.m11499w(0, zf3Var.f20483a, ww3Var);
        y64Var.m11502z(ww3Var, 1, zf3Var.f20484b);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
