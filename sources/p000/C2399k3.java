package p000;

/* JADX INFO: renamed from: k3 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2399k3 implements lb1 {
    public static final C2399k3 INSTANCE;
    private static final ww3 descriptor;

    static {
        C2399k3 c2399k3 = new C2399k3();
        INSTANCE = c2399k3;
        yd3 yd3Var = new yd3("com.music.innertube.models.body.AccountMenuBody", c2399k3, 3);
        yd3Var.m11591j("context", false);
        yd3Var.m11591j("deviceTheme", true);
        yd3Var.m11591j("userInterfaceTheme", true);
        descriptor = yd3Var;
    }

    private C2399k3() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        e74 e74Var = e74.f4140a;
        return new r42[]{a80.INSTANCE, e74Var, e74Var};
    }

    @Override // p000.r42
    public final C2446l3 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        boolean z = true;
        int i = 0;
        n80 n80Var = null;
        String strMo3021i = null;
        String strMo3021i2 = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else if (iMo6241v == 0) {
                n80Var = (n80) p50VarMo3016c.mo3035x(ww3Var, 0, a80.INSTANCE, n80Var);
                i |= 1;
            } else if (iMo6241v == 1) {
                strMo3021i = p50VarMo3016c.mo3021i(ww3Var, 1);
                i |= 2;
            } else {
                if (iMo6241v != 2) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                strMo3021i2 = p50VarMo3016c.mo3021i(ww3Var, 2);
                i |= 4;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new C2446l3(i, n80Var, strMo3021i, strMo3021i2);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, C2446l3 c2446l3) {
        tr0Var.getClass();
        c2446l3.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        a80 a80Var = a80.INSTANCE;
        n80 n80Var = c2446l3.f9625a;
        String str = c2446l3.f9627c;
        String str2 = c2446l3.f9626b;
        y64 y64Var = (y64) q50VarMo10107c;
        y64Var.m11501y(ww3Var, 0, a80Var, n80Var);
        if (y64Var.mo9037d(ww3Var) || !nz1.m7903b(str2, "DEVICE_THEME_SELECTED")) {
            y64Var.m11502z(ww3Var, 1, str2);
        }
        if (y64Var.mo9037d(ww3Var) || !nz1.m7903b(str, "USER_INTERFACE_THEME_DARK")) {
            y64Var.m11502z(ww3Var, 2, str);
        }
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
