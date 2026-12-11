package p000;

/* JADX INFO: renamed from: p4 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2642p4 implements lb1 {
    public static final C2642p4 INSTANCE;
    private static final ww3 descriptor;

    static {
        C2642p4 c2642p4 = new C2642p4();
        INSTANCE = c2642p4;
        yd3 yd3Var = new yd3("com.music.innertube.models.body.Action.SetCustomThumbnailAction.AddedCustomThumbnail", c2642p4, 2);
        yd3Var.m11591j("imageKey", true);
        yd3Var.m11591j("playlistScottyEncryptedBlobId", false);
        descriptor = yd3Var;
    }

    private C2642p4() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        return new r42[]{C2689q4.INSTANCE, e74.f4140a};
    }

    @Override // p000.r42
    public final C2777s4 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        boolean z = true;
        int i = 0;
        C2729r4 c2729r4 = null;
        String strMo3021i = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else if (iMo6241v == 0) {
                c2729r4 = (C2729r4) p50VarMo3016c.mo3035x(ww3Var, 0, C2689q4.INSTANCE, c2729r4);
                i |= 1;
            } else {
                if (iMo6241v != 1) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                strMo3021i = p50VarMo3016c.mo3021i(ww3Var, 1);
                i |= 2;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new C2777s4(i, c2729r4, strMo3021i);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, C2777s4 c2777s4) {
        tr0Var.getClass();
        c2777s4.getClass();
        C2729r4 c2729r4 = c2777s4.f15178a;
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        if (q50VarMo10107c.mo9037d(ww3Var) || !nz1.m7903b(c2729r4, new C2729r4())) {
            ((y64) q50VarMo10107c).m11501y(ww3Var, 0, C2689q4.INSTANCE, c2729r4);
        }
        ((y64) q50VarMo10107c).m11502z(ww3Var, 1, c2777s4.f15179b);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
