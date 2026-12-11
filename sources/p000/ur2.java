package p000;

import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ur2 implements lb1 {
    public static final ur2 INSTANCE;
    private static final ww3 descriptor;

    static {
        ur2 ur2Var = new ur2();
        INSTANCE = ur2Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.NavigationEndpoint", ur2Var, 9);
        yd3Var.m11591j("watchEndpoint", true);
        yd3Var.m11591j("watchPlaylistEndpoint", true);
        yd3Var.m11591j("browseEndpoint", true);
        yd3Var.m11591j("searchEndpoint", true);
        yd3Var.m11591j("queueAddEndpoint", true);
        yd3Var.m11591j("shareEntityEndpoint", true);
        yd3Var.m11591j("feedbackEndpoint", true);
        yd3Var.m11591j("urlEndpoint", true);
        yd3Var.m11591j("continuationCommand", true);
        descriptor = yd3Var;
    }

    private ur2() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        au4 au4Var = au4.INSTANCE;
        return new r42[]{BuiltinSerializersKt.m6900b(au4Var), BuiltinSerializersKt.m6900b(au4Var), BuiltinSerializersKt.m6900b(C2803sq.INSTANCE), BuiltinSerializersKt.m6900b(lu3.INSTANCE), BuiltinSerializersKt.m6900b(pj3.INSTANCE), BuiltinSerializersKt.m6900b(y04.INSTANCE), BuiltinSerializersKt.m6900b(tx0.INSTANCE), BuiltinSerializersKt.m6900b(hp4.INSTANCE), BuiltinSerializersKt.m6900b(vr2.INSTANCE)};
    }

    @Override // p000.r42
    public final xr2 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        xr2 xr2Var = null;
        boolean z = true;
        wr2 wr2Var = null;
        fu4 fu4Var = null;
        fu4 fu4Var2 = null;
        C3012xq c3012xq = null;
        mu3 mu3Var = null;
        sj3 sj3Var = null;
        z04 z04Var = null;
        ux0 ux0Var = null;
        ip4 ip4Var = null;
        int i = 0;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            switch (iMo6241v) {
                case -1:
                    z = false;
                    break;
                case 0:
                    fu4Var = (fu4) p50VarMo3016c.mo3026n(ww3Var, 0, au4.INSTANCE, fu4Var);
                    i |= 1;
                    break;
                case 1:
                    fu4Var2 = (fu4) p50VarMo3016c.mo3026n(ww3Var, 1, au4.INSTANCE, fu4Var2);
                    i |= 2;
                    break;
                case 2:
                    c3012xq = (C3012xq) p50VarMo3016c.mo3026n(ww3Var, 2, C2803sq.INSTANCE, c3012xq);
                    i |= 4;
                    break;
                case 3:
                    mu3Var = (mu3) p50VarMo3016c.mo3026n(ww3Var, 3, lu3.INSTANCE, mu3Var);
                    i |= 8;
                    break;
                case 4:
                    sj3Var = (sj3) p50VarMo3016c.mo3026n(ww3Var, 4, pj3.INSTANCE, sj3Var);
                    i |= 16;
                    break;
                case 5:
                    z04Var = (z04) p50VarMo3016c.mo3026n(ww3Var, 5, y04.INSTANCE, z04Var);
                    i |= 32;
                    break;
                case 6:
                    ux0Var = (ux0) p50VarMo3016c.mo3026n(ww3Var, 6, tx0.INSTANCE, ux0Var);
                    i |= 64;
                    break;
                case 7:
                    ip4Var = (ip4) p50VarMo3016c.mo3026n(ww3Var, 7, hp4.INSTANCE, ip4Var);
                    i |= 128;
                    break;
                case 8:
                    wr2Var = (wr2) p50VarMo3016c.mo3026n(ww3Var, 8, vr2.INSTANCE, wr2Var);
                    i |= 256;
                    break;
                default:
                    C0522cg.m1946f(iMo6241v);
                    return xr2Var;
            }
            xr2Var = null;
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new xr2(i, fu4Var, fu4Var2, c3012xq, mu3Var, sj3Var, z04Var, ux0Var, ip4Var, wr2Var);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, xr2 xr2Var) {
        tr0Var.getClass();
        xr2Var.getClass();
        wr2 wr2Var = xr2Var.f19143i;
        ip4 ip4Var = xr2Var.f19142h;
        ux0 ux0Var = xr2Var.f19141g;
        z04 z04Var = xr2Var.f19140f;
        sj3 sj3Var = xr2Var.f19139e;
        mu3 mu3Var = xr2Var.f19138d;
        C3012xq c3012xq = xr2Var.f19137c;
        fu4 fu4Var = xr2Var.f19136b;
        fu4 fu4Var2 = xr2Var.f19135a;
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        if (q50VarMo10107c.mo9037d(ww3Var) || fu4Var2 != null) {
            q50VarMo10107c.mo9038i(ww3Var, 0, au4.INSTANCE, fu4Var2);
        }
        if (q50VarMo10107c.mo9037d(ww3Var) || fu4Var != null) {
            q50VarMo10107c.mo9038i(ww3Var, 1, au4.INSTANCE, fu4Var);
        }
        if (q50VarMo10107c.mo9037d(ww3Var) || c3012xq != null) {
            q50VarMo10107c.mo9038i(ww3Var, 2, C2803sq.INSTANCE, c3012xq);
        }
        if (q50VarMo10107c.mo9037d(ww3Var) || mu3Var != null) {
            q50VarMo10107c.mo9038i(ww3Var, 3, lu3.INSTANCE, mu3Var);
        }
        if (q50VarMo10107c.mo9037d(ww3Var) || sj3Var != null) {
            q50VarMo10107c.mo9038i(ww3Var, 4, pj3.INSTANCE, sj3Var);
        }
        if (q50VarMo10107c.mo9037d(ww3Var) || z04Var != null) {
            q50VarMo10107c.mo9038i(ww3Var, 5, y04.INSTANCE, z04Var);
        }
        if (q50VarMo10107c.mo9037d(ww3Var) || ux0Var != null) {
            q50VarMo10107c.mo9038i(ww3Var, 6, tx0.INSTANCE, ux0Var);
        }
        if (q50VarMo10107c.mo9037d(ww3Var) || ip4Var != null) {
            q50VarMo10107c.mo9038i(ww3Var, 7, hp4.INSTANCE, ip4Var);
        }
        if (q50VarMo10107c.mo9037d(ww3Var) || wr2Var != null) {
            q50VarMo10107c.mo9038i(ww3Var, 8, vr2.INSTANCE, wr2Var);
        }
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
