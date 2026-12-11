package p000;

import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class sd3 implements lb1 {
    public static final sd3 INSTANCE;
    private static final ww3 descriptor;

    static {
        sd3 sd3Var = new sd3();
        INSTANCE = sd3Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.PlaylistPanelRenderer.Content", sd3Var, 2);
        yd3Var.m11591j("playlistPanelVideoRenderer", false);
        yd3Var.m11591j("automixPreviewVideoRenderer", false);
        descriptor = yd3Var;
    }

    private sd3() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        return new r42[]{BuiltinSerializersKt.m6900b(vd3.INSTANCE), BuiltinSerializersKt.m6900b(C1446fm.INSTANCE)};
    }

    @Override // p000.r42
    public final td3 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        boolean z = true;
        int i = 0;
        wd3 wd3Var = null;
        C2420km c2420km = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else if (iMo6241v == 0) {
                wd3Var = (wd3) p50VarMo3016c.mo3026n(ww3Var, 0, vd3.INSTANCE, wd3Var);
                i |= 1;
            } else {
                if (iMo6241v != 1) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                c2420km = (C2420km) p50VarMo3016c.mo3026n(ww3Var, 1, C1446fm.INSTANCE, c2420km);
                i |= 2;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new td3(i, wd3Var, c2420km);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, td3 td3Var) {
        tr0Var.getClass();
        td3Var.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        q50VarMo10107c.mo9038i(ww3Var, 0, vd3.INSTANCE, td3Var.f16044a);
        q50VarMo10107c.mo9038i(ww3Var, 1, C1446fm.INSTANCE, td3Var.f16045b);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
