package p000;

import io.ktor.http.LinkHeader;
import java.util.List;
import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class vd3 implements lb1 {
    public static final vd3 INSTANCE;
    private static final ww3 descriptor;

    static {
        vd3 vd3Var = new vd3();
        INSTANCE = vd3Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.PlaylistPanelVideoRenderer", vd3Var, 12);
        yd3Var.m11591j(LinkHeader.Parameters.Title, false);
        yd3Var.m11591j("lengthText", false);
        yd3Var.m11591j("longBylineText", false);
        yd3Var.m11591j("shortBylineText", false);
        yd3Var.m11591j("badges", false);
        yd3Var.m11591j("videoId", false);
        yd3Var.m11591j("playlistSetVideoId", false);
        yd3Var.m11591j("selected", false);
        yd3Var.m11591j("thumbnail", false);
        yd3Var.m11591j("unplayableText", false);
        yd3Var.m11591j("menu", false);
        yd3Var.m11591j("navigationEndpoint", false);
        descriptor = yd3Var;
    }

    private vd3() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        w52[] w52VarArr = wd3.f18243m;
        vr3 vr3Var = vr3.INSTANCE;
        r42 r42VarM6900b = BuiltinSerializersKt.m6900b(vr3Var);
        r42 r42VarM6900b2 = BuiltinSerializersKt.m6900b(vr3Var);
        r42 r42VarM6900b3 = BuiltinSerializersKt.m6900b(vr3Var);
        r42 r42VarM6900b4 = BuiltinSerializersKt.m6900b(vr3Var);
        r42 r42VarM6900b5 = BuiltinSerializersKt.m6900b((r42) w52VarArr[4].getValue());
        e74 e74Var = e74.f4140a;
        return new r42[]{r42VarM6900b, r42VarM6900b2, r42VarM6900b3, r42VarM6900b4, r42VarM6900b5, BuiltinSerializersKt.m6900b(e74Var), BuiltinSerializersKt.m6900b(e74Var), C0489bq.f1675a, ie4.INSTANCE, BuiltinSerializersKt.m6900b(vr3Var), BuiltinSerializersKt.m6900b(ri2.INSTANCE), ur2.INSTANCE};
    }

    @Override // p000.r42
    public final wd3 deserialize(nh0 nh0Var) {
        w52[] w52VarArr;
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        w52[] w52VarArr2 = wd3.f18243m;
        xr2 xr2Var = null;
        gj2 gj2Var = null;
        wr3 wr3Var = null;
        boolean z = true;
        je4 je4Var = null;
        int i = 0;
        wr3 wr3Var2 = null;
        wr3 wr3Var3 = null;
        wr3 wr3Var4 = null;
        wr3 wr3Var5 = null;
        List list = null;
        String str = null;
        String str2 = null;
        boolean zMo3011B = false;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            switch (iMo6241v) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    w52VarArr = w52VarArr2;
                    wr3Var2 = (wr3) p50VarMo3016c.mo3026n(ww3Var, 0, vr3.INSTANCE, wr3Var2);
                    i |= 1;
                    break;
                case 1:
                    w52VarArr = w52VarArr2;
                    wr3Var3 = (wr3) p50VarMo3016c.mo3026n(ww3Var, 1, vr3.INSTANCE, wr3Var3);
                    i |= 2;
                    break;
                case 2:
                    w52VarArr = w52VarArr2;
                    wr3Var4 = (wr3) p50VarMo3016c.mo3026n(ww3Var, 2, vr3.INSTANCE, wr3Var4);
                    i |= 4;
                    break;
                case 3:
                    w52VarArr = w52VarArr2;
                    wr3Var5 = (wr3) p50VarMo3016c.mo3026n(ww3Var, 3, vr3.INSTANCE, wr3Var5);
                    i |= 8;
                    break;
                case 4:
                    w52VarArr = w52VarArr2;
                    list = (List) p50VarMo3016c.mo3026n(ww3Var, 4, (r42) w52VarArr[4].getValue(), list);
                    i |= 16;
                    break;
                case 5:
                    w52VarArr = w52VarArr2;
                    str = (String) p50VarMo3016c.mo3026n(ww3Var, 5, e74.f4140a, str);
                    i |= 32;
                    break;
                case 6:
                    w52VarArr = w52VarArr2;
                    str2 = (String) p50VarMo3016c.mo3026n(ww3Var, 6, e74.f4140a, str2);
                    i |= 64;
                    break;
                case 7:
                    zMo3011B = p50VarMo3016c.mo3011B(ww3Var, 7);
                    i |= 128;
                    w52VarArr2 = w52VarArr2;
                    continue;
                case 8:
                    w52VarArr = w52VarArr2;
                    je4Var = (je4) p50VarMo3016c.mo3035x(ww3Var, 8, ie4.INSTANCE, je4Var);
                    i |= 256;
                    break;
                case 9:
                    w52VarArr = w52VarArr2;
                    wr3Var = (wr3) p50VarMo3016c.mo3026n(ww3Var, 9, vr3.INSTANCE, wr3Var);
                    i |= 512;
                    break;
                case 10:
                    w52VarArr = w52VarArr2;
                    gj2Var = (gj2) p50VarMo3016c.mo3026n(ww3Var, 10, ri2.INSTANCE, gj2Var);
                    i |= 1024;
                    break;
                case 11:
                    w52VarArr = w52VarArr2;
                    xr2Var = (xr2) p50VarMo3016c.mo3035x(ww3Var, 11, ur2.INSTANCE, xr2Var);
                    i |= 2048;
                    break;
                default:
                    C0522cg.m1946f(iMo6241v);
                    return null;
            }
            w52VarArr2 = w52VarArr;
            z = z;
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new wd3(i, wr3Var2, wr3Var3, wr3Var4, wr3Var5, list, str, str2, zMo3011B, je4Var, wr3Var, gj2Var, xr2Var);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, wd3 wd3Var) {
        tr0Var.getClass();
        wd3Var.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        w52[] w52VarArr = wd3.f18243m;
        vr3 vr3Var = vr3.INSTANCE;
        q50VarMo10107c.mo9038i(ww3Var, 0, vr3Var, wd3Var.f18244a);
        q50VarMo10107c.mo9038i(ww3Var, 1, vr3Var, wd3Var.f18245b);
        q50VarMo10107c.mo9038i(ww3Var, 2, vr3Var, wd3Var.f18246c);
        q50VarMo10107c.mo9038i(ww3Var, 3, vr3Var, wd3Var.f18247d);
        q50VarMo10107c.mo9038i(ww3Var, 4, (r42) w52VarArr[4].getValue(), wd3Var.f18248e);
        e74 e74Var = e74.f4140a;
        q50VarMo10107c.mo9038i(ww3Var, 5, e74Var, wd3Var.f18249f);
        q50VarMo10107c.mo9038i(ww3Var, 6, e74Var, wd3Var.f18250g);
        y64 y64Var = (y64) q50VarMo10107c;
        y64Var.m11495s(ww3Var, 7, wd3Var.f18251h);
        y64Var.m11501y(ww3Var, 8, ie4.INSTANCE, wd3Var.f18252i);
        q50VarMo10107c.mo9038i(ww3Var, 9, vr3Var, wd3Var.f18253j);
        q50VarMo10107c.mo9038i(ww3Var, 10, ri2.INSTANCE, wd3Var.f18254k);
        y64Var.m11501y(ww3Var, 11, ur2.INSTANCE, wd3Var.f18255l);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
