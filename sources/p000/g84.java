package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class g84 implements lb1 {
    public static final g84 INSTANCE;
    private static final ww3 descriptor;

    static {
        g84 g84Var = new g84();
        INSTANCE = g84Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.body.SubscribeBody", g84Var, 2);
        yd3Var.m11591j("channelIds", false);
        yd3Var.m11591j("context", false);
        descriptor = yd3Var;
    }

    private g84() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.lb1
    public final r42[] childSerializers() {
        return new r42[]{h84.f6416c[0].getValue(), a80.INSTANCE};
    }

    @Override // p000.r42
    public final h84 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        w52[] w52VarArr = h84.f6416c;
        boolean z = true;
        int i = 0;
        List list = null;
        n80 n80Var = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else if (iMo6241v == 0) {
                list = (List) p50VarMo3016c.mo3035x(ww3Var, 0, (r42) w52VarArr[0].getValue(), list);
                i |= 1;
            } else {
                if (iMo6241v != 1) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                n80Var = (n80) p50VarMo3016c.mo3035x(ww3Var, 1, a80.INSTANCE, n80Var);
                i |= 2;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new h84(i, list, n80Var);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, h84 h84Var) {
        tr0Var.getClass();
        h84Var.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        y64 y64Var = (y64) q50VarMo10107c;
        y64Var.m11501y(ww3Var, 0, (r42) h84.f6416c[0].getValue(), h84Var.f6417a);
        y64Var.m11501y(ww3Var, 1, a80.INSTANCE, h84Var.f6418b);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
