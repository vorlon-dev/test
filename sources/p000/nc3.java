package p000;

import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class nc3 implements lb1 {
    public static final nc3 INSTANCE;
    private static final ww3 descriptor;

    static {
        nc3 nc3Var = new nc3();
        INSTANCE = nc3Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.response.PlayerResponse", nc3Var, 6);
        yd3Var.m11591j("responseContext", false);
        yd3Var.m11591j("playabilityStatus", false);
        yd3Var.m11591j("playerConfig", false);
        yd3Var.m11591j("streamingData", false);
        yd3Var.m11591j("videoDetails", false);
        yd3Var.m11591j("playbackTracking", false);
        descriptor = yd3Var;
    }

    private nc3() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        return new r42[]{dp3.INSTANCE, oc3.INSTANCE, BuiltinSerializersKt.m6900b(yc3.INSTANCE), BuiltinSerializersKt.m6900b(cd3.INSTANCE), BuiltinSerializersKt.m6900b(id3.INSTANCE), BuiltinSerializersKt.m6900b(qc3.INSTANCE)};
    }

    @Override // p000.r42
    public final kd3 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        boolean z = true;
        int i = 0;
        jp3 jp3Var = null;
        pc3 pc3Var = null;
        bd3 bd3Var = null;
        hd3 hd3Var = null;
        jd3 jd3Var = null;
        xc3 xc3Var = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            switch (iMo6241v) {
                case -1:
                    z = false;
                    break;
                case 0:
                    jp3Var = (jp3) p50VarMo3016c.mo3035x(ww3Var, 0, dp3.INSTANCE, jp3Var);
                    i |= 1;
                    break;
                case 1:
                    pc3Var = (pc3) p50VarMo3016c.mo3035x(ww3Var, 1, oc3.INSTANCE, pc3Var);
                    i |= 2;
                    break;
                case 2:
                    bd3Var = (bd3) p50VarMo3016c.mo3026n(ww3Var, 2, yc3.INSTANCE, bd3Var);
                    i |= 4;
                    break;
                case 3:
                    hd3Var = (hd3) p50VarMo3016c.mo3026n(ww3Var, 3, cd3.INSTANCE, hd3Var);
                    i |= 8;
                    break;
                case 4:
                    jd3Var = (jd3) p50VarMo3016c.mo3026n(ww3Var, 4, id3.INSTANCE, jd3Var);
                    i |= 16;
                    break;
                case 5:
                    xc3Var = (xc3) p50VarMo3016c.mo3026n(ww3Var, 5, qc3.INSTANCE, xc3Var);
                    i |= 32;
                    break;
                default:
                    C0522cg.m1946f(iMo6241v);
                    return null;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new kd3(i, jp3Var, pc3Var, bd3Var, hd3Var, jd3Var, xc3Var);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, kd3 kd3Var) {
        tr0Var.getClass();
        kd3Var.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        y64 y64Var = (y64) q50VarMo10107c;
        y64Var.m11501y(ww3Var, 0, dp3.INSTANCE, kd3Var.f9112a);
        y64Var.m11501y(ww3Var, 1, oc3.INSTANCE, kd3Var.f9113b);
        y64Var.mo9038i(ww3Var, 2, yc3.INSTANCE, kd3Var.f9114c);
        y64Var.mo9038i(ww3Var, 3, cd3.INSTANCE, kd3Var.f9115d);
        y64Var.mo9038i(ww3Var, 4, id3.INSTANCE, kd3Var.f9116e);
        y64Var.mo9038i(ww3Var, 5, qc3.INSTANCE, kd3Var.f9117f);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
