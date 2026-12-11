package p000;

import java.util.List;
import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: renamed from: wr */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2971wr implements lb1 {
    public static final C2971wr INSTANCE;
    private static final ww3 descriptor;

    static {
        C2971wr c2971wr = new C2971wr();
        INSTANCE = c2971wr;
        yd3 yd3Var = new yd3("com.music.innertube.models.response.BrowseResponse.Header.MusicThumbnailRenderer", c2971wr, 2);
        yd3Var.m11591j("musicThumbnailRenderer", false);
        yd3Var.m11591j("thumbnails", false);
        descriptor = yd3Var;
    }

    private C2971wr() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        return new r42[]{INSTANCE, BuiltinSerializersKt.m6900b((r42) C3013xr.f19130c[1].getValue())};
    }

    @Override // p000.r42
    public final C3013xr deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        w52[] w52VarArr = C3013xr.f19130c;
        boolean z = true;
        int i = 0;
        C3013xr c3013xr = null;
        List list = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else if (iMo6241v == 0) {
                c3013xr = (C3013xr) p50VarMo3016c.mo3035x(ww3Var, 0, INSTANCE, c3013xr);
                i |= 1;
            } else {
                if (iMo6241v != 1) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                list = (List) p50VarMo3016c.mo3026n(ww3Var, 1, (r42) w52VarArr[1].getValue(), list);
                i |= 2;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new C3013xr(i, c3013xr, list);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, C3013xr c3013xr) {
        tr0Var.getClass();
        c3013xr.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        w52[] w52VarArr = C3013xr.f19130c;
        y64 y64Var = (y64) q50VarMo10107c;
        y64Var.m11501y(ww3Var, 0, INSTANCE, c3013xr.f19131a);
        y64Var.mo9038i(ww3Var, 1, (r42) w52VarArr[1].getValue(), c3013xr.f19132b);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
