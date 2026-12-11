package p000;

import java.util.Map;
import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ey3 implements lb1 {
    public static final ey3 INSTANCE;
    private static final ww3 descriptor;

    static {
        ey3 ey3Var = new ey3();
        INSTANCE = ey3Var;
        yd3 yd3Var = new yd3("com.google.firebase.sessions.SessionData", ey3Var, 3);
        yd3Var.m11591j("sessionDetails", false);
        yd3Var.m11591j("backgroundTime", true);
        yd3Var.m11591j("processDataMap", true);
        descriptor = yd3Var;
    }

    private ey3() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        return new r42[]{hy3.INSTANCE, BuiltinSerializersKt.m6900b(re4.INSTANCE), BuiltinSerializersKt.m6900b((r42) fy3.f5458d[2].getValue())};
    }

    @Override // p000.r42
    public final fy3 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        w52[] w52VarArr = fy3.f5458d;
        boolean z = true;
        int i = 0;
        iy3 iy3Var = null;
        te4 te4Var = null;
        Map map = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else if (iMo6241v == 0) {
                iy3Var = (iy3) p50VarMo3016c.mo3035x(ww3Var, 0, hy3.INSTANCE, iy3Var);
                i |= 1;
            } else if (iMo6241v == 1) {
                te4Var = (te4) p50VarMo3016c.mo3026n(ww3Var, 1, re4.INSTANCE, te4Var);
                i |= 2;
            } else {
                if (iMo6241v != 2) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                map = (Map) p50VarMo3016c.mo3026n(ww3Var, 2, (r42) w52VarArr[2].getValue(), map);
                i |= 4;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new fy3(i, iy3Var, te4Var, map);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, fy3 fy3Var) {
        tr0Var.getClass();
        fy3Var.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        w52[] w52VarArr = fy3.f5458d;
        hy3 hy3Var = hy3.INSTANCE;
        iy3 iy3Var = fy3Var.f5459a;
        Map map = fy3Var.f5461c;
        te4 te4Var = fy3Var.f5460b;
        y64 y64Var = (y64) q50VarMo10107c;
        y64Var.m11501y(ww3Var, 0, hy3Var, iy3Var);
        if (y64Var.mo9037d(ww3Var) || te4Var != null) {
            y64Var.mo9038i(ww3Var, 1, re4.INSTANCE, te4Var);
        }
        if (y64Var.mo9037d(ww3Var) || map != null) {
            y64Var.mo9038i(ww3Var, 2, (r42) w52VarArr[2].getValue(), map);
        }
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
