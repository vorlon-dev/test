package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class yp0 implements lb1 {
    public static final yp0 INSTANCE;
    private static final ww3 descriptor;

    static {
        yp0 yp0Var = new yp0();
        INSTANCE = yp0Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.body.EditPlaylistBody", yp0Var, 3);
        yd3Var.m11591j("context", false);
        yd3Var.m11591j("playlistId", false);
        yd3Var.m11591j("actions", false);
        descriptor = yd3Var;
    }

    private yp0() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.lb1
    public final r42[] childSerializers() {
        return new r42[]{a80.INSTANCE, e74.f4140a, zp0.f20670d[2].getValue()};
    }

    @Override // p000.r42
    public final zp0 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        w52[] w52VarArr = zp0.f20670d;
        boolean z = true;
        int i = 0;
        n80 n80Var = null;
        String strMo3021i = null;
        List list = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else if (iMo6241v == 0) {
                n80Var = (n80) p50VarMo3016c.mo3035x(ww3Var, 0, a80.INSTANCE, n80Var);
                i |= 1;
            } else if (iMo6241v == 1) {
                strMo3021i = p50VarMo3016c.mo3021i(ww3Var, 1);
                i |= 2;
            } else {
                if (iMo6241v != 2) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                list = (List) p50VarMo3016c.mo3035x(ww3Var, 2, (r42) w52VarArr[2].getValue(), list);
                i |= 4;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new zp0(i, n80Var, strMo3021i, list);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, zp0 zp0Var) {
        tr0Var.getClass();
        zp0Var.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        w52[] w52VarArr = zp0.f20670d;
        y64 y64Var = (y64) q50VarMo10107c;
        y64Var.m11501y(ww3Var, 0, a80.INSTANCE, zp0Var.f20671a);
        y64Var.m11502z(ww3Var, 1, zp0Var.f20672b);
        y64Var.m11501y(ww3Var, 2, (r42) w52VarArr[2].getValue(), zp0Var.f20673c);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
