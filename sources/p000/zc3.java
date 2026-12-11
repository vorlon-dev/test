package p000;

import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class zc3 implements lb1 {
    public static final zc3 INSTANCE;
    private static final ww3 descriptor;

    static {
        zc3 zc3Var = new zc3();
        INSTANCE = zc3Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.response.PlayerResponse.PlayerConfig.AudioConfig", zc3Var, 2);
        yd3Var.m11591j("loudnessDb", false);
        yd3Var.m11591j("perceptualLoudnessDb", false);
        descriptor = yd3Var;
    }

    private zc3() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        jo0 jo0Var = jo0.f8586a;
        return new r42[]{BuiltinSerializersKt.m6900b(jo0Var), BuiltinSerializersKt.m6900b(jo0Var)};
    }

    @Override // p000.r42
    public final ad3 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        boolean z = true;
        int i = 0;
        Double d = null;
        Double d2 = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else if (iMo6241v == 0) {
                d = (Double) p50VarMo3016c.mo3026n(ww3Var, 0, jo0.f8586a, d);
                i |= 1;
            } else {
                if (iMo6241v != 1) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                d2 = (Double) p50VarMo3016c.mo3026n(ww3Var, 1, jo0.f8586a, d2);
                i |= 2;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new ad3(i, d, d2);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, ad3 ad3Var) {
        tr0Var.getClass();
        ad3Var.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        jo0 jo0Var = jo0.f8586a;
        q50VarMo10107c.mo9038i(ww3Var, 0, jo0Var, ad3Var.f213a);
        q50VarMo10107c.mo9038i(ww3Var, 1, jo0Var, ad3Var.f214b);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
