package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class uc1 implements lb1 {
    public static final uc1 INSTANCE;
    private static final ww3 descriptor;

    static {
        uc1 uc1Var = new uc1();
        INSTANCE = uc1Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.response.GetTranscriptResponse.Action.UpdateEngagementPanelAction.Content.TranscriptRenderer.Body.TranscriptBodyRenderer.CueGroup.TranscriptCueGroupRenderer.Cue.TranscriptCueRenderer", uc1Var, 3);
        yd3Var.m11591j("cue", false);
        yd3Var.m11591j("startOffsetMs", false);
        yd3Var.m11591j("durationMs", false);
        descriptor = yd3Var;
    }

    private uc1() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        ve2 ve2Var = ve2.f17627a;
        return new r42[]{vc1.INSTANCE, ve2Var, ve2Var};
    }

    @Override // p000.r42
    public final xc1 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        int i = 0;
        wc1 wc1Var = null;
        long jMo3029q = 0;
        long jMo3029q2 = 0;
        boolean z = true;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else if (iMo6241v == 0) {
                wc1Var = (wc1) p50VarMo3016c.mo3035x(ww3Var, 0, vc1.INSTANCE, wc1Var);
                i |= 1;
            } else if (iMo6241v == 1) {
                jMo3029q = p50VarMo3016c.mo3029q(ww3Var, 1);
                i |= 2;
            } else {
                if (iMo6241v != 2) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                jMo3029q2 = p50VarMo3016c.mo3029q(ww3Var, 2);
                i |= 4;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new xc1(i, wc1Var, jMo3029q, jMo3029q2);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, xc1 xc1Var) {
        tr0Var.getClass();
        xc1Var.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        y64 y64Var = (y64) q50VarMo10107c;
        y64Var.m11501y(ww3Var, 0, vc1.INSTANCE, xc1Var.f18887a);
        y64Var.m11500x(ww3Var, 1, xc1Var.f18888b);
        y64Var.m11500x(ww3Var, 2, xc1Var.f18889c);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
