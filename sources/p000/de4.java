package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class de4 implements lb1 {
    public static final de4 INSTANCE;
    private static final ww3 descriptor;

    static {
        de4 de4Var = new de4();
        INSTANCE = de4Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.ThumbnailRenderer.MusicAnimatedThumbnailRenderer", de4Var, 2);
        yd3Var.m11591j("animatedThumbnail", false);
        yd3Var.m11591j("backupRenderer", false);
        descriptor = yd3Var;
    }

    private de4() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        return new r42[]{ie4.INSTANCE, fe4.INSTANCE};
    }

    @Override // p000.r42
    public final ee4 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        boolean z = true;
        int i = 0;
        je4 je4Var = null;
        ge4 ge4Var = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else if (iMo6241v == 0) {
                je4Var = (je4) p50VarMo3016c.mo3035x(ww3Var, 0, ie4.INSTANCE, je4Var);
                i |= 1;
            } else {
                if (iMo6241v != 1) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                ge4Var = (ge4) p50VarMo3016c.mo3035x(ww3Var, 1, fe4.INSTANCE, ge4Var);
                i |= 2;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new ee4(i, je4Var, ge4Var);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, ee4 ee4Var) {
        tr0Var.getClass();
        ee4Var.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        y64 y64Var = (y64) q50VarMo10107c;
        y64Var.m11501y(ww3Var, 0, ie4.INSTANCE, ee4Var.f4280a);
        y64Var.m11501y(ww3Var, 1, fe4.INSTANCE, ee4Var.f4281b);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
