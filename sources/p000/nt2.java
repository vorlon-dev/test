package p000;

import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class nt2 implements lb1 {
    public static final nt2 INSTANCE;
    private static final ww3 descriptor;

    static {
        nt2 nt2Var = new nt2();
        INSTANCE = nt2Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.response.NextResponse.EngagementPanel.EngagementPanelSectionListRenderer.Content", nt2Var, 1);
        yd3Var.m11591j("sectionListRenderer", true);
        descriptor = yd3Var;
    }

    private nt2() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        return new r42[]{BuiltinSerializersKt.m6900b(ot2.INSTANCE)};
    }

    @Override // p000.r42
    public final qt2 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        boolean z = true;
        int i = 0;
        pt2 pt2Var = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else {
                if (iMo6241v != 0) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                pt2Var = (pt2) p50VarMo3016c.mo3026n(ww3Var, 0, ot2.INSTANCE, pt2Var);
                i = 1;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new qt2(i, pt2Var);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, qt2 qt2Var) {
        tr0Var.getClass();
        qt2Var.getClass();
        pt2 pt2Var = qt2Var.f14380a;
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        if (q50VarMo10107c.mo9037d(ww3Var) || pt2Var != null) {
            q50VarMo10107c.mo9038i(ww3Var, 0, ot2.INSTANCE, pt2Var);
        }
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
