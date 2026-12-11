package p000;

import java.util.List;
import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class dm4 implements lb1 {
    public static final dm4 INSTANCE;
    private static final ww3 descriptor;

    static {
        dm4 dm4Var = new dm4();
        INSTANCE = dm4Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.TwoColumnBrowseResultsRenderer.SectionListRenderer", dm4Var, 2);
        yd3Var.m11591j("contents", false);
        yd3Var.m11591j("continuations", false);
        descriptor = yd3Var;
    }

    private dm4() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        w52[] w52VarArr = gm4.f6026c;
        return new r42[]{BuiltinSerializersKt.m6900b((r42) w52VarArr[0].getValue()), BuiltinSerializersKt.m6900b((r42) w52VarArr[1].getValue())};
    }

    @Override // p000.r42
    public final gm4 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        w52[] w52VarArr = gm4.f6026c;
        boolean z = true;
        int i = 0;
        List list = null;
        List list2 = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else if (iMo6241v == 0) {
                list = (List) p50VarMo3016c.mo3026n(ww3Var, 0, (r42) w52VarArr[0].getValue(), list);
                i |= 1;
            } else {
                if (iMo6241v != 1) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                list2 = (List) p50VarMo3016c.mo3026n(ww3Var, 1, (r42) w52VarArr[1].getValue(), list2);
                i |= 2;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new gm4(list, i, list2);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, gm4 gm4Var) {
        tr0Var.getClass();
        gm4Var.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        w52[] w52VarArr = gm4.f6026c;
        q50VarMo10107c.mo9038i(ww3Var, 0, (r42) w52VarArr[0].getValue(), gm4Var.f6027a);
        q50VarMo10107c.mo9038i(ww3Var, 1, (r42) w52VarArr[1].getValue(), gm4Var.f6028b);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
