package p000;

import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class tz4 implements lb1 {
    public static final tz4 INSTANCE;
    private static final ww3 descriptor;

    static {
        tz4 tz4Var = new tz4();
        INSTANCE = tz4Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.YouTubeDataPage.Contents.TwoColumnWatchNextResults.Results.Results.Content.VideoPrimaryInfoRenderer.ViewCount", tz4Var, 1);
        yd3Var.m11591j("videoViewCountRenderer", true);
        descriptor = yd3Var;
    }

    private tz4() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        return new r42[]{BuiltinSerializersKt.m6900b(uz4.INSTANCE)};
    }

    @Override // p000.r42
    public final yz4 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        boolean z = true;
        int i = 0;
        xz4 xz4Var = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else {
                if (iMo6241v != 0) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                xz4Var = (xz4) p50VarMo3016c.mo3026n(ww3Var, 0, uz4.INSTANCE, xz4Var);
                i = 1;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new yz4(i, xz4Var);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, yz4 yz4Var) {
        tr0Var.getClass();
        yz4Var.getClass();
        xz4 xz4Var = yz4Var.f20162a;
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        if (q50VarMo10107c.mo9037d(ww3Var) || xz4Var != null) {
            q50VarMo10107c.mo9038i(ww3Var, 0, uz4.INSTANCE, xz4Var);
        }
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
