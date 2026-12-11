package p000;

import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class nu3 implements lb1 {
    public static final nu3 INSTANCE;
    private static final ww3 descriptor;

    static {
        nu3 nu3Var = new nu3();
        INSTANCE = nu3Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.response.SearchResponse", nu3Var, 2);
        yd3Var.m11591j("contents", false);
        yd3Var.m11591j("continuationContents", false);
        descriptor = yd3Var;
    }

    private nu3() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        return new r42[]{BuiltinSerializersKt.m6900b(ou3.INSTANCE), BuiltinSerializersKt.m6900b(qu3.INSTANCE)};
    }

    @Override // p000.r42
    public final wu3 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        boolean z = true;
        int i = 0;
        pu3 pu3Var = null;
        vu3 vu3Var = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else if (iMo6241v == 0) {
                pu3Var = (pu3) p50VarMo3016c.mo3026n(ww3Var, 0, ou3.INSTANCE, pu3Var);
                i |= 1;
            } else {
                if (iMo6241v != 1) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                vu3Var = (vu3) p50VarMo3016c.mo3026n(ww3Var, 1, qu3.INSTANCE, vu3Var);
                i |= 2;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new wu3(i, pu3Var, vu3Var);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, wu3 wu3Var) {
        tr0Var.getClass();
        wu3Var.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        q50VarMo10107c.mo9038i(ww3Var, 0, ou3.INSTANCE, wu3Var.f18556a);
        q50VarMo10107c.mo9038i(ww3Var, 1, qu3.INSTANCE, wu3Var.f18557b);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
