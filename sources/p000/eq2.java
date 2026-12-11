package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class eq2 implements lb1 {
    public static final eq2 INSTANCE;
    private static final ww3 descriptor;

    static {
        eq2 eq2Var = new eq2();
        INSTANCE = eq2Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.MusicResponsiveListItemRenderer.Overlay", eq2Var, 1);
        yd3Var.m11591j("musicItemThumbnailOverlayRenderer", false);
        descriptor = yd3Var;
    }

    private eq2() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        return new r42[]{fq2.INSTANCE};
    }

    @Override // p000.r42
    public final lq2 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        boolean z = true;
        int i = 0;
        kq2 kq2Var = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else {
                if (iMo6241v != 0) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                kq2Var = (kq2) p50VarMo3016c.mo3035x(ww3Var, 0, fq2.INSTANCE, kq2Var);
                i = 1;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new lq2(i, kq2Var);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, lq2 lq2Var) {
        tr0Var.getClass();
        lq2Var.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        ((y64) q50VarMo10107c).m11501y(ww3Var, 0, fq2.INSTANCE, lq2Var.f10136a);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
