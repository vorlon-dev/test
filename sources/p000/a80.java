package p000;

import io.flutter.plugins.firebase.auth.Constants;
import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a80 implements lb1 {
    public static final a80 INSTANCE;
    private static final ww3 descriptor;

    static {
        a80 a80Var = new a80();
        INSTANCE = a80Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.Context", a80Var, 4);
        yd3Var.m11591j("client", false);
        yd3Var.m11591j("thirdParty", true);
        yd3Var.m11591j("request", true);
        yd3Var.m11591j(Constants.USER, true);
        descriptor = yd3Var;
    }

    private a80() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        return new r42[]{b80.INSTANCE, BuiltinSerializersKt.m6900b(h80.INSTANCE), e80.INSTANCE, j80.INSTANCE};
    }

    @Override // p000.r42
    public final n80 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        boolean z = true;
        int i = 0;
        c80 c80Var = null;
        i80 i80Var = null;
        f80 f80Var = null;
        k80 k80Var = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else if (iMo6241v == 0) {
                c80Var = (c80) p50VarMo3016c.mo3035x(ww3Var, 0, b80.INSTANCE, c80Var);
                i |= 1;
            } else if (iMo6241v == 1) {
                i80Var = (i80) p50VarMo3016c.mo3026n(ww3Var, 1, h80.INSTANCE, i80Var);
                i |= 2;
            } else if (iMo6241v == 2) {
                f80Var = (f80) p50VarMo3016c.mo3035x(ww3Var, 2, e80.INSTANCE, f80Var);
                i |= 4;
            } else {
                if (iMo6241v != 3) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                k80Var = (k80) p50VarMo3016c.mo3035x(ww3Var, 3, j80.INSTANCE, k80Var);
                i |= 8;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new n80(i, c80Var, i80Var, f80Var, k80Var);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, n80 n80Var) {
        tr0Var.getClass();
        n80Var.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        b80 b80Var = b80.INSTANCE;
        c80 c80Var = n80Var.f11020a;
        k80 k80Var = n80Var.f11023d;
        f80 f80Var = n80Var.f11022c;
        i80 i80Var = n80Var.f11021b;
        y64 y64Var = (y64) q50VarMo10107c;
        y64Var.m11501y(ww3Var, 0, b80Var, c80Var);
        if (y64Var.mo9037d(ww3Var) || i80Var != null) {
            y64Var.mo9038i(ww3Var, 1, h80.INSTANCE, i80Var);
        }
        if (y64Var.mo9037d(ww3Var) || !nz1.m7903b(f80Var, new f80())) {
            y64Var.m11501y(ww3Var, 2, e80.INSTANCE, f80Var);
        }
        if (y64Var.mo9037d(ww3Var) || !nz1.m7903b(k80Var, new k80(3))) {
            y64Var.m11501y(ww3Var, 3, j80.INSTANCE, k80Var);
        }
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
