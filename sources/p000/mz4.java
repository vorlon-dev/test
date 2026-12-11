package p000;

import io.ktor.http.LinkHeader;
import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class mz4 implements lb1 {
    public static final mz4 INSTANCE;
    private static final ww3 descriptor;

    static {
        mz4 mz4Var = new mz4();
        INSTANCE = mz4Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.YouTubeDataPage.Contents.TwoColumnWatchNextResults.Results.Results.Content.VideoPrimaryInfoRenderer", mz4Var, 3);
        yd3Var.m11591j(LinkHeader.Parameters.Title, true);
        yd3Var.m11591j("viewCount", true);
        yd3Var.m11591j("dateText", true);
        descriptor = yd3Var;
    }

    private mz4() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        return new r42[]{BuiltinSerializersKt.m6900b(pz4.INSTANCE), BuiltinSerializersKt.m6900b(tz4.INSTANCE), BuiltinSerializersKt.m6900b(nz4.INSTANCE)};
    }

    @Override // p000.r42
    public final zz4 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        boolean z = true;
        int i = 0;
        sz4 sz4Var = null;
        yz4 yz4Var = null;
        oz4 oz4Var = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else if (iMo6241v == 0) {
                sz4Var = (sz4) p50VarMo3016c.mo3026n(ww3Var, 0, pz4.INSTANCE, sz4Var);
                i |= 1;
            } else if (iMo6241v == 1) {
                yz4Var = (yz4) p50VarMo3016c.mo3026n(ww3Var, 1, tz4.INSTANCE, yz4Var);
                i |= 2;
            } else {
                if (iMo6241v != 2) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                oz4Var = (oz4) p50VarMo3016c.mo3026n(ww3Var, 2, nz4.INSTANCE, oz4Var);
                i |= 4;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new zz4(i, sz4Var, yz4Var, oz4Var);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, zz4 zz4Var) {
        tr0Var.getClass();
        zz4Var.getClass();
        oz4 oz4Var = zz4Var.f20869c;
        yz4 yz4Var = zz4Var.f20868b;
        sz4 sz4Var = zz4Var.f20867a;
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        if (q50VarMo10107c.mo9037d(ww3Var) || sz4Var != null) {
            q50VarMo10107c.mo9038i(ww3Var, 0, pz4.INSTANCE, sz4Var);
        }
        if (q50VarMo10107c.mo9037d(ww3Var) || yz4Var != null) {
            q50VarMo10107c.mo9038i(ww3Var, 1, tz4.INSTANCE, yz4Var);
        }
        if (q50VarMo10107c.mo9037d(ww3Var) || oz4Var != null) {
            q50VarMo10107c.mo9038i(ww3Var, 2, nz4.INSTANCE, oz4Var);
        }
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
