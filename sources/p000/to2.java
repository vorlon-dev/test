package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class to2 implements lb1 {
    public static final to2 INSTANCE;
    private static final ww3 descriptor;

    static {
        to2 to2Var = new to2();
        INSTANCE = to2Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.MusicEditablePlaylistDetailHeaderRenderer", to2Var, 2);
        yd3Var.m11591j("header", false);
        yd3Var.m11591j("editHeader", false);
        descriptor = yd3Var;
    }

    private to2() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        return new r42[]{wo2.INSTANCE, uo2.INSTANCE};
    }

    @Override // p000.r42
    public final yo2 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        boolean z = true;
        int i = 0;
        xo2 xo2Var = null;
        vo2 vo2Var = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else if (iMo6241v == 0) {
                xo2Var = (xo2) p50VarMo3016c.mo3035x(ww3Var, 0, wo2.INSTANCE, xo2Var);
                i |= 1;
            } else {
                if (iMo6241v != 1) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                vo2Var = (vo2) p50VarMo3016c.mo3035x(ww3Var, 1, uo2.INSTANCE, vo2Var);
                i |= 2;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new yo2(i, xo2Var, vo2Var);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, yo2 yo2Var) {
        tr0Var.getClass();
        yo2Var.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        y64 y64Var = (y64) q50VarMo10107c;
        y64Var.m11501y(ww3Var, 0, wo2.INSTANCE, yo2Var.f19885a);
        y64Var.m11501y(ww3Var, 1, uo2.INSTANCE, yo2Var.f19886b);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
