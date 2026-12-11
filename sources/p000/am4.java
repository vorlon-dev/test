package p000;

import java.util.List;
import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class am4 implements lb1 {
    public static final am4 INSTANCE;
    private static final ww3 descriptor;

    static {
        am4 am4Var = new am4();
        INSTANCE = am4Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.TwoColumnBrowseResultsRenderer", am4Var, 2);
        yd3Var.m11591j("secondaryContents", false);
        yd3Var.m11591j("tabs", false);
        descriptor = yd3Var;
    }

    private am4() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        return new r42[]{BuiltinSerializersKt.m6900b(bm4.INSTANCE), BuiltinSerializersKt.m6900b((r42) hm4.f6711c[1].getValue())};
    }

    @Override // p000.r42
    public final hm4 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        w52[] w52VarArr = hm4.f6711c;
        boolean z = true;
        int i = 0;
        cm4 cm4Var = null;
        List list = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else if (iMo6241v == 0) {
                cm4Var = (cm4) p50VarMo3016c.mo3026n(ww3Var, 0, bm4.INSTANCE, cm4Var);
                i |= 1;
            } else {
                if (iMo6241v != 1) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                list = (List) p50VarMo3016c.mo3026n(ww3Var, 1, (r42) w52VarArr[1].getValue(), list);
                i |= 2;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new hm4(i, cm4Var, list);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, hm4 hm4Var) {
        tr0Var.getClass();
        hm4Var.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        w52[] w52VarArr = hm4.f6711c;
        q50VarMo10107c.mo9038i(ww3Var, 0, bm4.INSTANCE, hm4Var.f6712a);
        q50VarMo10107c.mo9038i(ww3Var, 1, (r42) w52VarArr[1].getValue(), hm4Var.f6713b);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
