package p000;

/* JADX INFO: renamed from: ln */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2477ln implements lb1 {
    public static final C2477ln INSTANCE;
    private static final ww3 descriptor;

    static {
        C2477ln c2477ln = new C2477ln();
        INSTANCE = c2477ln;
        yd3 yd3Var = new yd3("com.music.innertube.models.Badges.MusicInlineBadgeRenderer", c2477ln, 1);
        yd3Var.m11591j("icon", false);
        descriptor = yd3Var;
    }

    private C2477ln() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        return new r42[]{cq1.INSTANCE};
    }

    @Override // p000.r42
    public final C2530mn deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        boolean z = true;
        int i = 0;
        dq1 dq1Var = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else {
                if (iMo6241v != 0) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                dq1Var = (dq1) p50VarMo3016c.mo3035x(ww3Var, 0, cq1.INSTANCE, dq1Var);
                i = 1;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new C2530mn(i, dq1Var);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, C2530mn c2530mn) {
        tr0Var.getClass();
        c2530mn.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        ((y64) q50VarMo10107c).m11501y(ww3Var, 0, cq1.INSTANCE, c2530mn.f10701a);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
