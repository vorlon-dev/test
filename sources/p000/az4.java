package p000;

import java.util.List;
import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class az4 implements lb1 {
    public static final az4 INSTANCE;
    private static final ww3 descriptor;

    static {
        az4 az4Var = new az4();
        INSTANCE = az4Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.YouTubeDataPage.Contents.TwoColumnWatchNextResults.Results.Results", az4Var, 1);
        yd3Var.m11591j("contents", true);
        descriptor = yd3Var;
    }

    private az4() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        return new r42[]{BuiltinSerializersKt.m6900b((r42) r05.f14504b[0].getValue())};
    }

    @Override // p000.r42
    public final r05 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        w52[] w52VarArr = r05.f14504b;
        boolean z = true;
        int i = 0;
        List list = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else {
                if (iMo6241v != 0) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                list = (List) p50VarMo3016c.mo3026n(ww3Var, 0, (r42) w52VarArr[0].getValue(), list);
                i = 1;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new r05(i, list);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, r05 r05Var) {
        tr0Var.getClass();
        r05Var.getClass();
        List list = r05Var.f14505a;
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        w52[] w52VarArr = r05.f14504b;
        if (q50VarMo10107c.mo9037d(ww3Var) || list != null) {
            q50VarMo10107c.mo9038i(ww3Var, 0, (r42) w52VarArr[0].getValue(), list);
        }
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
