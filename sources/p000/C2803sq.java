package p000;

import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: renamed from: sq */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2803sq implements lb1 {
    public static final C2803sq INSTANCE;
    private static final ww3 descriptor;

    static {
        C2803sq c2803sq = new C2803sq();
        INSTANCE = c2803sq;
        yd3 yd3Var = new yd3("com.music.innertube.models.BrowseEndpoint", c2803sq, 3);
        yd3Var.m11591j("browseId", false);
        yd3Var.m11591j("params", true);
        yd3Var.m11591j("browseEndpointContextSupportedConfigs", true);
        descriptor = yd3Var;
    }

    private C2803sq() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        e74 e74Var = e74.f4140a;
        return new r42[]{e74Var, BuiltinSerializersKt.m6900b(e74Var), BuiltinSerializersKt.m6900b(C2843tq.INSTANCE)};
    }

    @Override // p000.r42
    public final C3012xq deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        boolean z = true;
        int i = 0;
        String strMo3021i = null;
        String str = null;
        C2970wq c2970wq = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else if (iMo6241v == 0) {
                strMo3021i = p50VarMo3016c.mo3021i(ww3Var, 0);
                i |= 1;
            } else if (iMo6241v == 1) {
                str = (String) p50VarMo3016c.mo3026n(ww3Var, 1, e74.f4140a, str);
                i |= 2;
            } else {
                if (iMo6241v != 2) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                c2970wq = (C2970wq) p50VarMo3016c.mo3026n(ww3Var, 2, C2843tq.INSTANCE, c2970wq);
                i |= 4;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new C3012xq(i, strMo3021i, str, c2970wq);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, C3012xq c3012xq) {
        tr0Var.getClass();
        c3012xq.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        String str = c3012xq.f19115b;
        C2970wq c2970wq = c3012xq.f19117d;
        String str2 = c3012xq.f19116c;
        y64 y64Var = (y64) q50VarMo10107c;
        y64Var.m11502z(ww3Var, 0, str);
        if (y64Var.mo9037d(ww3Var) || str2 != null) {
            y64Var.mo9038i(ww3Var, 1, e74.f4140a, str2);
        }
        if (y64Var.mo9037d(ww3Var) || c2970wq != null) {
            y64Var.mo9038i(ww3Var, 2, C2843tq.INSTANCE, c2970wq);
        }
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
