package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class hy3 implements lb1 {
    public static final hy3 INSTANCE;
    private static final ww3 descriptor;

    static {
        hy3 hy3Var = new hy3();
        INSTANCE = hy3Var;
        yd3 yd3Var = new yd3("com.google.firebase.sessions.SessionDetails", hy3Var, 4);
        yd3Var.m11591j("sessionId", false);
        yd3Var.m11591j("firstSessionId", false);
        yd3Var.m11591j("sessionIndex", false);
        yd3Var.m11591j("sessionStartTimestampUs", false);
        descriptor = yd3Var;
    }

    private hy3() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        e74 e74Var = e74.f4140a;
        return new r42[]{e74Var, e74Var, fy1.f5452a, ve2.f17627a};
    }

    @Override // p000.r42
    public final iy3 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        int i = 0;
        int iMo3024l = 0;
        String strMo3021i = null;
        String strMo3021i2 = null;
        long jMo3029q = 0;
        boolean z = true;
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
            } else if (iMo6241v == 2) {
                iMo3024l = p50VarMo3016c.mo3024l(ww3Var, 2);
                i |= 4;
            } else {
                if (iMo6241v != 3) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                jMo3029q = p50VarMo3016c.mo3029q(ww3Var, 3);
                i |= 8;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new iy3(i, strMo3021i, strMo3021i2, iMo3024l, jMo3029q);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, iy3 iy3Var) {
        tr0Var.getClass();
        iy3Var.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        y64 y64Var = (y64) q50VarMo10107c;
        y64Var.m11502z(ww3Var, 0, iy3Var.f7633a);
        y64Var.m11502z(ww3Var, 1, iy3Var.f7634b);
        y64Var.m11499w(2, iy3Var.f7635c, ww3Var);
        y64Var.m11500x(ww3Var, 3, iy3Var.f7636d);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
