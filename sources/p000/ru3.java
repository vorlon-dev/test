package p000;

import java.util.List;
import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ru3 implements lb1 {
    public static final ru3 INSTANCE;
    private static final ww3 descriptor;

    static {
        ru3 ru3Var = new ru3();
        INSTANCE = ru3Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.response.SearchResponse.ContinuationContents.MusicShelfContinuation", ru3Var, 2);
        yd3Var.m11591j("contents", false);
        yd3Var.m11591j("continuations", false);
        descriptor = yd3Var;
    }

    private ru3() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.lb1
    public final r42[] childSerializers() {
        w52[] w52VarArr = uu3.f17252c;
        return new r42[]{w52VarArr[0].getValue(), BuiltinSerializersKt.m6900b((r42) w52VarArr[1].getValue())};
    }

    @Override // p000.r42
    public final uu3 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        w52[] w52VarArr = uu3.f17252c;
        boolean z = true;
        int i = 0;
        List list = null;
        List list2 = null;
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
                list2 = (List) p50VarMo3016c.mo3026n(ww3Var, 1, (r42) w52VarArr[1].getValue(), list2);
                i |= 2;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new uu3(list, i, list2);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, uu3 uu3Var) {
        tr0Var.getClass();
        uu3Var.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        w52[] w52VarArr = uu3.f17252c;
        y64 y64Var = (y64) q50VarMo10107c;
        y64Var.m11501y(ww3Var, 0, (r42) w52VarArr[0].getValue(), uu3Var.f17253a);
        y64Var.mo9038i(ww3Var, 1, (r42) w52VarArr[1].getValue(), uu3Var.f17254b);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
