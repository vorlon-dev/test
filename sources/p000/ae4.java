package p000;

import io.flutter.plugins.urllauncher.WebViewActivity;
import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ae4 implements lb1 {
    public static final ae4 INSTANCE;
    private static final ww3 descriptor;

    static {
        ae4 ae4Var = new ae4();
        INSTANCE = ae4Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.Thumbnail", ae4Var, 3);
        yd3Var.m11591j(WebViewActivity.URL_EXTRA, false);
        yd3Var.m11591j("width", false);
        yd3Var.m11591j("height", false);
        descriptor = yd3Var;
    }

    private ae4() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        fy1 fy1Var = fy1.f5452a;
        return new r42[]{e74.f4140a, BuiltinSerializersKt.m6900b(fy1Var), BuiltinSerializersKt.m6900b(fy1Var)};
    }

    @Override // p000.r42
    public final be4 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        boolean z = true;
        int i = 0;
        String strMo3021i = null;
        Integer num = null;
        Integer num2 = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else if (iMo6241v == 0) {
                strMo3021i = p50VarMo3016c.mo3021i(ww3Var, 0);
                i |= 1;
            } else if (iMo6241v == 1) {
                num = (Integer) p50VarMo3016c.mo3026n(ww3Var, 1, fy1.f5452a, num);
                i |= 2;
            } else {
                if (iMo6241v != 2) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                num2 = (Integer) p50VarMo3016c.mo3026n(ww3Var, 2, fy1.f5452a, num2);
                i |= 4;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new be4(i, strMo3021i, num, num2);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, be4 be4Var) {
        tr0Var.getClass();
        be4Var.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        y64 y64Var = (y64) q50VarMo10107c;
        y64Var.m11502z(ww3Var, 0, be4Var.f1488a);
        fy1 fy1Var = fy1.f5452a;
        y64Var.mo9038i(ww3Var, 1, fy1Var, be4Var.f1489b);
        y64Var.mo9038i(ww3Var, 2, fy1Var, be4Var.f1490c);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
