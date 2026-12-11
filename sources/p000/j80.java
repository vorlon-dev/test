package p000;

import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class j80 implements lb1 {
    public static final j80 INSTANCE;
    private static final ww3 descriptor;

    static {
        j80 j80Var = new j80();
        INSTANCE = j80Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.Context.User", j80Var, 2);
        yd3Var.m11591j("lockedSafetyMode", true);
        yd3Var.m11591j("onBehalfOfUser", true);
        descriptor = yd3Var;
    }

    private j80() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        return new r42[]{C0489bq.f1675a, BuiltinSerializersKt.m6900b(e74.f4140a)};
    }

    @Override // p000.r42
    public final k80 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        boolean z = true;
        int i = 0;
        boolean zMo3011B = false;
        String str = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else if (iMo6241v == 0) {
                zMo3011B = p50VarMo3016c.mo3011B(ww3Var, 0);
                i |= 1;
            } else {
                if (iMo6241v != 1) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                str = (String) p50VarMo3016c.mo3026n(ww3Var, 1, e74.f4140a, str);
                i |= 2;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new k80(i, str, zMo3011B);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, k80 k80Var) {
        tr0Var.getClass();
        k80Var.getClass();
        String str = k80Var.f9004b;
        boolean z = k80Var.f9003a;
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        if (q50VarMo10107c.mo9037d(ww3Var) || z) {
            ((y64) q50VarMo10107c).m11495s(ww3Var, 0, z);
        }
        if (q50VarMo10107c.mo9037d(ww3Var) || str != null) {
            q50VarMo10107c.mo9038i(ww3Var, 1, e74.f4140a, str);
        }
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
