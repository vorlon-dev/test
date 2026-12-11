package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class re4 implements lb1 {
    public static final re4 INSTANCE;
    private static final ww3 descriptor;

    static {
        re4 re4Var = new re4();
        INSTANCE = re4Var;
        yd3 yd3Var = new yd3("com.google.firebase.sessions.Time", re4Var, 3);
        yd3Var.m11591j("ms", false);
        yd3Var.m11591j("us", true);
        yd3Var.m11591j("seconds", true);
        descriptor = yd3Var;
    }

    private re4() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        ve2 ve2Var = ve2.f17627a;
        return new r42[]{ve2Var, ve2Var, ve2Var};
    }

    @Override // p000.r42
    public final te4 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        int i = 0;
        long jMo3029q = 0;
        long jMo3029q2 = 0;
        long jMo3029q3 = 0;
        boolean z = true;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else if (iMo6241v == 0) {
                jMo3029q = p50VarMo3016c.mo3029q(ww3Var, 0);
                i |= 1;
            } else if (iMo6241v == 1) {
                jMo3029q2 = p50VarMo3016c.mo3029q(ww3Var, 1);
                i |= 2;
            } else {
                if (iMo6241v != 2) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                jMo3029q3 = p50VarMo3016c.mo3029q(ww3Var, 2);
                i |= 4;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new te4(jMo3029q, jMo3029q2, jMo3029q3, i);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, te4 te4Var) {
        tr0Var.getClass();
        te4Var.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        long j = te4Var.f16062a;
        long j2 = te4Var.f16064c;
        long j3 = te4Var.f16063b;
        y64 y64Var = (y64) q50VarMo10107c;
        y64Var.m11500x(ww3Var, 0, j);
        if (y64Var.mo9037d(ww3Var) || j3 != j * 1000) {
            y64Var.m11500x(ww3Var, 1, j3);
        }
        if (y64Var.mo9037d(ww3Var) || j2 != j / 1000) {
            y64Var.m11500x(ww3Var, 2, j2);
        }
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
