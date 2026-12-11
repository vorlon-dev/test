package p000;

import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class qc3 implements lb1 {
    public static final qc3 INSTANCE;
    private static final ww3 descriptor;

    static {
        qc3 qc3Var = new qc3();
        INSTANCE = qc3Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.response.PlayerResponse.PlaybackTracking", qc3Var, 3);
        yd3Var.m11591j("videostatsPlaybackUrl", false);
        yd3Var.m11591j("videostatsWatchtimeUrl", false);
        yd3Var.m11591j("atrUrl", false);
        descriptor = yd3Var;
    }

    private qc3() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        return new r42[]{BuiltinSerializersKt.m6900b(tc3.INSTANCE), BuiltinSerializersKt.m6900b(vc3.INSTANCE), BuiltinSerializersKt.m6900b(rc3.INSTANCE)};
    }

    @Override // p000.r42
    public final xc3 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        boolean z = true;
        int i = 0;
        uc3 uc3Var = null;
        wc3 wc3Var = null;
        sc3 sc3Var = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else if (iMo6241v == 0) {
                uc3Var = (uc3) p50VarMo3016c.mo3026n(ww3Var, 0, tc3.INSTANCE, uc3Var);
                i |= 1;
            } else if (iMo6241v == 1) {
                wc3Var = (wc3) p50VarMo3016c.mo3026n(ww3Var, 1, vc3.INSTANCE, wc3Var);
                i |= 2;
            } else {
                if (iMo6241v != 2) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                sc3Var = (sc3) p50VarMo3016c.mo3026n(ww3Var, 2, rc3.INSTANCE, sc3Var);
                i |= 4;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new xc3(i, uc3Var, wc3Var, sc3Var);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, xc3 xc3Var) {
        tr0Var.getClass();
        xc3Var.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        q50VarMo10107c.mo9038i(ww3Var, 0, tc3.INSTANCE, xc3Var.f18894a);
        q50VarMo10107c.mo9038i(ww3Var, 1, vc3.INSTANCE, xc3Var.f18895b);
        q50VarMo10107c.mo9038i(ww3Var, 2, rc3.INSTANCE, xc3Var.f18896c);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
