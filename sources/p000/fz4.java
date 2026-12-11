package p000;

import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class fz4 implements lb1 {
    public static final fz4 INSTANCE;
    private static final ww3 descriptor;

    static {
        fz4 fz4Var = new fz4();
        INSTANCE = fz4Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.YouTubeDataPage.Contents.TwoColumnWatchNextResults.Results.Results.Content.ItemSectionRenderer.Content.ContinuationItemRenderer.ContinuationEndpoint", fz4Var, 2);
        yd3Var.m11591j("clickTrackingParams", true);
        yd3Var.m11591j("continuationCommand", true);
        descriptor = yd3Var;
    }

    private fz4() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        return new r42[]{BuiltinSerializersKt.m6900b(e74.f4140a), BuiltinSerializersKt.m6900b(gz4.INSTANCE)};
    }

    @Override // p000.r42
    public final iz4 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        boolean z = true;
        int i = 0;
        String str = null;
        hz4 hz4Var = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else if (iMo6241v == 0) {
                str = (String) p50VarMo3016c.mo3026n(ww3Var, 0, e74.f4140a, str);
                i |= 1;
            } else {
                if (iMo6241v != 1) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                hz4Var = (hz4) p50VarMo3016c.mo3026n(ww3Var, 1, gz4.INSTANCE, hz4Var);
                i |= 2;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new iz4(i, str, hz4Var);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, iz4 iz4Var) {
        tr0Var.getClass();
        iz4Var.getClass();
        hz4 hz4Var = iz4Var.f7673b;
        String str = iz4Var.f7672a;
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        if (q50VarMo10107c.mo9037d(ww3Var) || str != null) {
            q50VarMo10107c.mo9038i(ww3Var, 0, e74.f4140a, str);
        }
        if (q50VarMo10107c.mo9037d(ww3Var) || hz4Var != null) {
            q50VarMo10107c.mo9038i(ww3Var, 1, gz4.INSTANCE, hz4Var);
        }
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
