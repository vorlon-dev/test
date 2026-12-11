package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class rx0 implements lb1 {
    public static final rx0 INSTANCE;
    private static final ww3 descriptor;

    static {
        rx0 rx0Var = new rx0();
        INSTANCE = rx0Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.body.FeedbackBody", rx0Var, 4);
        yd3Var.m11591j("context", false);
        yd3Var.m11591j("feedbackTokens", false);
        yd3Var.m11591j("isFeedbackTokenUnencrypted", true);
        yd3Var.m11591j("shouldMerge", true);
        descriptor = yd3Var;
    }

    private rx0() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.lb1
    public final r42[] childSerializers() {
        w52[] w52VarArr = sx0.f15737e;
        C0489bq c0489bq = C0489bq.f1675a;
        return new r42[]{a80.INSTANCE, w52VarArr[1].getValue(), c0489bq, c0489bq};
    }

    @Override // p000.r42
    public final sx0 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        w52[] w52VarArr = sx0.f15737e;
        boolean z = true;
        int i = 0;
        boolean zMo3011B = false;
        boolean zMo3011B2 = false;
        n80 n80Var = null;
        List list = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else if (iMo6241v == 0) {
                n80Var = (n80) p50VarMo3016c.mo3035x(ww3Var, 0, a80.INSTANCE, n80Var);
                i |= 1;
            } else if (iMo6241v == 1) {
                list = (List) p50VarMo3016c.mo3035x(ww3Var, 1, (r42) w52VarArr[1].getValue(), list);
                i |= 2;
            } else if (iMo6241v == 2) {
                zMo3011B = p50VarMo3016c.mo3011B(ww3Var, 2);
                i |= 4;
            } else {
                if (iMo6241v != 3) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                zMo3011B2 = p50VarMo3016c.mo3011B(ww3Var, 3);
                i |= 8;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new sx0(i, n80Var, list, zMo3011B, zMo3011B2);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, sx0 sx0Var) {
        tr0Var.getClass();
        sx0Var.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        w52[] w52VarArr = sx0.f15737e;
        a80 a80Var = a80.INSTANCE;
        n80 n80Var = sx0Var.f15738a;
        boolean z = sx0Var.f15741d;
        boolean z2 = sx0Var.f15740c;
        y64 y64Var = (y64) q50VarMo10107c;
        y64Var.m11501y(ww3Var, 0, a80Var, n80Var);
        y64Var.m11501y(ww3Var, 1, (r42) w52VarArr[1].getValue(), sx0Var.f15739b);
        if (y64Var.mo9037d(ww3Var) || z2) {
            y64Var.m11495s(ww3Var, 2, z2);
        }
        if (y64Var.mo9037d(ww3Var) || z) {
            y64Var.m11495s(ww3Var, 3, z);
        }
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
