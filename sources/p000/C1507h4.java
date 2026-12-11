package p000;

/* JADX INFO: renamed from: h4 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C1507h4 implements lb1 {
    public static final C1507h4 INSTANCE;
    private static final ww3 descriptor;

    static {
        C1507h4 c1507h4 = new C1507h4();
        INSTANCE = c1507h4;
        yd3 yd3Var = new yd3("com.music.innertube.models.body.Action.RemoveCustomThumbnailAction.DeletedCustomThumbnail", c1507h4, 2);
        yd3Var.m11591j("name", true);
        yd3Var.m11591j("type", true);
        descriptor = yd3Var;
    }

    private C1507h4() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        e74 e74Var = e74.f4140a;
        return new r42[]{e74Var, e74Var};
    }

    @Override // p000.r42
    public final C1556i4 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        boolean z = true;
        int i = 0;
        String strMo3021i = null;
        String strMo3021i2 = null;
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
                strMo3021i2 = p50VarMo3016c.mo3021i(ww3Var, 1);
                i |= 2;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new C1556i4(i, strMo3021i, strMo3021i2);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, C1556i4 c1556i4) {
        tr0Var.getClass();
        c1556i4.getClass();
        String str = c1556i4.f6950b;
        String str2 = c1556i4.f6949a;
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        if (q50VarMo10107c.mo9037d(ww3Var) || !nz1.m7903b(str2, "studio_square_thumbnail")) {
            ((y64) q50VarMo10107c).m11502z(ww3Var, 0, str2);
        }
        if (q50VarMo10107c.mo9037d(ww3Var) || !nz1.m7903b(str, "PLAYLIST_IMAGE_TYPE_CUSTOM_THUMBNAIL")) {
            ((y64) q50VarMo10107c).m11502z(ww3Var, 1, str);
        }
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
