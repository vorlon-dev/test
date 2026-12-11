package p000;

import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class g20 implements lb1 {
    public static final g20 INSTANCE;
    private static final ww3 descriptor;

    static {
        g20 g20Var = new g20();
        INSTANCE = g20Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.comment.CommentResponse.FrameworkUpdates.EntityBatchUpdate.Mutation.Payload.CommentEntityPayload.Properties", g20Var, 5);
        yd3Var.m11591j("commentId", true);
        yd3Var.m11591j("content", true);
        yd3Var.m11591j("publishedTime", true);
        yd3Var.m11591j("toolbarStateKey", true);
        yd3Var.m11591j("toolbarSurfaceKey", true);
        descriptor = yd3Var;
    }

    private g20() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        e74 e74Var = e74.f4140a;
        return new r42[]{BuiltinSerializersKt.m6900b(e74Var), BuiltinSerializersKt.m6900b(h20.INSTANCE), BuiltinSerializersKt.m6900b(e74Var), BuiltinSerializersKt.m6900b(e74Var), BuiltinSerializersKt.m6900b(e74Var)};
    }

    @Override // p000.r42
    public final j20 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        boolean z = true;
        int i = 0;
        String str = null;
        i20 i20Var = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else if (iMo6241v == 0) {
                str = (String) p50VarMo3016c.mo3026n(ww3Var, 0, e74.f4140a, str);
                i |= 1;
            } else if (iMo6241v == 1) {
                i20Var = (i20) p50VarMo3016c.mo3026n(ww3Var, 1, h20.INSTANCE, i20Var);
                i |= 2;
            } else if (iMo6241v == 2) {
                str2 = (String) p50VarMo3016c.mo3026n(ww3Var, 2, e74.f4140a, str2);
                i |= 4;
            } else if (iMo6241v == 3) {
                str3 = (String) p50VarMo3016c.mo3026n(ww3Var, 3, e74.f4140a, str3);
                i |= 8;
            } else {
                if (iMo6241v != 4) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                str4 = (String) p50VarMo3016c.mo3026n(ww3Var, 4, e74.f4140a, str4);
                i |= 16;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new j20(i, str, i20Var, str2, str3, str4);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, j20 j20Var) {
        tr0Var.getClass();
        j20Var.getClass();
        String str = j20Var.f8121e;
        String str2 = j20Var.f8120d;
        String str3 = j20Var.f8119c;
        i20 i20Var = j20Var.f8118b;
        String str4 = j20Var.f8117a;
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        if (q50VarMo10107c.mo9037d(ww3Var) || str4 != null) {
            q50VarMo10107c.mo9038i(ww3Var, 0, e74.f4140a, str4);
        }
        if (q50VarMo10107c.mo9037d(ww3Var) || i20Var != null) {
            q50VarMo10107c.mo9038i(ww3Var, 1, h20.INSTANCE, i20Var);
        }
        if (q50VarMo10107c.mo9037d(ww3Var) || str3 != null) {
            q50VarMo10107c.mo9038i(ww3Var, 2, e74.f4140a, str3);
        }
        if (q50VarMo10107c.mo9037d(ww3Var) || str2 != null) {
            q50VarMo10107c.mo9038i(ww3Var, 3, e74.f4140a, str2);
        }
        if (q50VarMo10107c.mo9037d(ww3Var) || str != null) {
            q50VarMo10107c.mo9038i(ww3Var, 4, e74.f4140a, str);
        }
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
