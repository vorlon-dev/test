package p000;

import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ez4 implements lb1 {
    public static final ez4 INSTANCE;
    private static final ww3 descriptor;

    static {
        ez4 ez4Var = new ez4();
        INSTANCE = ez4Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.YouTubeDataPage.Contents.TwoColumnWatchNextResults.Results.Results.Content.ItemSectionRenderer.Content.ContinuationItemRenderer", ez4Var, 2);
        yd3Var.m11591j("trigger", true);
        yd3Var.m11591j("continuationEndpoint", true);
        descriptor = yd3Var;
    }

    private ez4() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        return new r42[]{BuiltinSerializersKt.m6900b(e74.f4140a), BuiltinSerializersKt.m6900b(fz4.INSTANCE)};
    }

    @Override // p000.r42
    public final jz4 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        boolean z = true;
        int i = 0;
        String str = null;
        iz4 iz4Var = null;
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
                iz4Var = (iz4) p50VarMo3016c.mo3026n(ww3Var, 1, fz4.INSTANCE, iz4Var);
                i |= 2;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new jz4(i, str, iz4Var);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, jz4 jz4Var) {
        tr0Var.getClass();
        jz4Var.getClass();
        iz4 iz4Var = jz4Var.f8816b;
        String str = jz4Var.f8815a;
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        if (q50VarMo10107c.mo9037d(ww3Var) || str != null) {
            q50VarMo10107c.mo9038i(ww3Var, 0, e74.f4140a, str);
        }
        if (q50VarMo10107c.mo9037d(ww3Var) || iz4Var != null) {
            q50VarMo10107c.mo9038i(ww3Var, 1, fz4.INSTANCE, iz4Var);
        }
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
