package p000;

import io.flutter.plugins.firebase.crashlytics.Constants;
import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d20 implements lb1 {
    public static final d20 INSTANCE;
    private static final ww3 descriptor;

    static {
        d20 d20Var = new d20();
        INSTANCE = d20Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.comment.CommentResponse.FrameworkUpdates.EntityBatchUpdate.Mutation.Payload.CommentEntityPayload", d20Var, 4);
        yd3Var.m11591j(Constants.KEY, true);
        yd3Var.m11591j("properties", true);
        yd3Var.m11591j("author", true);
        yd3Var.m11591j("toolbar", true);
        descriptor = yd3Var;
    }

    private d20() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        return new r42[]{BuiltinSerializersKt.m6900b(e74.f4140a), BuiltinSerializersKt.m6900b(g20.INSTANCE), BuiltinSerializersKt.m6900b(e20.INSTANCE), BuiltinSerializersKt.m6900b(o20.INSTANCE)};
    }

    @Override // p000.r42
    public final k20 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        boolean z = true;
        int i = 0;
        String str = null;
        j20 j20Var = null;
        f20 f20Var = null;
        p20 p20Var = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else if (iMo6241v == 0) {
                str = (String) p50VarMo3016c.mo3026n(ww3Var, 0, e74.f4140a, str);
                i |= 1;
            } else if (iMo6241v == 1) {
                j20Var = (j20) p50VarMo3016c.mo3026n(ww3Var, 1, g20.INSTANCE, j20Var);
                i |= 2;
            } else if (iMo6241v == 2) {
                f20Var = (f20) p50VarMo3016c.mo3026n(ww3Var, 2, e20.INSTANCE, f20Var);
                i |= 4;
            } else {
                if (iMo6241v != 3) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                p20Var = (p20) p50VarMo3016c.mo3026n(ww3Var, 3, o20.INSTANCE, p20Var);
                i |= 8;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new k20(i, str, j20Var, f20Var, p20Var);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, k20 k20Var) {
        tr0Var.getClass();
        k20Var.getClass();
        p20 p20Var = k20Var.f8862d;
        f20 f20Var = k20Var.f8861c;
        j20 j20Var = k20Var.f8860b;
        String str = k20Var.f8859a;
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        if (q50VarMo10107c.mo9037d(ww3Var) || str != null) {
            q50VarMo10107c.mo9038i(ww3Var, 0, e74.f4140a, str);
        }
        if (q50VarMo10107c.mo9037d(ww3Var) || j20Var != null) {
            q50VarMo10107c.mo9038i(ww3Var, 1, g20.INSTANCE, j20Var);
        }
        if (q50VarMo10107c.mo9037d(ww3Var) || f20Var != null) {
            q50VarMo10107c.mo9038i(ww3Var, 2, e20.INSTANCE, f20Var);
        }
        if (q50VarMo10107c.mo9037d(ww3Var) || p20Var != null) {
            q50VarMo10107c.mo9038i(ww3Var, 3, o20.INSTANCE, p20Var);
        }
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
