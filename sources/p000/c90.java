package p000;

import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c90 implements lb1 {
    public static final c90 INSTANCE;
    private static final ww3 descriptor;

    static {
        c90 c90Var = new c90();
        INSTANCE = c90Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.comment.ContinuationItemRenderer.ContinuationEndpoint", c90Var, 2);
        yd3Var.m11591j("clickTrackingParams", true);
        yd3Var.m11591j("continuationCommand", true);
        descriptor = yd3Var;
    }

    private c90() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        return new r42[]{BuiltinSerializersKt.m6900b(e74.f4140a), BuiltinSerializersKt.m6900b(e90.INSTANCE)};
    }

    @Override // p000.r42
    public final i90 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        boolean z = true;
        int i = 0;
        String str = null;
        g90 g90Var = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else if (iMo6241v == 0) {
                str = (String) p50VarMo3016c.mo3026n(ww3Var, 0, e74.f4140a, str);
                i |= 1;
            } else {
                if (iMo6241v != 1) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                g90Var = (g90) p50VarMo3016c.mo3026n(ww3Var, 1, e90.INSTANCE, g90Var);
                i |= 2;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new i90(i, str, g90Var);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, i90 i90Var) {
        tr0Var.getClass();
        i90Var.getClass();
        g90 g90Var = i90Var.f7057b;
        String str = i90Var.f7056a;
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        if (q50VarMo10107c.mo9037d(ww3Var) || str != null) {
            q50VarMo10107c.mo9038i(ww3Var, 0, e74.f4140a, str);
        }
        if (q50VarMo10107c.mo9037d(ww3Var) || g90Var != null) {
            q50VarMo10107c.mo9038i(ww3Var, 1, e90.INSTANCE, g90Var);
        }
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
