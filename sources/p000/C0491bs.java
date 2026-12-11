package p000;

import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: renamed from: bs */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C0491bs implements lb1 {
    public static final C0491bs INSTANCE;
    private static final ww3 descriptor;

    static {
        C0491bs c0491bs = new C0491bs();
        INSTANCE = c0491bs;
        yd3 yd3Var = new yd3("com.music.innertube.models.response.BrowseResponse.Microformat", c0491bs, 1);
        yd3Var.m11591j("microformatDataRenderer", false);
        descriptor = yd3Var;
    }

    private C0491bs() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        return new r42[]{BuiltinSerializersKt.m6900b(C1284cs.INSTANCE)};
    }

    @Override // p000.r42
    public final C1399es deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        boolean z = true;
        int i = 0;
        C1328ds c1328ds = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else {
                if (iMo6241v != 0) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                c1328ds = (C1328ds) p50VarMo3016c.mo3026n(ww3Var, 0, C1284cs.INSTANCE, c1328ds);
                i = 1;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new C1399es(i, c1328ds);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, C1399es c1399es) {
        tr0Var.getClass();
        c1399es.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        q50VarMo10107c.mo9038i(ww3Var, 0, C1284cs.INSTANCE, c1399es.f4546a);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
