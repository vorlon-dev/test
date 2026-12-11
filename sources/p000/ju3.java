package p000;

import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ju3 implements lb1 {
    public static final ju3 INSTANCE;
    private static final ww3 descriptor;

    static {
        ju3 ju3Var = new ju3();
        INSTANCE = ju3Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.body.SearchBody", ju3Var, 3);
        yd3Var.m11591j("context", false);
        yd3Var.m11591j("query", false);
        yd3Var.m11591j("params", false);
        descriptor = yd3Var;
    }

    private ju3() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        e74 e74Var = e74.f4140a;
        return new r42[]{a80.INSTANCE, BuiltinSerializersKt.m6900b(e74Var), BuiltinSerializersKt.m6900b(e74Var)};
    }

    @Override // p000.r42
    public final ku3 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        boolean z = true;
        int i = 0;
        n80 n80Var = null;
        String str = null;
        String str2 = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else if (iMo6241v == 0) {
                n80Var = (n80) p50VarMo3016c.mo3035x(ww3Var, 0, a80.INSTANCE, n80Var);
                i |= 1;
            } else if (iMo6241v == 1) {
                str = (String) p50VarMo3016c.mo3026n(ww3Var, 1, e74.f4140a, str);
                i |= 2;
            } else {
                if (iMo6241v != 2) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                str2 = (String) p50VarMo3016c.mo3026n(ww3Var, 2, e74.f4140a, str2);
                i |= 4;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new ku3(i, n80Var, str, str2);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, ku3 ku3Var) {
        tr0Var.getClass();
        ku3Var.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        y64 y64Var = (y64) q50VarMo10107c;
        y64Var.m11501y(ww3Var, 0, a80.INSTANCE, ku3Var.f9468a);
        e74 e74Var = e74.f4140a;
        y64Var.mo9038i(ww3Var, 1, e74Var, ku3Var.f9469b);
        y64Var.mo9038i(ww3Var, 2, e74Var, ku3Var.f9470c);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
