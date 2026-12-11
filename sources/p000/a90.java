package p000;

import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a90 implements lb1 {
    public static final a90 INSTANCE;
    private static final ww3 descriptor;

    static {
        a90 a90Var = new a90();
        INSTANCE = a90Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.comment.ContinuationItemRenderer", a90Var, 3);
        yd3Var.m11591j("trigger", true);
        yd3Var.m11591j("continuationEndpoint", true);
        yd3Var.m11591j("button", true);
        descriptor = yd3Var;
    }

    private a90() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        return new r42[]{BuiltinSerializersKt.m6900b(e74.f4140a), BuiltinSerializersKt.m6900b(c90.INSTANCE), BuiltinSerializersKt.m6900b(C2537mt.INSTANCE)};
    }

    @Override // p000.r42
    public final k90 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        boolean z = true;
        int i = 0;
        String str = null;
        i90 i90Var = null;
        C2672pt c2672pt = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else if (iMo6241v == 0) {
                str = (String) p50VarMo3016c.mo3026n(ww3Var, 0, e74.f4140a, str);
                i |= 1;
            } else if (iMo6241v == 1) {
                i90Var = (i90) p50VarMo3016c.mo3026n(ww3Var, 1, c90.INSTANCE, i90Var);
                i |= 2;
            } else {
                if (iMo6241v != 2) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                c2672pt = (C2672pt) p50VarMo3016c.mo3026n(ww3Var, 2, C2537mt.INSTANCE, c2672pt);
                i |= 4;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new k90(i, str, i90Var, c2672pt);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, k90 k90Var) {
        tr0Var.getClass();
        k90Var.getClass();
        C2672pt c2672pt = k90Var.f9025c;
        i90 i90Var = k90Var.f9024b;
        String str = k90Var.f9023a;
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        if (q50VarMo10107c.mo9037d(ww3Var) || str != null) {
            q50VarMo10107c.mo9038i(ww3Var, 0, e74.f4140a, str);
        }
        if (q50VarMo10107c.mo9037d(ww3Var) || i90Var != null) {
            q50VarMo10107c.mo9038i(ww3Var, 1, c90.INSTANCE, i90Var);
        }
        if (q50VarMo10107c.mo9037d(ww3Var) || c2672pt != null) {
            q50VarMo10107c.mo9038i(ww3Var, 2, C2537mt.INSTANCE, c2672pt);
        }
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
