package p000;

import io.flutter.plugins.firebase.crashlytics.Constants;
import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class l20 implements lb1 {
    public static final l20 INSTANCE;
    private static final ww3 descriptor;

    static {
        l20 l20Var = new l20();
        INSTANCE = l20Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.comment.CommentResponse.FrameworkUpdates.EntityBatchUpdate.Mutation.Payload.EngagementToolbarStateEntityPayload", l20Var, 3);
        yd3Var.m11591j(Constants.KEY, true);
        yd3Var.m11591j("likeState", true);
        yd3Var.m11591j("heartState", true);
        descriptor = yd3Var;
    }

    private l20() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        e74 e74Var = e74.f4140a;
        return new r42[]{BuiltinSerializersKt.m6900b(e74Var), BuiltinSerializersKt.m6900b(e74Var), BuiltinSerializersKt.m6900b(e74Var)};
    }

    @Override // p000.r42
    public final m20 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        boolean z = true;
        int i = 0;
        String str = null;
        String str2 = null;
        String str3 = null;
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
                str3 = (String) p50VarMo3016c.mo3026n(ww3Var, 2, e74.f4140a, str3);
                i |= 4;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new m20(i, str, str2, str3);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, m20 m20Var) {
        tr0Var.getClass();
        m20Var.getClass();
        String str = m20Var.f10316c;
        String str2 = m20Var.f10315b;
        String str3 = m20Var.f10314a;
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        if (q50VarMo10107c.mo9037d(ww3Var) || str3 != null) {
            q50VarMo10107c.mo9038i(ww3Var, 0, e74.f4140a, str3);
        }
        if (q50VarMo10107c.mo9037d(ww3Var) || str2 != null) {
            q50VarMo10107c.mo9038i(ww3Var, 1, e74.f4140a, str2);
        }
        if (q50VarMo10107c.mo9037d(ww3Var) || str != null) {
            q50VarMo10107c.mo9038i(ww3Var, 2, e74.f4140a, str);
        }
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
