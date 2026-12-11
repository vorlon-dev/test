package p000;

import java.util.List;

/* JADX INFO: renamed from: y6 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C3035y6 implements lb1 {
    public static final C3035y6 INSTANCE;
    private static final ww3 descriptor;

    static {
        C3035y6 c3035y6 = new C3035y6();
        INSTANCE = c3035y6;
        yd3 yd3Var = new yd3("com.music.innertube.models.response.AddItemYouTubePlaylistResponse", c3035y6, 2);
        yd3Var.m11591j("status", false);
        yd3Var.m11591j("playlistEditResults", false);
        descriptor = yd3Var;
    }

    private C3035y6() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.lb1
    public final r42[] childSerializers() {
        return new r42[]{e74.f4140a, C1303d7.f3487c[1].getValue()};
    }

    @Override // p000.r42
    public final C1303d7 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        w52[] w52VarArr = C1303d7.f3487c;
        boolean z = true;
        int i = 0;
        String strMo3021i = null;
        List list = null;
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
                list = (List) p50VarMo3016c.mo3035x(ww3Var, 1, (r42) w52VarArr[1].getValue(), list);
                i |= 2;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new C1303d7(strMo3021i, i, list);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, C1303d7 c1303d7) {
        tr0Var.getClass();
        c1303d7.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        w52[] w52VarArr = C1303d7.f3487c;
        y64 y64Var = (y64) q50VarMo10107c;
        y64Var.m11502z(ww3Var, 0, c1303d7.f3488a);
        y64Var.m11501y(ww3Var, 1, (r42) w52VarArr[1].getValue(), c1303d7.f3489b);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
