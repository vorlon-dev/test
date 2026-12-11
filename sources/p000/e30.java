package p000;

import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e30 implements lb1 {
    public static final e30 INSTANCE;
    private static final ww3 descriptor;

    static {
        e30 e30Var = new e30();
        INSTANCE = e30Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.comment.CommentThreadRenderer", e30Var, 3);
        yd3Var.m11591j("comment", true);
        yd3Var.m11591j("commentViewModel", true);
        yd3Var.m11591j("replies", true);
        descriptor = yd3Var;
    }

    private e30() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        return new r42[]{BuiltinSerializersKt.m6900b(f30.INSTANCE), BuiltinSerializersKt.m6900b(h30.INSTANCE), BuiltinSerializersKt.m6900b(l30.INSTANCE)};
    }

    @Override // p000.r42
    public final r30 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        boolean z = true;
        int i = 0;
        g30 g30Var = null;
        k30 k30Var = null;
        q30 q30Var = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else if (iMo6241v == 0) {
                g30Var = (g30) p50VarMo3016c.mo3026n(ww3Var, 0, f30.INSTANCE, g30Var);
                i |= 1;
            } else if (iMo6241v == 1) {
                k30Var = (k30) p50VarMo3016c.mo3026n(ww3Var, 1, h30.INSTANCE, k30Var);
                i |= 2;
            } else {
                if (iMo6241v != 2) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                q30Var = (q30) p50VarMo3016c.mo3026n(ww3Var, 2, l30.INSTANCE, q30Var);
                i |= 4;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new r30(i, g30Var, k30Var, q30Var);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, r30 r30Var) {
        tr0Var.getClass();
        r30Var.getClass();
        q30 q30Var = r30Var.f14543c;
        k30 k30Var = r30Var.f14542b;
        g30 g30Var = r30Var.f14541a;
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        if (q50VarMo10107c.mo9037d(ww3Var) || g30Var != null) {
            q50VarMo10107c.mo9038i(ww3Var, 0, f30.INSTANCE, g30Var);
        }
        if (q50VarMo10107c.mo9037d(ww3Var) || k30Var != null) {
            q50VarMo10107c.mo9038i(ww3Var, 1, h30.INSTANCE, k30Var);
        }
        if (q50VarMo10107c.mo9037d(ww3Var) || q30Var != null) {
            q50VarMo10107c.mo9038i(ww3Var, 2, l30.INSTANCE, q30Var);
        }
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
