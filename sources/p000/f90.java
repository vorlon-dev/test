package p000;

import io.flutter.plugins.firebase.auth.Constants;
import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class f90 implements lb1 {
    public static final f90 INSTANCE;
    private static final ww3 descriptor;

    static {
        f90 f90Var = new f90();
        INSTANCE = f90Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.ContinuationItemRenderer.ContinuationEndpoint.ContinuationCommand", f90Var, 1);
        yd3Var.m11591j(Constants.TOKEN, false);
        descriptor = yd3Var;
    }

    private f90() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        return new r42[]{BuiltinSerializersKt.m6900b(e74.f4140a)};
    }

    @Override // p000.r42
    public final h90 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        boolean z = true;
        int i = 0;
        String str = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else {
                if (iMo6241v != 0) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                str = (String) p50VarMo3016c.mo3026n(ww3Var, 0, e74.f4140a, str);
                i = 1;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new h90(i, str);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, h90 h90Var) {
        tr0Var.getClass();
        h90Var.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        q50VarMo10107c.mo9038i(ww3Var, 0, e74.f4140a, h90Var.f6431a);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
