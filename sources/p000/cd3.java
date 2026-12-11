package p000;

import java.util.List;
import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class cd3 implements lb1 {
    public static final cd3 INSTANCE;
    private static final ww3 descriptor;

    static {
        cd3 cd3Var = new cd3();
        INSTANCE = cd3Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.response.PlayerResponse.StreamingData", cd3Var, 3);
        yd3Var.m11591j("formats", false);
        yd3Var.m11591j("adaptiveFormats", false);
        yd3Var.m11591j("expiresInSeconds", false);
        descriptor = yd3Var;
    }

    private cd3() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.lb1
    public final r42[] childSerializers() {
        w52[] w52VarArr = hd3.f6537d;
        return new r42[]{BuiltinSerializersKt.m6900b((r42) w52VarArr[0].getValue()), w52VarArr[1].getValue(), fy1.f5452a};
    }

    @Override // p000.r42
    public final hd3 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        w52[] w52VarArr = hd3.f6537d;
        boolean z = true;
        int i = 0;
        int iMo3024l = 0;
        List list = null;
        List list2 = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else if (iMo6241v == 0) {
                list = (List) p50VarMo3016c.mo3026n(ww3Var, 0, (r42) w52VarArr[0].getValue(), list);
                i |= 1;
            } else if (iMo6241v == 1) {
                list2 = (List) p50VarMo3016c.mo3035x(ww3Var, 1, (r42) w52VarArr[1].getValue(), list2);
                i |= 2;
            } else {
                if (iMo6241v != 2) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                iMo3024l = p50VarMo3016c.mo3024l(ww3Var, 2);
                i |= 4;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new hd3(i, list, list2, iMo3024l);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, hd3 hd3Var) {
        tr0Var.getClass();
        hd3Var.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        w52[] w52VarArr = hd3.f6537d;
        q50VarMo10107c.mo9038i(ww3Var, 0, (r42) w52VarArr[0].getValue(), hd3Var.f6538a);
        y64 y64Var = (y64) q50VarMo10107c;
        y64Var.m11501y(ww3Var, 1, (r42) w52VarArr[1].getValue(), hd3Var.f6539b);
        y64Var.m11499w(2, hd3Var.f6540c, ww3Var);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
