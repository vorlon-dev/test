package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ko2 implements lb1 {
    public static final ko2 INSTANCE;
    private static final ww3 descriptor;

    static {
        ko2 ko2Var = new ko2();
        INSTANCE = ko2Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.MusicCarouselShelfRenderer.Header", ko2Var, 1);
        yd3Var.m11591j("musicCarouselShelfBasicHeaderRenderer", false);
        descriptor = yd3Var;
    }

    private ko2() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        return new r42[]{lo2.INSTANCE};
    }

    @Override // p000.r42
    public final no2 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        boolean z = true;
        int i = 0;
        mo2 mo2Var = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else {
                if (iMo6241v != 0) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                mo2Var = (mo2) p50VarMo3016c.mo3035x(ww3Var, 0, lo2.INSTANCE, mo2Var);
                i = 1;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new no2(i, mo2Var);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, no2 no2Var) {
        tr0Var.getClass();
        no2Var.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        ((y64) q50VarMo10107c).m11501y(ww3Var, 0, lo2.INSTANCE, no2Var.f11287a);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
