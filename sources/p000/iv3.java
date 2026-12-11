package p000;

import java.util.List;
import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class iv3 implements lb1 {
    public static final iv3 INSTANCE;
    private static final ww3 descriptor;

    static {
        iv3 iv3Var = new iv3();
        INSTANCE = iv3Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.SectionListRenderer", iv3Var, 3);
        yd3Var.m11591j("header", false);
        yd3Var.m11591j("contents", false);
        yd3Var.m11591j("continuations", false);
        descriptor = yd3Var;
    }

    private iv3() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        w52[] w52VarArr = tv3.f16523d;
        return new r42[]{BuiltinSerializersKt.m6900b(lv3.INSTANCE), BuiltinSerializersKt.m6900b((r42) w52VarArr[1].getValue()), BuiltinSerializersKt.m6900b((r42) w52VarArr[2].getValue())};
    }

    @Override // p000.r42
    public final tv3 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        w52[] w52VarArr = tv3.f16523d;
        boolean z = true;
        int i = 0;
        sv3 sv3Var = null;
        List list = null;
        List list2 = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else if (iMo6241v == 0) {
                sv3Var = (sv3) p50VarMo3016c.mo3026n(ww3Var, 0, lv3.INSTANCE, sv3Var);
                i |= 1;
            } else if (iMo6241v == 1) {
                list = (List) p50VarMo3016c.mo3026n(ww3Var, 1, (r42) w52VarArr[1].getValue(), list);
                i |= 2;
            } else {
                if (iMo6241v != 2) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                list2 = (List) p50VarMo3016c.mo3026n(ww3Var, 2, (r42) w52VarArr[2].getValue(), list2);
                i |= 4;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new tv3(i, sv3Var, list, list2);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, tv3 tv3Var) {
        tr0Var.getClass();
        tv3Var.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        w52[] w52VarArr = tv3.f16523d;
        q50VarMo10107c.mo9038i(ww3Var, 0, lv3.INSTANCE, tv3Var.f16524a);
        q50VarMo10107c.mo9038i(ww3Var, 1, (r42) w52VarArr[1].getValue(), tv3Var.f16525b);
        q50VarMo10107c.mo9038i(ww3Var, 2, (r42) w52VarArr[2].getValue(), tv3Var.f16526c);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
