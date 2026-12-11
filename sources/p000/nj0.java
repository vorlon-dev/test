package p000;

import java.util.List;
import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class nj0 implements lb1 {
    public static final nj0 INSTANCE;
    private static final ww3 descriptor;

    static {
        nj0 nj0Var = new nj0();
        INSTANCE = nj0Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.DefaultServiceEndpoint.SubscribeEndpoint", nj0Var, 2);
        yd3Var.m11591j("channelIds", false);
        yd3Var.m11591j("params", true);
        descriptor = yd3Var;
    }

    private nj0() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.lb1
    public final r42[] childSerializers() {
        return new r42[]{oj0.f11863d[0].getValue(), BuiltinSerializersKt.m6900b(e74.f4140a)};
    }

    @Override // p000.r42
    public final oj0 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        w52[] w52VarArr = oj0.f11863d;
        boolean z = true;
        int i = 0;
        List list = null;
        String str = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else if (iMo6241v == 0) {
                list = (List) p50VarMo3016c.mo3035x(ww3Var, 0, (r42) w52VarArr[0].getValue(), list);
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
        return new oj0(str, i, list);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, oj0 oj0Var) {
        tr0Var.getClass();
        oj0Var.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        r42 r42Var = (r42) oj0.f11863d[0].getValue();
        List list = oj0Var.f11864b;
        String str = oj0Var.f11865c;
        y64 y64Var = (y64) q50VarMo10107c;
        y64Var.m11501y(ww3Var, 0, r42Var, list);
        if (y64Var.mo9037d(ww3Var) || str != null) {
            y64Var.mo9038i(ww3Var, 1, e74.f4140a, str);
        }
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
