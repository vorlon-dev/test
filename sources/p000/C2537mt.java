package p000;

/* JADX INFO: renamed from: mt */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2537mt implements lb1 {
    public static final C2537mt INSTANCE;
    private static final ww3 descriptor;

    static {
        C2537mt c2537mt = new C2537mt();
        INSTANCE = c2537mt;
        yd3 yd3Var = new yd3("com.music.innertube.models.Button", c2537mt, 1);
        yd3Var.m11591j("buttonRenderer", false);
        descriptor = yd3Var;
    }

    private C2537mt() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        return new r42[]{C2576nt.INSTANCE};
    }

    @Override // p000.r42
    public final C2672pt deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        boolean z = true;
        int i = 0;
        C2627ot c2627ot = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else {
                if (iMo6241v != 0) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                c2627ot = (C2627ot) p50VarMo3016c.mo3035x(ww3Var, 0, C2576nt.INSTANCE, c2627ot);
                i = 1;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new C2672pt(i, c2627ot);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, C2672pt c2672pt) {
        tr0Var.getClass();
        c2672pt.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        ((y64) q50VarMo10107c).m11501y(ww3Var, 0, C2576nt.INSTANCE, c2672pt.f13659a);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
