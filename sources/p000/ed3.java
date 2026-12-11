package p000;

import androidx.media3.extractor.text.ttml.TtmlNode;
import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ed3 implements lb1 {
    public static final ed3 INSTANCE;
    private static final ww3 descriptor;

    static {
        ed3 ed3Var = new ed3();
        INSTANCE = ed3Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.response.PlayerResponse.StreamingData.Format.AudioTrack", ed3Var, 3);
        yd3Var.m11591j("displayName", false);
        yd3Var.m11591j(TtmlNode.ATTR_ID, false);
        yd3Var.m11591j("isAutoDubbed", false);
        descriptor = yd3Var;
    }

    private ed3() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        e74 e74Var = e74.f4140a;
        return new r42[]{BuiltinSerializersKt.m6900b(e74Var), BuiltinSerializersKt.m6900b(e74Var), BuiltinSerializersKt.m6900b(C0489bq.f1675a)};
    }

    @Override // p000.r42
    public final fd3 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        boolean z = true;
        int i = 0;
        String str = null;
        String str2 = null;
        Boolean bool = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else if (iMo6241v == 0) {
                str = (String) p50VarMo3016c.mo3026n(ww3Var, 0, e74.f4140a, str);
                i |= 1;
            } else if (iMo6241v == 1) {
                str2 = (String) p50VarMo3016c.mo3026n(ww3Var, 1, e74.f4140a, str2);
                i |= 2;
            } else {
                if (iMo6241v != 2) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                bool = (Boolean) p50VarMo3016c.mo3026n(ww3Var, 2, C0489bq.f1675a, bool);
                i |= 4;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new fd3(i, str, str2, bool);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, fd3 fd3Var) {
        tr0Var.getClass();
        fd3Var.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        e74 e74Var = e74.f4140a;
        q50VarMo10107c.mo9038i(ww3Var, 0, e74Var, fd3Var.f4955a);
        q50VarMo10107c.mo9038i(ww3Var, 1, e74Var, fd3Var.f4956b);
        q50VarMo10107c.mo9038i(ww3Var, 2, C0489bq.f1675a, fd3Var.f4957c);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
