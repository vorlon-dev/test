package p000;

/* JADX INFO: renamed from: o4 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2590o4 implements lb1 {
    public static final C2590o4 INSTANCE;
    private static final ww3 descriptor;

    static {
        C2590o4 c2590o4 = new C2590o4();
        INSTANCE = c2590o4;
        yd3 yd3Var = new yd3("com.music.innertube.models.body.Action.SetCustomThumbnailAction", c2590o4, 2);
        yd3Var.m11591j("action", true);
        yd3Var.m11591j("addedCustomThumbnail", false);
        descriptor = yd3Var;
    }

    private C2590o4() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        return new r42[]{e74.f4140a, C2642p4.INSTANCE};
    }

    @Override // p000.r42
    public final C2821t4 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        boolean z = true;
        int i = 0;
        String strMo3021i = null;
        C2777s4 c2777s4 = null;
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
                c2777s4 = (C2777s4) p50VarMo3016c.mo3035x(ww3Var, 1, C2642p4.INSTANCE, c2777s4);
                i |= 2;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new C2821t4(i, strMo3021i, c2777s4);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, C2821t4 c2821t4) {
        tr0Var.getClass();
        c2821t4.getClass();
        String str = c2821t4.f15844b;
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        if (q50VarMo10107c.mo9037d(ww3Var) || !nz1.m7903b(str, "ACTION_SET_CUSTOM_THUMBNAIL")) {
            ((y64) q50VarMo10107c).m11502z(ww3Var, 0, str);
        }
        ((y64) q50VarMo10107c).m11501y(ww3Var, 1, C2642p4.INSTANCE, c2821t4.f15845c);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
