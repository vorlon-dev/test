package p000;

import io.ktor.http.LinkHeader;
import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: renamed from: or */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2625or implements lb1 {
    public static final C2625or INSTANCE;
    private static final ww3 descriptor;

    static {
        C2625or c2625or = new C2625or();
        INSTANCE = c2625or;
        yd3 yd3Var = new yd3("com.music.innertube.models.response.BrowseResponse.Header.MusicImmersiveHeaderRenderer", c2625or, 9);
        yd3Var.m11591j(LinkHeader.Parameters.Title, false);
        yd3Var.m11591j("description", false);
        yd3Var.m11591j("thumbnail", false);
        yd3Var.m11591j("playButton", false);
        yd3Var.m11591j("startRadioButton", false);
        yd3Var.m11591j("subscriptionButton", false);
        yd3Var.m11591j("menu", false);
        yd3Var.m11591j("subscriptionButton2", false);
        yd3Var.m11591j("monthlyListenerCount", true);
        descriptor = yd3Var;
    }

    private C2625or() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        vr3 vr3Var = vr3.INSTANCE;
        r42 r42VarM6900b = BuiltinSerializersKt.m6900b(vr3Var);
        r42 r42VarM6900b2 = BuiltinSerializersKt.m6900b(ce4.INSTANCE);
        C2537mt c2537mt = C2537mt.INSTANCE;
        return new r42[]{vr3Var, r42VarM6900b, r42VarM6900b2, BuiltinSerializersKt.m6900b(c2537mt), BuiltinSerializersKt.m6900b(c2537mt), BuiltinSerializersKt.m6900b(q84.INSTANCE), ri2.INSTANCE, BuiltinSerializersKt.m6900b(C2670pr.INSTANCE), BuiltinSerializersKt.m6900b(vr3Var)};
    }

    @Override // p000.r42
    public final C2844tr deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        C2844tr c2844tr = null;
        boolean z = true;
        wr3 wr3Var = null;
        wr3 wr3Var2 = null;
        wr3 wr3Var3 = null;
        he4 he4Var = null;
        C2672pt c2672pt = null;
        C2672pt c2672pt2 = null;
        t84 t84Var = null;
        gj2 gj2Var = null;
        C2804sr c2804sr = null;
        int i = 0;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            switch (iMo6241v) {
                case -1:
                    z = false;
                    break;
                case 0:
                    wr3Var2 = (wr3) p50VarMo3016c.mo3035x(ww3Var, 0, vr3.INSTANCE, wr3Var2);
                    i |= 1;
                    break;
                case 1:
                    wr3Var3 = (wr3) p50VarMo3016c.mo3026n(ww3Var, 1, vr3.INSTANCE, wr3Var3);
                    i |= 2;
                    break;
                case 2:
                    he4Var = (he4) p50VarMo3016c.mo3026n(ww3Var, 2, ce4.INSTANCE, he4Var);
                    i |= 4;
                    break;
                case 3:
                    c2672pt = (C2672pt) p50VarMo3016c.mo3026n(ww3Var, 3, C2537mt.INSTANCE, c2672pt);
                    i |= 8;
                    break;
                case 4:
                    c2672pt2 = (C2672pt) p50VarMo3016c.mo3026n(ww3Var, 4, C2537mt.INSTANCE, c2672pt2);
                    i |= 16;
                    break;
                case 5:
                    t84Var = (t84) p50VarMo3016c.mo3026n(ww3Var, 5, q84.INSTANCE, t84Var);
                    i |= 32;
                    break;
                case 6:
                    gj2Var = (gj2) p50VarMo3016c.mo3035x(ww3Var, 6, ri2.INSTANCE, gj2Var);
                    i |= 64;
                    break;
                case 7:
                    c2804sr = (C2804sr) p50VarMo3016c.mo3026n(ww3Var, 7, C2670pr.INSTANCE, c2804sr);
                    i |= 128;
                    break;
                case 8:
                    wr3Var = (wr3) p50VarMo3016c.mo3026n(ww3Var, 8, vr3.INSTANCE, wr3Var);
                    i |= 256;
                    break;
                default:
                    C0522cg.m1946f(iMo6241v);
                    return c2844tr;
            }
            c2844tr = null;
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new C2844tr(i, wr3Var2, wr3Var3, he4Var, c2672pt, c2672pt2, t84Var, gj2Var, c2804sr, wr3Var);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, C2844tr c2844tr) {
        tr0Var.getClass();
        c2844tr.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        vr3 vr3Var = vr3.INSTANCE;
        wr3 wr3Var = c2844tr.f16451a;
        wr3 wr3Var2 = c2844tr.f16459i;
        y64 y64Var = (y64) q50VarMo10107c;
        y64Var.m11501y(ww3Var, 0, vr3Var, wr3Var);
        y64Var.mo9038i(ww3Var, 1, vr3Var, c2844tr.f16452b);
        y64Var.mo9038i(ww3Var, 2, ce4.INSTANCE, c2844tr.f16453c);
        C2537mt c2537mt = C2537mt.INSTANCE;
        y64Var.mo9038i(ww3Var, 3, c2537mt, c2844tr.f16454d);
        y64Var.mo9038i(ww3Var, 4, c2537mt, c2844tr.f16455e);
        y64Var.mo9038i(ww3Var, 5, q84.INSTANCE, c2844tr.f16456f);
        y64Var.m11501y(ww3Var, 6, ri2.INSTANCE, c2844tr.f16457g);
        y64Var.mo9038i(ww3Var, 7, C2670pr.INSTANCE, c2844tr.f16458h);
        if (y64Var.mo9037d(ww3Var) || wr3Var2 != null) {
            y64Var.mo9038i(ww3Var, 8, vr3Var, wr3Var2);
        }
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
