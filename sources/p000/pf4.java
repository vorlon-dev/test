package p000;

import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class pf4 implements lb1 {
    public static final pf4 INSTANCE;
    private static final ww3 descriptor;

    static {
        pf4 pf4Var = new pf4();
        INSTANCE = pf4Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.ToggledServiceEndpoint", pf4Var, 1);
        yd3Var.m11591j("feedbackEndpoint", false);
        descriptor = yd3Var;
    }

    private pf4() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        return new r42[]{BuiltinSerializersKt.m6900b(tx0.INSTANCE)};
    }

    @Override // p000.r42
    public final qf4 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        boolean z = true;
        int i = 0;
        ux0 ux0Var = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else {
                if (iMo6241v != 0) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                ux0Var = (ux0) p50VarMo3016c.mo3026n(ww3Var, 0, tx0.INSTANCE, ux0Var);
                i = 1;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        if (1 != i) {
            u30.m10260U(i, 1, INSTANCE.getDescriptor());
            throw null;
        }
        qf4 qf4Var = new qf4();
        qf4Var.f14129b = ux0Var;
        return qf4Var;
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, qf4 qf4Var) {
        tr0Var.getClass();
        qf4Var.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        q50VarMo10107c.mo9038i(ww3Var, 0, tx0.INSTANCE, qf4Var.f14129b);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
