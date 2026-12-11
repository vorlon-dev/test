package p000;

import io.ktor.http.LinkHeader;
import java.util.List;
import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class tp2 implements lb1 {
    public static final tp2 INSTANCE;
    private static final ww3 descriptor;

    static {
        tp2 tp2Var = new tp2();
        INSTANCE = tp2Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.MusicResponsiveHeaderRenderer", tp2Var, 7);
        yd3Var.m11591j("thumbnail", false);
        yd3Var.m11591j("buttons", false);
        yd3Var.m11591j(LinkHeader.Parameters.Title, false);
        yd3Var.m11591j("subtitle", false);
        yd3Var.m11591j("secondSubtitle", false);
        yd3Var.m11591j("straplineTextOne", false);
        yd3Var.m11591j("description", true);
        descriptor = yd3Var;
    }

    private tp2() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.lb1
    public final r42[] childSerializers() {
        w52[] w52VarArr = yp2.f19902h;
        vr3 vr3Var = vr3.INSTANCE;
        return new r42[]{BuiltinSerializersKt.m6900b(ce4.INSTANCE), w52VarArr[1].getValue(), vr3Var, vr3Var, BuiltinSerializersKt.m6900b(vr3Var), BuiltinSerializersKt.m6900b(vr3Var), BuiltinSerializersKt.m6900b(vr3Var)};
    }

    @Override // p000.r42
    public final yp2 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        w52[] w52VarArr = yp2.f19902h;
        yp2 yp2Var = null;
        boolean z = true;
        int i = 0;
        he4 he4Var = null;
        List list = null;
        wr3 wr3Var = null;
        wr3 wr3Var2 = null;
        wr3 wr3Var3 = null;
        wr3 wr3Var4 = null;
        wr3 wr3Var5 = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            switch (iMo6241v) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    he4Var = (he4) p50VarMo3016c.mo3026n(ww3Var, 0, ce4.INSTANCE, he4Var);
                    i |= 1;
                    break;
                case 1:
                    list = (List) p50VarMo3016c.mo3035x(ww3Var, 1, (r42) w52VarArr[1].getValue(), list);
                    i |= 2;
                    break;
                case 2:
                    wr3Var = (wr3) p50VarMo3016c.mo3035x(ww3Var, 2, vr3.INSTANCE, wr3Var);
                    i |= 4;
                    break;
                case 3:
                    wr3Var2 = (wr3) p50VarMo3016c.mo3035x(ww3Var, 3, vr3.INSTANCE, wr3Var2);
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
                    wr3Var5 = (wr3) p50VarMo3016c.mo3026n(ww3Var, 6, vr3.INSTANCE, wr3Var5);
                    i |= 64;
                    break;
                default:
                    C0522cg.m1946f(iMo6241v);
                    return yp2Var;
            }
            yp2Var = null;
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new yp2(i, he4Var, list, wr3Var, wr3Var2, wr3Var3, wr3Var4, wr3Var5);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, yp2 yp2Var) {
        tr0Var.getClass();
        yp2Var.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        w52[] w52VarArr = yp2.f19902h;
        ce4 ce4Var = ce4.INSTANCE;
        he4 he4Var = yp2Var.f19903a;
        wr3 wr3Var = yp2Var.f19909g;
        q50VarMo10107c.mo9038i(ww3Var, 0, ce4Var, he4Var);
        y64 y64Var = (y64) q50VarMo10107c;
        y64Var.m11501y(ww3Var, 1, (r42) w52VarArr[1].getValue(), yp2Var.f19904b);
        vr3 vr3Var = vr3.INSTANCE;
        y64Var.m11501y(ww3Var, 2, vr3Var, yp2Var.f19905c);
        y64Var.m11501y(ww3Var, 3, vr3Var, yp2Var.f19906d);
        q50VarMo10107c.mo9038i(ww3Var, 4, vr3Var, yp2Var.f19907e);
        q50VarMo10107c.mo9038i(ww3Var, 5, vr3Var, yp2Var.f19908f);
        if (q50VarMo10107c.mo9037d(ww3Var) || wr3Var != null) {
            q50VarMo10107c.mo9038i(ww3Var, 6, vr3Var, wr3Var);
        }
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
