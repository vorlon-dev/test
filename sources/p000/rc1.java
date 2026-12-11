package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class rc1 implements lb1 {
    public static final rc1 INSTANCE;
    private static final ww3 descriptor;

    static {
        rc1 rc1Var = new rc1();
        INSTANCE = rc1Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.response.GetTranscriptResponse.Action.UpdateEngagementPanelAction.Content.TranscriptRenderer.Body.TranscriptBodyRenderer.CueGroup", rc1Var, 1);
        yd3Var.m11591j("transcriptCueGroupRenderer", false);
        descriptor = yd3Var;
    }

    private rc1() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        return new r42[]{sc1.INSTANCE};
    }

    @Override // p000.r42
    public final ad1 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        boolean z = true;
        int i = 0;
        zc1 zc1Var = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else {
                if (iMo6241v != 0) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                zc1Var = (zc1) p50VarMo3016c.mo3035x(ww3Var, 0, sc1.INSTANCE, zc1Var);
                i = 1;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new ad1(i, zc1Var);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, ad1 ad1Var) {
        tr0Var.getClass();
        ad1Var.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        ((y64) q50VarMo10107c).m11501y(ww3Var, 0, sc1.INSTANCE, ad1Var.f211a);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
