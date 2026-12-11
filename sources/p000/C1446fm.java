package p000;

/* JADX INFO: renamed from: fm */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C1446fm implements lb1 {
    public static final C1446fm INSTANCE;
    private static final ww3 descriptor;

    static {
        C1446fm c1446fm = new C1446fm();
        INSTANCE = c1446fm;
        yd3 yd3Var = new yd3("com.music.innertube.models.AutomixPreviewVideoRenderer", c1446fm, 1);
        yd3Var.m11591j("content", false);
        descriptor = yd3Var;
    }

    private C1446fm() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        return new r42[]{C1488gm.INSTANCE};
    }

    @Override // p000.r42
    public final C2420km deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        boolean z = true;
        int i = 0;
        C2371jm c2371jm = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else {
                if (iMo6241v != 0) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                c2371jm = (C2371jm) p50VarMo3016c.mo3035x(ww3Var, 0, C1488gm.INSTANCE, c2371jm);
                i = 1;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new C2420km(i, c2371jm);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, C2420km c2420km) {
        tr0Var.getClass();
        c2420km.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        ((y64) q50VarMo10107c).m11501y(ww3Var, 0, C1488gm.INSTANCE, c2420km.f9340a);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
