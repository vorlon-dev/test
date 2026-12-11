package p000;

import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class y20 implements lb1 {
    public static final y20 INSTANCE;
    private static final ww3 descriptor;

    static {
        y20 y20Var = new y20();
        INSTANCE = y20Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.comment.CommentResponse.OnResponseReceivedEndpoint.ContinuationItem", y20Var, 3);
        yd3Var.m11591j("commentThreadRenderer", true);
        yd3Var.m11591j("continuationItemRenderer", true);
        yd3Var.m11591j("commentRenderer", true);
        descriptor = yd3Var;
    }

    private y20() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        return new r42[]{BuiltinSerializersKt.m6900b(e30.INSTANCE), BuiltinSerializersKt.m6900b(a90.INSTANCE), BuiltinSerializersKt.m6900b(w10.INSTANCE)};
    }

    @Override // p000.r42
    public final z20 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        boolean z = true;
        int i = 0;
        r30 r30Var = null;
        k90 k90Var = null;
        x10 x10Var = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else if (iMo6241v == 0) {
                r30Var = (r30) p50VarMo3016c.mo3026n(ww3Var, 0, e30.INSTANCE, r30Var);
                i |= 1;
            } else if (iMo6241v == 1) {
                k90Var = (k90) p50VarMo3016c.mo3026n(ww3Var, 1, a90.INSTANCE, k90Var);
                i |= 2;
            } else {
                if (iMo6241v != 2) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                x10Var = (x10) p50VarMo3016c.mo3026n(ww3Var, 2, w10.INSTANCE, x10Var);
                i |= 4;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new z20(i, r30Var, k90Var, x10Var);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, z20 z20Var) {
        tr0Var.getClass();
        z20Var.getClass();
        x10 x10Var = z20Var.f20225c;
        k90 k90Var = z20Var.f20224b;
        r30 r30Var = z20Var.f20223a;
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        if (q50VarMo10107c.mo9037d(ww3Var) || r30Var != null) {
            q50VarMo10107c.mo9038i(ww3Var, 0, e30.INSTANCE, r30Var);
        }
        if (q50VarMo10107c.mo9037d(ww3Var) || k90Var != null) {
            q50VarMo10107c.mo9038i(ww3Var, 1, a90.INSTANCE, k90Var);
        }
        if (q50VarMo10107c.mo9037d(ww3Var) || x10Var != null) {
            q50VarMo10107c.mo9038i(ww3Var, 2, w10.INSTANCE, x10Var);
        }
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
