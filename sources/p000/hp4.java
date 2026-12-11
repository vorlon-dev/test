package p000;

import io.flutter.plugins.urllauncher.WebViewActivity;
import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class hp4 implements lb1 {
    public static final hp4 INSTANCE;
    private static final ww3 descriptor;

    static {
        hp4 hp4Var = new hp4();
        INSTANCE = hp4Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.UrlEndpoint", hp4Var, 2);
        yd3Var.m11591j(WebViewActivity.URL_EXTRA, true);
        yd3Var.m11591j("target", true);
        descriptor = yd3Var;
    }

    private hp4() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        e74 e74Var = e74.f4140a;
        return new r42[]{BuiltinSerializersKt.m6900b(e74Var), BuiltinSerializersKt.m6900b(e74Var)};
    }

    @Override // p000.r42
    public final ip4 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        boolean z = true;
        int i = 0;
        String str = null;
        String str2 = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else if (iMo6241v == 0) {
                str = (String) p50VarMo3016c.mo3026n(ww3Var, 0, e74.f4140a, str);
                i |= 1;
            } else {
                if (iMo6241v != 1) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                str2 = (String) p50VarMo3016c.mo3026n(ww3Var, 1, e74.f4140a, str2);
                i |= 2;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new ip4(i, str, str2);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, ip4 ip4Var) {
        tr0Var.getClass();
        ip4Var.getClass();
        String str = ip4Var.f7460b;
        String str2 = ip4Var.f7459a;
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        if (q50VarMo10107c.mo9037d(ww3Var) || str2 != null) {
            q50VarMo10107c.mo9038i(ww3Var, 0, e74.f4140a, str2);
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
