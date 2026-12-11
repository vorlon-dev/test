package p000;

import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class zu3 implements lb1 {
    public static final zu3 INSTANCE;
    private static final ww3 descriptor;

    static {
        zu3 zu3Var = new zu3();
        INSTANCE = zu3Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.SearchSuggestionsSectionRenderer.Content", zu3Var, 2);
        yd3Var.m11591j("searchSuggestionRenderer", false);
        yd3Var.m11591j("musicResponsiveListItemRenderer", false);
        descriptor = yd3Var;
    }

    private zu3() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        return new r42[]{BuiltinSerializersKt.m6900b(av3.INSTANCE), BuiltinSerializersKt.m6900b(zp2.INSTANCE)};
    }

    @Override // p000.r42
    public final cv3 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        boolean z = true;
        int i = 0;
        bv3 bv3Var = null;
        oq2 oq2Var = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else if (iMo6241v == 0) {
                bv3Var = (bv3) p50VarMo3016c.mo3026n(ww3Var, 0, av3.INSTANCE, bv3Var);
                i |= 1;
            } else {
                if (iMo6241v != 1) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                oq2Var = (oq2) p50VarMo3016c.mo3026n(ww3Var, 1, zp2.INSTANCE, oq2Var);
                i |= 2;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new cv3(i, bv3Var, oq2Var);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, cv3 cv3Var) {
        tr0Var.getClass();
        cv3Var.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        q50VarMo10107c.mo9038i(ww3Var, 0, av3.INSTANCE, cv3Var.f3270a);
        q50VarMo10107c.mo9038i(ww3Var, 1, zp2.INSTANCE, cv3Var.f3271b);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
