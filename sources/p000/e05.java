package p000;

import io.ktor.http.LinkHeader;
import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e05 implements lb1 {
    public static final e05 INSTANCE;
    private static final ww3 descriptor;

    static {
        e05 e05Var = new e05();
        INSTANCE = e05Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.YouTubeDataPage.Contents.TwoColumnWatchNextResults.Results.Results.Content.VideoSecondaryInfoRenderer.Owner.VideoOwnerRenderer", e05Var, 4);
        yd3Var.m11591j("thumbnail", true);
        yd3Var.m11591j("subscriberCountText", true);
        yd3Var.m11591j(LinkHeader.Parameters.Title, true);
        yd3Var.m11591j("navigationEndpoint", true);
        descriptor = yd3Var;
    }

    private e05() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        return new r42[]{BuiltinSerializersKt.m6900b(h05.INSTANCE), BuiltinSerializersKt.m6900b(f05.INSTANCE), BuiltinSerializersKt.m6900b(j05.INSTANCE), BuiltinSerializersKt.m6900b(ur2.INSTANCE)};
    }

    @Override // p000.r42
    public final n05 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        boolean z = true;
        int i = 0;
        i05 i05Var = null;
        g05 g05Var = null;
        m05 m05Var = null;
        xr2 xr2Var = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else if (iMo6241v == 0) {
                i05Var = (i05) p50VarMo3016c.mo3026n(ww3Var, 0, h05.INSTANCE, i05Var);
                i |= 1;
            } else if (iMo6241v == 1) {
                g05Var = (g05) p50VarMo3016c.mo3026n(ww3Var, 1, f05.INSTANCE, g05Var);
                i |= 2;
            } else if (iMo6241v == 2) {
                m05Var = (m05) p50VarMo3016c.mo3026n(ww3Var, 2, j05.INSTANCE, m05Var);
                i |= 4;
            } else {
                if (iMo6241v != 3) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                xr2Var = (xr2) p50VarMo3016c.mo3026n(ww3Var, 3, ur2.INSTANCE, xr2Var);
                i |= 8;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new n05(i, i05Var, g05Var, m05Var, xr2Var);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, n05 n05Var) {
        tr0Var.getClass();
        n05Var.getClass();
        xr2 xr2Var = n05Var.f10916d;
        m05 m05Var = n05Var.f10915c;
        g05 g05Var = n05Var.f10914b;
        i05 i05Var = n05Var.f10913a;
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        if (q50VarMo10107c.mo9037d(ww3Var) || i05Var != null) {
            q50VarMo10107c.mo9038i(ww3Var, 0, h05.INSTANCE, i05Var);
        }
        if (q50VarMo10107c.mo9037d(ww3Var) || g05Var != null) {
            q50VarMo10107c.mo9038i(ww3Var, 1, f05.INSTANCE, g05Var);
        }
        if (q50VarMo10107c.mo9037d(ww3Var) || m05Var != null) {
            q50VarMo10107c.mo9038i(ww3Var, 2, j05.INSTANCE, m05Var);
        }
        if (q50VarMo10107c.mo9037d(ww3Var) || xr2Var != null) {
            q50VarMo10107c.mo9038i(ww3Var, 3, ur2.INSTANCE, xr2Var);
        }
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
