package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class aq2 implements lb1 {
    public static final aq2 INSTANCE;
    private static final ww3 descriptor;

    static {
        aq2 aq2Var = new aq2();
        INSTANCE = aq2Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.MusicResponsiveListItemRenderer.FlexColumn", aq2Var, 1);
        yd3Var.m11591j("musicResponsiveListItemFlexColumnRenderer", false);
        yd3Var.m11592k(new u80(new String[]{"musicResponsiveListItemFixedColumnRenderer"}, 1));
        descriptor = yd3Var;
    }

    private aq2() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        return new r42[]{bq2.INSTANCE};
    }

    @Override // p000.r42
    public final dq2 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        boolean z = true;
        int i = 0;
        cq2 cq2Var = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else {
                if (iMo6241v != 0) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                cq2Var = (cq2) p50VarMo3016c.mo3035x(ww3Var, 0, bq2.INSTANCE, cq2Var);
                i = 1;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new dq2(i, cq2Var);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, dq2 dq2Var) {
        tr0Var.getClass();
        dq2Var.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        ((y64) q50VarMo10107c).m11501y(ww3Var, 0, bq2.INSTANCE, dq2Var.f3862a);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
