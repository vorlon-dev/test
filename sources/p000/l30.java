package p000;

import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class l30 implements lb1 {
    public static final l30 INSTANCE;
    private static final ww3 descriptor;

    static {
        l30 l30Var = new l30();
        INSTANCE = l30Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.comment.CommentThreadRenderer.Replies", l30Var, 1);
        yd3Var.m11591j("commentRepliesRenderer", true);
        descriptor = yd3Var;
    }

    private l30() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        return new r42[]{BuiltinSerializersKt.m6900b(m30.INSTANCE)};
    }

    @Override // p000.r42
    public final q30 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        boolean z = true;
        int i = 0;
        p30 p30Var = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else {
                if (iMo6241v != 0) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                p30Var = (p30) p50VarMo3016c.mo3026n(ww3Var, 0, m30.INSTANCE, p30Var);
                i = 1;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new q30(i, p30Var);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, q30 q30Var) {
        tr0Var.getClass();
        q30Var.getClass();
        p30 p30Var = q30Var.f13824a;
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        if (q50VarMo10107c.mo9037d(ww3Var) || p30Var != null) {
            q50VarMo10107c.mo9038i(ww3Var, 0, m30.INSTANCE, p30Var);
        }
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
