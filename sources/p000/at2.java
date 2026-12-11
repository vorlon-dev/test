package p000;

import java.util.List;
import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class at2 implements lb1 {
    public static final at2 INSTANCE;
    private static final ww3 descriptor;

    static {
        at2 at2Var = new at2();
        INSTANCE = at2Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.response.NextResponse", at2Var, 4);
        yd3Var.m11591j("contents", false);
        yd3Var.m11591j("engagementPanels", true);
        yd3Var.m11591j("continuationContents", false);
        yd3Var.m11591j("currentVideoEndpoint", false);
        descriptor = yd3Var;
    }

    private at2() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        return new r42[]{bt2.INSTANCE, BuiltinSerializersKt.m6900b((r42) tt2.f16490e[1].getValue()), BuiltinSerializersKt.m6900b(jt2.INSTANCE), BuiltinSerializersKt.m6900b(ur2.INSTANCE)};
    }

    @Override // p000.r42
    public final tt2 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        w52[] w52VarArr = tt2.f16490e;
        boolean z = true;
        int i = 0;
        it2 it2Var = null;
        List list = null;
        kt2 kt2Var = null;
        xr2 xr2Var = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else if (iMo6241v == 0) {
                it2Var = (it2) p50VarMo3016c.mo3035x(ww3Var, 0, bt2.INSTANCE, it2Var);
                i |= 1;
            } else if (iMo6241v == 1) {
                list = (List) p50VarMo3016c.mo3026n(ww3Var, 1, (r42) w52VarArr[1].getValue(), list);
                i |= 2;
            } else if (iMo6241v == 2) {
                kt2Var = (kt2) p50VarMo3016c.mo3026n(ww3Var, 2, jt2.INSTANCE, kt2Var);
                i |= 4;
            } else {
                if (iMo6241v != 3) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                xr2Var = (xr2) p50VarMo3016c.mo3026n(ww3Var, 3, ur2.INSTANCE, xr2Var);
                i |= 8;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new tt2(i, it2Var, list, kt2Var, xr2Var);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, tt2 tt2Var) {
        tr0Var.getClass();
        tt2Var.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        w52[] w52VarArr = tt2.f16490e;
        bt2 bt2Var = bt2.INSTANCE;
        it2 it2Var = tt2Var.f16491a;
        List list = tt2Var.f16492b;
        y64 y64Var = (y64) q50VarMo10107c;
        y64Var.m11501y(ww3Var, 0, bt2Var, it2Var);
        if (y64Var.mo9037d(ww3Var) || list != null) {
            y64Var.mo9038i(ww3Var, 1, (r42) w52VarArr[1].getValue(), list);
        }
        y64Var.mo9038i(ww3Var, 2, jt2.INSTANCE, tt2Var.f16493c);
        y64Var.mo9038i(ww3Var, 3, ur2.INSTANCE, tt2Var.f16494d);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
