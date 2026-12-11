package p000;

import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c20 implements lb1 {
    public static final c20 INSTANCE;
    private static final ww3 descriptor;

    static {
        c20 c20Var = new c20();
        INSTANCE = c20Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.comment.CommentResponse.FrameworkUpdates.EntityBatchUpdate.Mutation.Payload", c20Var, 3);
        yd3Var.m11591j("commentEntityPayload", true);
        yd3Var.m11591j("engagementToolbarStateEntityPayload", true);
        yd3Var.m11591j("engagementToolbarSurfaceEntityPayload", true);
        descriptor = yd3Var;
    }

    private c20() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        return new r42[]{BuiltinSerializersKt.m6900b(d20.INSTANCE), BuiltinSerializersKt.m6900b(l20.INSTANCE), BuiltinSerializersKt.m6900b(n20.INSTANCE)};
    }

    @Override // p000.r42
    public final r20 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        boolean z = true;
        int i = 0;
        k20 k20Var = null;
        m20 m20Var = null;
        q20 q20Var = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else if (iMo6241v == 0) {
                k20Var = (k20) p50VarMo3016c.mo3026n(ww3Var, 0, d20.INSTANCE, k20Var);
                i |= 1;
            } else if (iMo6241v == 1) {
                m20Var = (m20) p50VarMo3016c.mo3026n(ww3Var, 1, l20.INSTANCE, m20Var);
                i |= 2;
            } else {
                if (iMo6241v != 2) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                q20Var = (q20) p50VarMo3016c.mo3026n(ww3Var, 2, n20.INSTANCE, q20Var);
                i |= 4;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new r20(i, k20Var, m20Var, q20Var);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, r20 r20Var) {
        tr0Var.getClass();
        r20Var.getClass();
        q20 q20Var = r20Var.f14527c;
        m20 m20Var = r20Var.f14526b;
        k20 k20Var = r20Var.f14525a;
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        if (q50VarMo10107c.mo9037d(ww3Var) || k20Var != null) {
            q50VarMo10107c.mo9038i(ww3Var, 0, d20.INSTANCE, k20Var);
        }
        if (q50VarMo10107c.mo9037d(ww3Var) || m20Var != null) {
            q50VarMo10107c.mo9038i(ww3Var, 1, l20.INSTANCE, m20Var);
        }
        if (q50VarMo10107c.mo9037d(ww3Var) || q20Var != null) {
            q50VarMo10107c.mo9038i(ww3Var, 2, n20.INSTANCE, q20Var);
        }
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
