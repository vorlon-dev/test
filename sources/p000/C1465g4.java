package p000;

/* JADX INFO: renamed from: g4 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C1465g4 implements lb1 {
    public static final C1465g4 INSTANCE;
    private static final ww3 descriptor;

    static {
        C1465g4 c1465g4 = new C1465g4();
        INSTANCE = c1465g4;
        yd3 yd3Var = new yd3("com.music.innertube.models.body.Action.RemoveCustomThumbnailAction", c1465g4, 2);
        yd3Var.m11591j("action", true);
        yd3Var.m11591j("deletedCustomThumbnail", true);
        descriptor = yd3Var;
    }

    private C1465g4() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        return new r42[]{e74.f4140a, C1507h4.INSTANCE};
    }

    @Override // p000.r42
    public final C2352j4 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        boolean z = true;
        int i = 0;
        String strMo3021i = null;
        C1556i4 c1556i4 = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else if (iMo6241v == 0) {
                strMo3021i = p50VarMo3016c.mo3021i(ww3Var, 0);
                i |= 1;
            } else {
                if (iMo6241v != 1) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                c1556i4 = (C1556i4) p50VarMo3016c.mo3035x(ww3Var, 1, C1507h4.INSTANCE, c1556i4);
                i |= 2;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new C2352j4(i, strMo3021i, c1556i4);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, C2352j4 c2352j4) {
        tr0Var.getClass();
        c2352j4.getClass();
        C1556i4 c1556i4 = c2352j4.f8148c;
        String str = c2352j4.f8147b;
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        if (q50VarMo10107c.mo9037d(ww3Var) || !nz1.m7903b(str, "ACTION_REMOVE_CUSTOM_THUMBNAIL")) {
            ((y64) q50VarMo10107c).m11502z(ww3Var, 0, str);
        }
        if (q50VarMo10107c.mo9037d(ww3Var) || !nz1.m7903b(c1556i4, new C1556i4())) {
            ((y64) q50VarMo10107c).m11501y(ww3Var, 1, C1507h4.INSTANCE, c1556i4);
        }
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
