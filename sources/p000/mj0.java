package p000;

import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class mj0 implements lb1 {
    public static final mj0 INSTANCE;
    private static final ww3 descriptor;

    static {
        mj0 mj0Var = new mj0();
        INSTANCE = mj0Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.DefaultServiceEndpoint", mj0Var, 2);
        yd3Var.m11591j("subscribeEndpoint", false);
        yd3Var.m11591j("feedbackEndpoint", false);
        descriptor = yd3Var;
    }

    private mj0() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        return new r42[]{BuiltinSerializersKt.m6900b(nj0.INSTANCE), BuiltinSerializersKt.m6900b(tx0.INSTANCE)};
    }

    @Override // p000.r42
    public final pj0 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        boolean z = true;
        int i = 0;
        oj0 oj0Var = null;
        ux0 ux0Var = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else if (iMo6241v == 0) {
                oj0Var = (oj0) p50VarMo3016c.mo3026n(ww3Var, 0, nj0.INSTANCE, oj0Var);
                i |= 1;
            } else {
                if (iMo6241v != 1) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                ux0Var = (ux0) p50VarMo3016c.mo3026n(ww3Var, 1, tx0.INSTANCE, ux0Var);
                i |= 2;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        if (3 != (i & 3)) {
            u30.m10260U(i, 3, INSTANCE.getDescriptor());
            throw null;
        }
        pj0 pj0Var = new pj0();
        pj0Var.f13487b = oj0Var;
        pj0Var.f13488c = ux0Var;
        return pj0Var;
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, pj0 pj0Var) {
        tr0Var.getClass();
        pj0Var.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        q50VarMo10107c.mo9038i(ww3Var, 0, nj0.INSTANCE, pj0Var.f13487b);
        q50VarMo10107c.mo9038i(ww3Var, 1, tx0.INSTANCE, pj0Var.f13488c);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
