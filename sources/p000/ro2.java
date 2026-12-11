package p000;

import io.ktor.http.LinkHeader;
import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ro2 implements lb1 {
    public static final ro2 INSTANCE;
    private static final ww3 descriptor;

    static {
        ro2 ro2Var = new ro2();
        INSTANCE = ro2Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.MusicDetailHeaderRenderer", ro2Var, 6);
        yd3Var.m11591j(LinkHeader.Parameters.Title, false);
        yd3Var.m11591j("subtitle", false);
        yd3Var.m11591j("secondSubtitle", false);
        yd3Var.m11591j("description", false);
        yd3Var.m11591j("thumbnail", false);
        yd3Var.m11591j("menu", false);
        descriptor = yd3Var;
    }

    private ro2() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        vr3 vr3Var = vr3.INSTANCE;
        return new r42[]{vr3Var, vr3Var, vr3Var, BuiltinSerializersKt.m6900b(vr3Var), ce4.INSTANCE, ri2.INSTANCE};
    }

    @Override // p000.r42
    public final so2 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        boolean z = true;
        int i = 0;
        wr3 wr3Var = null;
        wr3 wr3Var2 = null;
        wr3 wr3Var3 = null;
        wr3 wr3Var4 = null;
        he4 he4Var = null;
        gj2 gj2Var = null;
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
                    wr3Var3 = (wr3) p50VarMo3016c.mo3035x(ww3Var, 2, vr3.INSTANCE, wr3Var3);
                    i |= 4;
                    break;
                case 3:
                    wr3Var4 = (wr3) p50VarMo3016c.mo3026n(ww3Var, 3, vr3.INSTANCE, wr3Var4);
                    i |= 8;
                    break;
                case 4:
                    he4Var = (he4) p50VarMo3016c.mo3035x(ww3Var, 4, ce4.INSTANCE, he4Var);
                    i |= 16;
                    break;
                case 5:
                    gj2Var = (gj2) p50VarMo3016c.mo3035x(ww3Var, 5, ri2.INSTANCE, gj2Var);
                    i |= 32;
                    break;
                default:
                    C0522cg.m1946f(iMo6241v);
                    return null;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new so2(i, wr3Var, wr3Var2, wr3Var3, wr3Var4, he4Var, gj2Var);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, so2 so2Var) {
        tr0Var.getClass();
        so2Var.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        vr3 vr3Var = vr3.INSTANCE;
        y64 y64Var = (y64) q50VarMo10107c;
        y64Var.m11501y(ww3Var, 0, vr3Var, so2Var.f15613a);
        y64Var.m11501y(ww3Var, 1, vr3Var, so2Var.f15614b);
        y64Var.m11501y(ww3Var, 2, vr3Var, so2Var.f15615c);
        y64Var.mo9038i(ww3Var, 3, vr3Var, so2Var.f15616d);
        y64Var.m11501y(ww3Var, 4, ce4.INSTANCE, so2Var.f15617e);
        y64Var.m11501y(ww3Var, 5, ri2.INSTANCE, so2Var.f15618f);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
