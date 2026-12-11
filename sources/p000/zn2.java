package p000;

import io.ktor.http.LinkHeader;
import java.util.List;
import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class zn2 implements lb1 {
    public static final zn2 INSTANCE;
    private static final ww3 descriptor;

    static {
        zn2 zn2Var = new zn2();
        INSTANCE = zn2Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.MusicCardShelfRenderer", zn2Var, 8);
        yd3Var.m11591j(LinkHeader.Parameters.Title, false);
        yd3Var.m11591j("subtitle", false);
        yd3Var.m11591j("thumbnail", false);
        yd3Var.m11591j("header", false);
        yd3Var.m11591j("contents", false);
        yd3Var.m11591j("buttons", false);
        yd3Var.m11591j("onTap", false);
        yd3Var.m11591j("subtitleBadges", false);
        descriptor = yd3Var;
    }

    private zn2() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.lb1
    public final r42[] childSerializers() {
        w52[] w52VarArr = go2.f6044i;
        vr3 vr3Var = vr3.INSTANCE;
        return new r42[]{vr3Var, vr3Var, ce4.INSTANCE, BuiltinSerializersKt.m6900b(co2.INSTANCE), BuiltinSerializersKt.m6900b((r42) w52VarArr[4].getValue()), w52VarArr[5].getValue(), ur2.INSTANCE, BuiltinSerializersKt.m6900b((r42) w52VarArr[7].getValue())};
    }

    @Override // p000.r42
    public final go2 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        w52[] w52VarArr = go2.f6044i;
        go2 go2Var = null;
        boolean z = true;
        List list = null;
        wr3 wr3Var = null;
        wr3 wr3Var2 = null;
        he4 he4Var = null;
        fo2 fo2Var = null;
        List list2 = null;
        List list3 = null;
        xr2 xr2Var = null;
        int i = 0;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            switch (iMo6241v) {
                case -1:
                    z = false;
                    break;
                case 0:
                    wr3Var = (wr3) p50VarMo3016c.mo3035x(ww3Var, 0, vr3.INSTANCE, wr3Var);
                    i |= 1;
                    break;
                case 1:
                    wr3Var2 = (wr3) p50VarMo3016c.mo3035x(ww3Var, 1, vr3.INSTANCE, wr3Var2);
                    i |= 2;
                    break;
                case 2:
                    he4Var = (he4) p50VarMo3016c.mo3035x(ww3Var, 2, ce4.INSTANCE, he4Var);
                    i |= 4;
                    break;
                case 3:
                    fo2Var = (fo2) p50VarMo3016c.mo3026n(ww3Var, 3, co2.INSTANCE, fo2Var);
                    i |= 8;
                    break;
                case 4:
                    list2 = (List) p50VarMo3016c.mo3026n(ww3Var, 4, (r42) w52VarArr[4].getValue(), list2);
                    i |= 16;
                    break;
                case 5:
                    list3 = (List) p50VarMo3016c.mo3035x(ww3Var, 5, (r42) w52VarArr[5].getValue(), list3);
                    i |= 32;
                    break;
                case 6:
                    xr2Var = (xr2) p50VarMo3016c.mo3035x(ww3Var, 6, ur2.INSTANCE, xr2Var);
                    i |= 64;
                    break;
                case 7:
                    list = (List) p50VarMo3016c.mo3026n(ww3Var, 7, (r42) w52VarArr[7].getValue(), list);
                    i |= 128;
                    break;
                default:
                    C0522cg.m1946f(iMo6241v);
                    return go2Var;
            }
            go2Var = null;
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new go2(i, wr3Var, wr3Var2, he4Var, fo2Var, list2, list3, xr2Var, list);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, go2 go2Var) {
        tr0Var.getClass();
        go2Var.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        w52[] w52VarArr = go2.f6044i;
        vr3 vr3Var = vr3.INSTANCE;
        y64 y64Var = (y64) q50VarMo10107c;
        y64Var.m11501y(ww3Var, 0, vr3Var, go2Var.f6045a);
        y64Var.m11501y(ww3Var, 1, vr3Var, go2Var.f6046b);
        y64Var.m11501y(ww3Var, 2, ce4.INSTANCE, go2Var.f6047c);
        y64Var.mo9038i(ww3Var, 3, co2.INSTANCE, go2Var.f6048d);
        y64Var.mo9038i(ww3Var, 4, (r42) w52VarArr[4].getValue(), go2Var.f6049e);
        y64Var.m11501y(ww3Var, 5, (r42) w52VarArr[5].getValue(), go2Var.f6050f);
        y64Var.m11501y(ww3Var, 6, ur2.INSTANCE, go2Var.f6051g);
        y64Var.mo9038i(ww3Var, 7, (r42) w52VarArr[7].getValue(), go2Var.f6052h);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
