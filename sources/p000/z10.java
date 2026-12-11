package p000;

import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class z10 implements lb1 {
    public static final z10 INSTANCE;
    private static final ww3 descriptor;

    static {
        z10 z10Var = new z10();
        INSTANCE = z10Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.comment.CommentResponse.FrameworkUpdates", z10Var, 1);
        yd3Var.m11591j("entityBatchUpdate", true);
        descriptor = yd3Var;
    }

    private z10() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        return new r42[]{BuiltinSerializersKt.m6900b(a20.INSTANCE)};
    }

    @Override // p000.r42
    public final u20 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        boolean z = true;
        int i = 0;
        t20 t20Var = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else {
                if (iMo6241v != 0) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                t20Var = (t20) p50VarMo3016c.mo3026n(ww3Var, 0, a20.INSTANCE, t20Var);
                i = 1;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new u20(i, t20Var);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, u20 u20Var) {
        tr0Var.getClass();
        u20Var.getClass();
        t20 t20Var = u20Var.f16679a;
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        if (q50VarMo10107c.mo9037d(ww3Var) || t20Var != null) {
            q50VarMo10107c.mo9038i(ww3Var, 0, a20.INSTANCE, t20Var);
        }
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
