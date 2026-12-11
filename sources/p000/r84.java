package p000;

import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class r84 implements lb1 {
    public static final r84 INSTANCE;
    private static final ww3 descriptor;

    static {
        r84 r84Var = new r84();
        INSTANCE = r84Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.SubscriptionButton.SubscribeButtonRenderer", r84Var, 4);
        yd3Var.m11591j("subscribed", false);
        yd3Var.m11591j("channelId", false);
        yd3Var.m11591j("longSubscriberCountText", true);
        yd3Var.m11591j("shortSubscriberCountText", true);
        descriptor = yd3Var;
    }

    private r84() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        vr3 vr3Var = vr3.INSTANCE;
        return new r42[]{C0489bq.f1675a, e74.f4140a, BuiltinSerializersKt.m6900b(vr3Var), BuiltinSerializersKt.m6900b(vr3Var)};
    }

    @Override // p000.r42
    public final s84 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        boolean z = true;
        int i = 0;
        boolean zMo3011B = false;
        String strMo3021i = null;
        wr3 wr3Var = null;
        wr3 wr3Var2 = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else if (iMo6241v == 0) {
                zMo3011B = p50VarMo3016c.mo3011B(ww3Var, 0);
                i |= 1;
            } else if (iMo6241v == 1) {
                strMo3021i = p50VarMo3016c.mo3021i(ww3Var, 1);
                i |= 2;
            } else if (iMo6241v == 2) {
                wr3Var = (wr3) p50VarMo3016c.mo3026n(ww3Var, 2, vr3.INSTANCE, wr3Var);
                i |= 4;
            } else {
                if (iMo6241v != 3) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                wr3Var2 = (wr3) p50VarMo3016c.mo3026n(ww3Var, 3, vr3.INSTANCE, wr3Var2);
                i |= 8;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new s84(i, zMo3011B, strMo3021i, wr3Var, wr3Var2);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, s84 s84Var) {
        tr0Var.getClass();
        s84Var.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        boolean z = s84Var.f15244a;
        wr3 wr3Var = s84Var.f15247d;
        wr3 wr3Var2 = s84Var.f15246c;
        y64 y64Var = (y64) q50VarMo10107c;
        y64Var.m11495s(ww3Var, 0, z);
        y64Var.m11502z(ww3Var, 1, s84Var.f15245b);
        if (y64Var.mo9037d(ww3Var) || wr3Var2 != null) {
            y64Var.mo9038i(ww3Var, 2, vr3.INSTANCE, wr3Var2);
        }
        if (y64Var.mo9037d(ww3Var) || wr3Var != null) {
            y64Var.mo9038i(ww3Var, 3, vr3.INSTANCE, wr3Var);
        }
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
