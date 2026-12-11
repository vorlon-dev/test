package p000;

import io.ktor.http.LinkHeader;
import java.util.List;
import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class tq2 implements lb1 {
    public static final tq2 INSTANCE;
    private static final ww3 descriptor;

    static {
        tq2 tq2Var = new tq2();
        INSTANCE = tq2Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.MusicTwoRowItemRenderer", tq2Var, 7);
        yd3Var.m11591j(LinkHeader.Parameters.Title, false);
        yd3Var.m11591j("subtitle", false);
        yd3Var.m11591j("subtitleBadges", false);
        yd3Var.m11591j("menu", false);
        yd3Var.m11591j("thumbnailRenderer", false);
        yd3Var.m11591j("navigationEndpoint", false);
        yd3Var.m11591j("thumbnailOverlay", false);
        descriptor = yd3Var;
    }

    private tq2() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        w52[] w52VarArr = uq2.f17120h;
        vr3 vr3Var = vr3.INSTANCE;
        return new r42[]{vr3Var, BuiltinSerializersKt.m6900b(vr3Var), BuiltinSerializersKt.m6900b((r42) w52VarArr[2].getValue()), BuiltinSerializersKt.m6900b(ri2.INSTANCE), ce4.INSTANCE, ur2.INSTANCE, BuiltinSerializersKt.m6900b(eq2.INSTANCE)};
    }

    @Override // p000.r42
    public final uq2 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        w52[] w52VarArr = uq2.f17120h;
        uq2 uq2Var = null;
        boolean z = true;
        int i = 0;
        wr3 wr3Var = null;
        wr3 wr3Var2 = null;
        List list = null;
        gj2 gj2Var = null;
        he4 he4Var = null;
        xr2 xr2Var = null;
        lq2 lq2Var = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            switch (iMo6241v) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    wr3Var = (wr3) p50VarMo3016c.mo3035x(ww3Var, 0, vr3.INSTANCE, wr3Var);
                    i |= 1;
                    break;
                case 1:
                    wr3Var2 = (wr3) p50VarMo3016c.mo3026n(ww3Var, 1, vr3.INSTANCE, wr3Var2);
                    i |= 2;
                    break;
                case 2:
                    list = (List) p50VarMo3016c.mo3026n(ww3Var, 2, (r42) w52VarArr[2].getValue(), list);
                    i |= 4;
                    break;
                case 3:
                    gj2Var = (gj2) p50VarMo3016c.mo3026n(ww3Var, 3, ri2.INSTANCE, gj2Var);
                    i |= 8;
                    break;
                case 4:
                    he4Var = (he4) p50VarMo3016c.mo3035x(ww3Var, 4, ce4.INSTANCE, he4Var);
                    i |= 16;
                    break;
                case 5:
                    xr2Var = (xr2) p50VarMo3016c.mo3035x(ww3Var, 5, ur2.INSTANCE, xr2Var);
                    i |= 32;
                    break;
                case 6:
                    lq2Var = (lq2) p50VarMo3016c.mo3026n(ww3Var, 6, eq2.INSTANCE, lq2Var);
                    i |= 64;
                    break;
                default:
                    C0522cg.m1946f(iMo6241v);
                    return uq2Var;
            }
            uq2Var = null;
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new uq2(i, wr3Var, wr3Var2, list, gj2Var, he4Var, xr2Var, lq2Var);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, uq2 uq2Var) {
        tr0Var.getClass();
        uq2Var.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        w52[] w52VarArr = uq2.f17120h;
        vr3 vr3Var = vr3.INSTANCE;
        y64 y64Var = (y64) q50VarMo10107c;
        y64Var.m11501y(ww3Var, 0, vr3Var, uq2Var.f17121a);
        y64Var.mo9038i(ww3Var, 1, vr3Var, uq2Var.f17122b);
        y64Var.mo9038i(ww3Var, 2, (r42) w52VarArr[2].getValue(), uq2Var.f17123c);
        y64Var.mo9038i(ww3Var, 3, ri2.INSTANCE, uq2Var.f17124d);
        y64Var.m11501y(ww3Var, 4, ce4.INSTANCE, uq2Var.f17125e);
        y64Var.m11501y(ww3Var, 5, ur2.INSTANCE, uq2Var.f17126f);
        y64Var.mo9038i(ww3Var, 6, eq2.INSTANCE, uq2Var.f17127g);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
