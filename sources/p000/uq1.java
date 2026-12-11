package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class uq1 implements lb1 {
    public static final uq1 INSTANCE;
    private static final ww3 descriptor;

    static {
        uq1 uq1Var = new uq1();
        INSTANCE = uq1Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.response.ImageUploadResponse", uq1Var, 1);
        yd3Var.m11591j("encryptedBlobId", false);
        descriptor = yd3Var;
    }

    private uq1() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        return new r42[]{e74.f4140a};
    }

    @Override // p000.r42
    public final vq1 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        boolean z = true;
        int i = 0;
        String strMo3021i = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else {
                if (iMo6241v != 0) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                strMo3021i = p50VarMo3016c.mo3021i(ww3Var, 0);
                i = 1;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new vq1(i, strMo3021i);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, vq1 vq1Var) {
        tr0Var.getClass();
        vq1Var.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        ((y64) q50VarMo10107c).m11502z(ww3Var, 0, vq1Var.f17818a);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
