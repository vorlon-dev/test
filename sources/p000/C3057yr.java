package p000;

import io.ktor.http.LinkHeader;
import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: renamed from: yr */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C3057yr implements lb1 {
    public static final C3057yr INSTANCE;
    private static final ww3 descriptor;

    static {
        C3057yr c3057yr = new C3057yr();
        INSTANCE = c3057yr;
        yd3 yd3Var = new yd3("com.music.innertube.models.response.BrowseResponse.Header.MusicVisualHeaderRenderer", c3057yr, 3);
        yd3Var.m11591j(LinkHeader.Parameters.Title, false);
        yd3Var.m11591j("foregroundThumbnail", false);
        yd3Var.m11591j("thumbnail", false);
        descriptor = yd3Var;
    }

    private C3057yr() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        ce4 ce4Var = ce4.INSTANCE;
        return new r42[]{vr3.INSTANCE, ce4Var, BuiltinSerializersKt.m6900b(ce4Var)};
    }

    @Override // p000.r42
    public final C3104zr deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        boolean z = true;
        int i = 0;
        wr3 wr3Var = null;
        he4 he4Var = null;
        he4 he4Var2 = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else if (iMo6241v == 0) {
                wr3Var = (wr3) p50VarMo3016c.mo3035x(ww3Var, 0, vr3.INSTANCE, wr3Var);
                i |= 1;
            } else if (iMo6241v == 1) {
                he4Var = (he4) p50VarMo3016c.mo3035x(ww3Var, 1, ce4.INSTANCE, he4Var);
                i |= 2;
            } else {
                if (iMo6241v != 2) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                he4Var2 = (he4) p50VarMo3016c.mo3026n(ww3Var, 2, ce4.INSTANCE, he4Var2);
                i |= 4;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new C3104zr(i, wr3Var, he4Var, he4Var2);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, C3104zr c3104zr) {
        tr0Var.getClass();
        c3104zr.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        y64 y64Var = (y64) q50VarMo10107c;
        y64Var.m11501y(ww3Var, 0, vr3.INSTANCE, c3104zr.f20708a);
        ce4 ce4Var = ce4.INSTANCE;
        y64Var.m11501y(ww3Var, 1, ce4Var, c3104zr.f20709b);
        y64Var.mo9038i(ww3Var, 2, ce4Var, c3104zr.f20710c);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
