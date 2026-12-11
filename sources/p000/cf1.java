package p000;

import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class cf1 implements lb1 {
    public static final cf1 INSTANCE;
    private static final ww3 descriptor;

    static {
        cf1 cf1Var = new cf1();
        INSTANCE = cf1Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.GridRenderer.Item", cf1Var, 2);
        yd3Var.m11591j("musicNavigationButtonRenderer", false);
        yd3Var.m11591j("musicTwoRowItemRenderer", false);
        descriptor = yd3Var;
    }

    private cf1() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        return new r42[]{BuiltinSerializersKt.m6900b(bp2.INSTANCE), BuiltinSerializersKt.m6900b(tq2.INSTANCE)};
    }

    @Override // p000.r42
    public final df1 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        boolean z = true;
        int i = 0;
        gp2 gp2Var = null;
        uq2 uq2Var = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else if (iMo6241v == 0) {
                gp2Var = (gp2) p50VarMo3016c.mo3026n(ww3Var, 0, bp2.INSTANCE, gp2Var);
                i |= 1;
            } else {
                if (iMo6241v != 1) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                uq2Var = (uq2) p50VarMo3016c.mo3026n(ww3Var, 1, tq2.INSTANCE, uq2Var);
                i |= 2;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new df1(i, gp2Var, uq2Var);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, df1 df1Var) {
        tr0Var.getClass();
        df1Var.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        q50VarMo10107c.mo9038i(ww3Var, 0, bp2.INSTANCE, df1Var.f3634a);
        q50VarMo10107c.mo9038i(ww3Var, 1, tq2.INSTANCE, df1Var.f3635b);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
