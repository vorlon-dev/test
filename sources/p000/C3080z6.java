package p000;

/* JADX INFO: renamed from: z6 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C3080z6 implements lb1 {
    public static final C3080z6 INSTANCE;
    private static final ww3 descriptor;

    static {
        C3080z6 c3080z6 = new C3080z6();
        INSTANCE = c3080z6;
        yd3 yd3Var = new yd3("com.music.innertube.models.response.AddItemYouTubePlaylistResponse.PlaylistEditResult", c3080z6, 1);
        yd3Var.m11591j("playlistEditVideoAddedResultData", false);
        descriptor = yd3Var;
    }

    private C3080z6() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        return new r42[]{C0013a7.INSTANCE};
    }

    @Override // p000.r42
    public final C0511c7 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        boolean z = true;
        int i = 0;
        C0461b7 c0461b7 = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else {
                if (iMo6241v != 0) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                c0461b7 = (C0461b7) p50VarMo3016c.mo3035x(ww3Var, 0, C0013a7.INSTANCE, c0461b7);
                i = 1;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new C0511c7(i, c0461b7);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, C0511c7 c0511c7) {
        tr0Var.getClass();
        c0511c7.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        ((y64) q50VarMo10107c).m11501y(ww3Var, 0, C0013a7.INSTANCE, c0511c7.f2075a);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
