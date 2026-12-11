package p000;

import java.util.List;
import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: renamed from: er */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C1398er implements lb1 {
    public static final C1398er INSTANCE;
    private static final ww3 descriptor;

    static {
        C1398er c1398er = new C1398er();
        INSTANCE = c1398er;
        yd3 yd3Var = new yd3("com.music.innertube.models.response.BrowseResponse.ContinuationContents.MusicPlaylistShelfContinuation", c1398er, 2);
        yd3Var.m11591j("contents", true);
        yd3Var.m11591j("continuations", false);
        descriptor = yd3Var;
    }

    private C1398er() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.lb1
    public final r42[] childSerializers() {
        w52[] w52VarArr = C1451fr.f5335c;
        return new r42[]{w52VarArr[0].getValue(), BuiltinSerializersKt.m6900b((r42) w52VarArr[1].getValue())};
    }

    @Override // p000.r42
    public final C1451fr deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        w52[] w52VarArr = C1451fr.f5335c;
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
        return new C1451fr(list, i, list2);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, C1451fr c1451fr) {
        tr0Var.getClass();
        c1451fr.getClass();
        List list = c1451fr.f5336a;
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        w52[] w52VarArr = C1451fr.f5335c;
        if (q50VarMo10107c.mo9037d(ww3Var) || !nz1.m7903b(list, mr0.f10746a)) {
            ((y64) q50VarMo10107c).m11501y(ww3Var, 0, (r42) w52VarArr[0].getValue(), list);
        }
        q50VarMo10107c.mo9038i(ww3Var, 1, (r42) w52VarArr[1].getValue(), c1451fr.f5337b);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
