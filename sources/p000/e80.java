package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e80 implements lb1 {
    public static final e80 INSTANCE;
    private static final ww3 descriptor;

    static {
        e80 e80Var = new e80();
        INSTANCE = e80Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.Context.Request", e80Var, 2);
        yd3Var.m11591j("internalExperimentFlags", true);
        yd3Var.m11591j("useSsl", true);
        descriptor = yd3Var;
    }

    private e80() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.lb1
    public final r42[] childSerializers() {
        return new r42[]{f80.f4875c[0].getValue(), C0489bq.f1675a};
    }

    @Override // p000.r42
    public final f80 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        w52[] w52VarArr = f80.f4875c;
        boolean z = true;
        int i = 0;
        boolean zMo3011B = false;
        String[] strArr = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else if (iMo6241v == 0) {
                strArr = (String[]) p50VarMo3016c.mo3035x(ww3Var, 0, (r42) w52VarArr[0].getValue(), strArr);
                i |= 1;
            } else {
                if (iMo6241v != 1) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                zMo3011B = p50VarMo3016c.mo3011B(ww3Var, 1);
                i |= 2;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new f80(i, strArr, zMo3011B);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, f80 f80Var) {
        tr0Var.getClass();
        f80Var.getClass();
        boolean z = f80Var.f4877b;
        String[] strArr = f80Var.f4876a;
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        w52[] w52VarArr = f80.f4875c;
        if (q50VarMo10107c.mo9037d(ww3Var) || !nz1.m7903b(strArr, new String[0])) {
            ((y64) q50VarMo10107c).m11501y(ww3Var, 0, (r42) w52VarArr[0].getValue(), strArr);
        }
        if (q50VarMo10107c.mo9037d(ww3Var) || !z) {
            ((y64) q50VarMo10107c).m11495s(ww3Var, 1, z);
        }
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
