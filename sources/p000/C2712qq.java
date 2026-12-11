package p000;

import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: renamed from: qq */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2712qq implements lb1 {
    public static final C2712qq INSTANCE;
    private static final ww3 descriptor;

    static {
        C2712qq c2712qq = new C2712qq();
        INSTANCE = c2712qq;
        yd3 yd3Var = new yd3("com.music.innertube.models.body.BrowseBody", c2712qq, 4);
        yd3Var.m11591j("context", false);
        yd3Var.m11591j("browseId", false);
        yd3Var.m11591j("params", false);
        yd3Var.m11591j("continuation", false);
        descriptor = yd3Var;
    }

    private C2712qq() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        e74 e74Var = e74.f4140a;
        return new r42[]{a80.INSTANCE, BuiltinSerializersKt.m6900b(e74Var), BuiltinSerializersKt.m6900b(e74Var), BuiltinSerializersKt.m6900b(e74Var)};
    }

    @Override // p000.r42
    public final C2755rq deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        boolean z = true;
        int i = 0;
        n80 n80Var = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else if (iMo6241v == 0) {
                n80Var = (n80) p50VarMo3016c.mo3035x(ww3Var, 0, a80.INSTANCE, n80Var);
                i |= 1;
            } else if (iMo6241v == 1) {
                str = (String) p50VarMo3016c.mo3026n(ww3Var, 1, e74.f4140a, str);
                i |= 2;
            } else if (iMo6241v == 2) {
                str2 = (String) p50VarMo3016c.mo3026n(ww3Var, 2, e74.f4140a, str2);
                i |= 4;
            } else {
                if (iMo6241v != 3) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                str3 = (String) p50VarMo3016c.mo3026n(ww3Var, 3, e74.f4140a, str3);
                i |= 8;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new C2755rq(i, n80Var, str, str2, str3);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, C2755rq c2755rq) {
        tr0Var.getClass();
        c2755rq.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        y64 y64Var = (y64) q50VarMo10107c;
        y64Var.m11501y(ww3Var, 0, a80.INSTANCE, c2755rq.f14936a);
        e74 e74Var = e74.f4140a;
        y64Var.mo9038i(ww3Var, 1, e74Var, c2755rq.f14937b);
        y64Var.mo9038i(ww3Var, 2, e74Var, c2755rq.f14938c);
        y64Var.mo9038i(ww3Var, 3, e74Var, c2755rq.f14939d);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
