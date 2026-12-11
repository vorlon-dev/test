package p000;

import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class fc3 implements lb1 {
    public static final fc3 INSTANCE;
    private static final ww3 descriptor;

    static {
        fc3 fc3Var = new fc3();
        INSTANCE = fc3Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.body.PlayerBody", fc3Var, 7);
        yd3Var.m11591j("context", false);
        yd3Var.m11591j("videoId", false);
        yd3Var.m11591j("playlistId", false);
        yd3Var.m11591j("playbackContext", true);
        yd3Var.m11591j("serviceIntegrityDimensions", true);
        yd3Var.m11591j("contentCheckOk", true);
        yd3Var.m11591j("racyCheckOk", true);
        descriptor = yd3Var;
    }

    private fc3() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        e74 e74Var = e74.f4140a;
        r42 r42VarM6900b = BuiltinSerializersKt.m6900b(e74Var);
        r42 r42VarM6900b2 = BuiltinSerializersKt.m6900b(gc3.INSTANCE);
        r42 r42VarM6900b3 = BuiltinSerializersKt.m6900b(kc3.INSTANCE);
        C0489bq c0489bq = C0489bq.f1675a;
        return new r42[]{a80.INSTANCE, e74Var, r42VarM6900b, r42VarM6900b2, r42VarM6900b3, c0489bq, c0489bq};
    }

    @Override // p000.r42
    public final mc3 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        boolean z = true;
        int i = 0;
        boolean zMo3011B = false;
        boolean zMo3011B2 = false;
        n80 n80Var = null;
        String strMo3021i = null;
        String str = null;
        jc3 jc3Var = null;
        lc3 lc3Var = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            switch (iMo6241v) {
                case -1:
                    z = false;
                    break;
                case 0:
                    n80Var = (n80) p50VarMo3016c.mo3035x(ww3Var, 0, a80.INSTANCE, n80Var);
                    i |= 1;
                    break;
                case 1:
                    strMo3021i = p50VarMo3016c.mo3021i(ww3Var, 1);
                    i |= 2;
                    break;
                case 2:
                    str = (String) p50VarMo3016c.mo3026n(ww3Var, 2, e74.f4140a, str);
                    i |= 4;
                    break;
                case 3:
                    jc3Var = (jc3) p50VarMo3016c.mo3026n(ww3Var, 3, gc3.INSTANCE, jc3Var);
                    i |= 8;
                    break;
                case 4:
                    lc3Var = (lc3) p50VarMo3016c.mo3026n(ww3Var, 4, kc3.INSTANCE, lc3Var);
                    i |= 16;
                    break;
                case 5:
                    zMo3011B = p50VarMo3016c.mo3011B(ww3Var, 5);
                    i |= 32;
                    break;
                case 6:
                    zMo3011B2 = p50VarMo3016c.mo3011B(ww3Var, 6);
                    i |= 64;
                    break;
                default:
                    C0522cg.m1946f(iMo6241v);
                    return null;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new mc3(i, n80Var, strMo3021i, str, jc3Var, lc3Var, zMo3011B, zMo3011B2);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, mc3 mc3Var) {
        tr0Var.getClass();
        mc3Var.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        a80 a80Var = a80.INSTANCE;
        n80 n80Var = mc3Var.f10483a;
        boolean z = mc3Var.f10489g;
        boolean z2 = mc3Var.f10488f;
        lc3 lc3Var = mc3Var.f10487e;
        jc3 jc3Var = mc3Var.f10486d;
        y64 y64Var = (y64) q50VarMo10107c;
        y64Var.m11501y(ww3Var, 0, a80Var, n80Var);
        y64Var.m11502z(ww3Var, 1, mc3Var.f10484b);
        y64Var.mo9038i(ww3Var, 2, e74.f4140a, mc3Var.f10485c);
        if (y64Var.mo9037d(ww3Var) || jc3Var != null) {
            y64Var.mo9038i(ww3Var, 3, gc3.INSTANCE, jc3Var);
        }
        if (y64Var.mo9037d(ww3Var) || lc3Var != null) {
            y64Var.mo9038i(ww3Var, 4, kc3.INSTANCE, lc3Var);
        }
        if (y64Var.mo9037d(ww3Var) || !z2) {
            y64Var.m11495s(ww3Var, 5, z2);
        }
        if (y64Var.mo9037d(ww3Var) || !z) {
            y64Var.m11495s(ww3Var, 6, z);
        }
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
