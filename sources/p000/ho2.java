package p000;

import java.util.List;
import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ho2 implements lb1 {
    public static final ho2 INSTANCE;
    private static final ww3 descriptor;

    static {
        ho2 ho2Var = new ho2();
        INSTANCE = ho2Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.MusicCarouselShelfRenderer", ho2Var, 4);
        yd3Var.m11591j("header", false);
        yd3Var.m11591j("contents", false);
        yd3Var.m11591j("itemSize", false);
        yd3Var.m11591j("numItemsPerColumn", false);
        descriptor = yd3Var;
    }

    private ho2() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.lb1
    public final r42[] childSerializers() {
        return new r42[]{BuiltinSerializersKt.m6900b(ko2.INSTANCE), oo2.f12810e[1].getValue(), e74.f4140a, BuiltinSerializersKt.m6900b(fy1.f5452a)};
    }

    @Override // p000.r42
    public final oo2 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        w52[] w52VarArr = oo2.f12810e;
        boolean z = true;
        int i = 0;
        no2 no2Var = null;
        List list = null;
        String strMo3021i = null;
        Integer num = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else if (iMo6241v == 0) {
                no2Var = (no2) p50VarMo3016c.mo3026n(ww3Var, 0, ko2.INSTANCE, no2Var);
                i |= 1;
            } else if (iMo6241v == 1) {
                list = (List) p50VarMo3016c.mo3035x(ww3Var, 1, (r42) w52VarArr[1].getValue(), list);
                i |= 2;
            } else if (iMo6241v == 2) {
                strMo3021i = p50VarMo3016c.mo3021i(ww3Var, 2);
                i |= 4;
            } else {
                if (iMo6241v != 3) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                num = (Integer) p50VarMo3016c.mo3026n(ww3Var, 3, fy1.f5452a, num);
                i |= 8;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new oo2(i, no2Var, list, strMo3021i, num);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, oo2 oo2Var) {
        tr0Var.getClass();
        oo2Var.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        w52[] w52VarArr = oo2.f12810e;
        q50VarMo10107c.mo9038i(ww3Var, 0, ko2.INSTANCE, oo2Var.f12811a);
        y64 y64Var = (y64) q50VarMo10107c;
        y64Var.m11501y(ww3Var, 1, (r42) w52VarArr[1].getValue(), oo2Var.f12812b);
        y64Var.m11502z(ww3Var, 2, oo2Var.f12813c);
        q50VarMo10107c.mo9038i(ww3Var, 3, fy1.f5452a, oo2Var.f12814d);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
