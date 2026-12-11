package p000;

import java.util.List;
import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class cz4 implements lb1 {
    public static final cz4 INSTANCE;
    private static final ww3 descriptor;

    static {
        cz4 cz4Var = new cz4();
        INSTANCE = cz4Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.YouTubeDataPage.Contents.TwoColumnWatchNextResults.Results.Results.Content.ItemSectionRenderer", cz4Var, 2);
        yd3Var.m11591j("contents", true);
        yd3Var.m11591j("sectionIdentifier", true);
        descriptor = yd3Var;
    }

    private cz4() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        return new r42[]{BuiltinSerializersKt.m6900b((r42) lz4.f10280c[0].getValue()), BuiltinSerializersKt.m6900b(e74.f4140a)};
    }

    @Override // p000.r42
    public final lz4 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        w52[] w52VarArr = lz4.f10280c;
        boolean z = true;
        int i = 0;
        List list = null;
        String str = null;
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
                str = (String) p50VarMo3016c.mo3026n(ww3Var, 1, e74.f4140a, str);
                i |= 2;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new lz4(str, i, list);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, lz4 lz4Var) {
        tr0Var.getClass();
        lz4Var.getClass();
        String str = lz4Var.f10282b;
        List list = lz4Var.f10281a;
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        w52[] w52VarArr = lz4.f10280c;
        if (q50VarMo10107c.mo9037d(ww3Var) || list != null) {
            q50VarMo10107c.mo9038i(ww3Var, 0, (r42) w52VarArr[0].getValue(), list);
        }
        if (q50VarMo10107c.mo9037d(ww3Var) || str != null) {
            q50VarMo10107c.mo9038i(ww3Var, 1, e74.f4140a, str);
        }
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
