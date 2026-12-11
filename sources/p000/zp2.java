package p000;

import java.util.List;
import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class zp2 implements lb1 {
    public static final zp2 INSTANCE;
    private static final ww3 descriptor;

    static {
        zp2 zp2Var = new zp2();
        INSTANCE = zp2Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.MusicResponsiveListItemRenderer", zp2Var, 8);
        yd3Var.m11591j("badges", false);
        yd3Var.m11591j("fixedColumns", false);
        yd3Var.m11591j("flexColumns", false);
        yd3Var.m11591j("thumbnail", false);
        yd3Var.m11591j("menu", false);
        yd3Var.m11591j("playlistItemData", false);
        yd3Var.m11591j("overlay", false);
        yd3Var.m11591j("navigationEndpoint", false);
        descriptor = yd3Var;
    }

    private zp2() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.lb1
    public final r42[] childSerializers() {
        w52[] w52VarArr = oq2.f12840i;
        return new r42[]{BuiltinSerializersKt.m6900b((r42) w52VarArr[0].getValue()), BuiltinSerializersKt.m6900b((r42) w52VarArr[1].getValue()), w52VarArr[2].getValue(), BuiltinSerializersKt.m6900b(ce4.INSTANCE), BuiltinSerializersKt.m6900b(ri2.INSTANCE), BuiltinSerializersKt.m6900b(mq2.INSTANCE), BuiltinSerializersKt.m6900b(eq2.INSTANCE), BuiltinSerializersKt.m6900b(ur2.INSTANCE)};
    }

    @Override // p000.r42
    public final oq2 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        w52[] w52VarArr = oq2.f12840i;
        oq2 oq2Var = null;
        boolean z = true;
        xr2 xr2Var = null;
        List list = null;
        List list2 = null;
        List list3 = null;
        he4 he4Var = null;
        gj2 gj2Var = null;
        nq2 nq2Var = null;
        lq2 lq2Var = null;
        int i = 0;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            switch (iMo6241v) {
                case -1:
                    z = false;
                    break;
                case 0:
                    list = (List) p50VarMo3016c.mo3026n(ww3Var, 0, (r42) w52VarArr[0].getValue(), list);
                    i |= 1;
                    break;
                case 1:
                    list2 = (List) p50VarMo3016c.mo3026n(ww3Var, 1, (r42) w52VarArr[1].getValue(), list2);
                    i |= 2;
                    break;
                case 2:
                    list3 = (List) p50VarMo3016c.mo3035x(ww3Var, 2, (r42) w52VarArr[2].getValue(), list3);
                    i |= 4;
                    break;
                case 3:
                    he4Var = (he4) p50VarMo3016c.mo3026n(ww3Var, 3, ce4.INSTANCE, he4Var);
                    i |= 8;
                    break;
                case 4:
                    gj2Var = (gj2) p50VarMo3016c.mo3026n(ww3Var, 4, ri2.INSTANCE, gj2Var);
                    i |= 16;
                    break;
                case 5:
                    nq2Var = (nq2) p50VarMo3016c.mo3026n(ww3Var, 5, mq2.INSTANCE, nq2Var);
                    i |= 32;
                    break;
                case 6:
                    lq2Var = (lq2) p50VarMo3016c.mo3026n(ww3Var, 6, eq2.INSTANCE, lq2Var);
                    i |= 64;
                    break;
                case 7:
                    xr2Var = (xr2) p50VarMo3016c.mo3026n(ww3Var, 7, ur2.INSTANCE, xr2Var);
                    i |= 128;
                    break;
                default:
                    C0522cg.m1946f(iMo6241v);
                    return oq2Var;
            }
            oq2Var = null;
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new oq2(i, list, list2, list3, he4Var, gj2Var, nq2Var, lq2Var, xr2Var);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, oq2 oq2Var) {
        tr0Var.getClass();
        oq2Var.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        w52[] w52VarArr = oq2.f12840i;
        q50VarMo10107c.mo9038i(ww3Var, 0, (r42) w52VarArr[0].getValue(), oq2Var.f12841a);
        q50VarMo10107c.mo9038i(ww3Var, 1, (r42) w52VarArr[1].getValue(), oq2Var.f12842b);
        ((y64) q50VarMo10107c).m11501y(ww3Var, 2, (r42) w52VarArr[2].getValue(), oq2Var.f12843c);
        q50VarMo10107c.mo9038i(ww3Var, 3, ce4.INSTANCE, oq2Var.f12844d);
        q50VarMo10107c.mo9038i(ww3Var, 4, ri2.INSTANCE, oq2Var.f12845e);
        q50VarMo10107c.mo9038i(ww3Var, 5, mq2.INSTANCE, oq2Var.f12846f);
        q50VarMo10107c.mo9038i(ww3Var, 6, eq2.INSTANCE, oq2Var.f12847g);
        q50VarMo10107c.mo9038i(ww3Var, 7, ur2.INSTANCE, oq2Var.f12848h);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
