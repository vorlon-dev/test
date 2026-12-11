package p000;

import io.ktor.http.LinkHeader;
import java.util.List;
import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: renamed from: mr */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2535mr implements lb1 {
    public static final C2535mr INSTANCE;
    private static final ww3 descriptor;

    static {
        C2535mr c2535mr = new C2535mr();
        INSTANCE = c2535mr;
        yd3 yd3Var = new yd3("com.music.innertube.models.response.BrowseResponse.Header.MusicHeaderRenderer", c2535mr, 7);
        yd3Var.m11591j("buttons", false);
        yd3Var.m11591j(LinkHeader.Parameters.Title, false);
        yd3Var.m11591j("thumbnail", false);
        yd3Var.m11591j("subtitle", false);
        yd3Var.m11591j("secondSubtitle", false);
        yd3Var.m11591j("straplineTextOne", false);
        yd3Var.m11591j("straplineThumbnail", false);
        descriptor = yd3Var;
    }

    private C2535mr() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        r42 r42VarM6900b = BuiltinSerializersKt.m6900b((r42) C2574nr.f11313h[0].getValue());
        vr3 vr3Var = vr3.INSTANCE;
        r42 r42VarM6900b2 = BuiltinSerializersKt.m6900b(vr3Var);
        C2971wr c2971wr = C2971wr.INSTANCE;
        return new r42[]{r42VarM6900b, r42VarM6900b2, BuiltinSerializersKt.m6900b(c2971wr), BuiltinSerializersKt.m6900b(vr3Var), BuiltinSerializersKt.m6900b(vr3Var), BuiltinSerializersKt.m6900b(vr3Var), BuiltinSerializersKt.m6900b(c2971wr)};
    }

    @Override // p000.r42
    public final C2574nr deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        w52[] w52VarArr = C2574nr.f11313h;
        C2574nr c2574nr = null;
        boolean z = true;
        int i = 0;
        List list = null;
        wr3 wr3Var = null;
        C3013xr c3013xr = null;
        wr3 wr3Var2 = null;
        wr3 wr3Var3 = null;
        wr3 wr3Var4 = null;
        C3013xr c3013xr2 = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            switch (iMo6241v) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    list = (List) p50VarMo3016c.mo3026n(ww3Var, 0, (r42) w52VarArr[0].getValue(), list);
                    i |= 1;
                    break;
                case 1:
                    wr3Var = (wr3) p50VarMo3016c.mo3026n(ww3Var, 1, vr3.INSTANCE, wr3Var);
                    i |= 2;
                    break;
                case 2:
                    c3013xr = (C3013xr) p50VarMo3016c.mo3026n(ww3Var, 2, C2971wr.INSTANCE, c3013xr);
                    i |= 4;
                    break;
                case 3:
                    wr3Var2 = (wr3) p50VarMo3016c.mo3026n(ww3Var, 3, vr3.INSTANCE, wr3Var2);
                    i |= 8;
                    break;
                case 4:
                    wr3Var3 = (wr3) p50VarMo3016c.mo3026n(ww3Var, 4, vr3.INSTANCE, wr3Var3);
                    i |= 16;
                    break;
                case 5:
                    wr3Var4 = (wr3) p50VarMo3016c.mo3026n(ww3Var, 5, vr3.INSTANCE, wr3Var4);
                    i |= 32;
                    break;
                case 6:
                    c3013xr2 = (C3013xr) p50VarMo3016c.mo3026n(ww3Var, 6, C2971wr.INSTANCE, c3013xr2);
                    i |= 64;
                    break;
                default:
                    C0522cg.m1946f(iMo6241v);
                    return c2574nr;
            }
            c2574nr = null;
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new C2574nr(i, list, wr3Var, c3013xr, wr3Var2, wr3Var3, wr3Var4, c3013xr2);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, C2574nr c2574nr) {
        tr0Var.getClass();
        c2574nr.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        q50VarMo10107c.mo9038i(ww3Var, 0, (r42) C2574nr.f11313h[0].getValue(), c2574nr.f11314a);
        vr3 vr3Var = vr3.INSTANCE;
        q50VarMo10107c.mo9038i(ww3Var, 1, vr3Var, c2574nr.f11315b);
        C2971wr c2971wr = C2971wr.INSTANCE;
        q50VarMo10107c.mo9038i(ww3Var, 2, c2971wr, c2574nr.f11316c);
        q50VarMo10107c.mo9038i(ww3Var, 3, vr3Var, c2574nr.f11317d);
        q50VarMo10107c.mo9038i(ww3Var, 4, vr3Var, c2574nr.f11318e);
        q50VarMo10107c.mo9038i(ww3Var, 5, vr3Var, c2574nr.f11319f);
        q50VarMo10107c.mo9038i(ww3Var, 6, c2971wr, c2574nr.f11320g);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
