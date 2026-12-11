package p000;

import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class v20 implements lb1 {
    public static final v20 INSTANCE;
    private static final ww3 descriptor;

    static {
        v20 v20Var = new v20();
        INSTANCE = v20Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.comment.CommentResponse.OnResponseReceivedEndpoint", v20Var, 2);
        yd3Var.m11591j("reloadContinuationItemsCommand", true);
        yd3Var.m11591j("appendContinuationItemsAction", true);
        descriptor = yd3Var;
    }

    private v20() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        return new r42[]{BuiltinSerializersKt.m6900b(a30.INSTANCE), BuiltinSerializersKt.m6900b(w20.INSTANCE)};
    }

    @Override // p000.r42
    public final c30 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        boolean z = true;
        int i = 0;
        b30 b30Var = null;
        x20 x20Var = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else if (iMo6241v == 0) {
                b30Var = (b30) p50VarMo3016c.mo3026n(ww3Var, 0, a30.INSTANCE, b30Var);
                i |= 1;
            } else {
                if (iMo6241v != 1) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                x20Var = (x20) p50VarMo3016c.mo3026n(ww3Var, 1, w20.INSTANCE, x20Var);
                i |= 2;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new c30(i, b30Var, x20Var);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, c30 c30Var) {
        tr0Var.getClass();
        c30Var.getClass();
        x20 x20Var = c30Var.f1985b;
        b30 b30Var = c30Var.f1984a;
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        if (q50VarMo10107c.mo9037d(ww3Var) || b30Var != null) {
            q50VarMo10107c.mo9038i(ww3Var, 0, a30.INSTANCE, b30Var);
        }
        if (q50VarMo10107c.mo9037d(ww3Var) || x20Var != null) {
            q50VarMo10107c.mo9038i(ww3Var, 1, w20.INSTANCE, x20Var);
        }
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
