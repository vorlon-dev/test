package p000;

import io.ktor.http.LinkHeader;
import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class lo2 implements lb1 {
    public static final lo2 INSTANCE;
    private static final ww3 descriptor;

    static {
        lo2 lo2Var = new lo2();
        INSTANCE = lo2Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.MusicCarouselShelfRenderer.Header.MusicCarouselShelfBasicHeaderRenderer", lo2Var, 4);
        yd3Var.m11591j("strapline", false);
        yd3Var.m11591j(LinkHeader.Parameters.Title, false);
        yd3Var.m11591j("thumbnail", false);
        yd3Var.m11591j("moreContentButton", false);
        descriptor = yd3Var;
    }

    private lo2() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        vr3 vr3Var = vr3.INSTANCE;
        return new r42[]{BuiltinSerializersKt.m6900b(vr3Var), vr3Var, BuiltinSerializersKt.m6900b(ce4.INSTANCE), BuiltinSerializersKt.m6900b(C2537mt.INSTANCE)};
    }

    @Override // p000.r42
    public final mo2 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        boolean z = true;
        int i = 0;
        wr3 wr3Var = null;
        wr3 wr3Var2 = null;
        he4 he4Var = null;
        C2672pt c2672pt = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else if (iMo6241v == 0) {
                wr3Var = (wr3) p50VarMo3016c.mo3026n(ww3Var, 0, vr3.INSTANCE, wr3Var);
                i |= 1;
            } else if (iMo6241v == 1) {
                wr3Var2 = (wr3) p50VarMo3016c.mo3035x(ww3Var, 1, vr3.INSTANCE, wr3Var2);
                i |= 2;
            } else if (iMo6241v == 2) {
                he4Var = (he4) p50VarMo3016c.mo3026n(ww3Var, 2, ce4.INSTANCE, he4Var);
                i |= 4;
            } else {
                if (iMo6241v != 3) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                c2672pt = (C2672pt) p50VarMo3016c.mo3026n(ww3Var, 3, C2537mt.INSTANCE, c2672pt);
                i |= 8;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new mo2(i, wr3Var, wr3Var2, he4Var, c2672pt);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, mo2 mo2Var) {
        tr0Var.getClass();
        mo2Var.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        vr3 vr3Var = vr3.INSTANCE;
        q50VarMo10107c.mo9038i(ww3Var, 0, vr3Var, mo2Var.f10716a);
        ((y64) q50VarMo10107c).m11501y(ww3Var, 1, vr3Var, mo2Var.f10717b);
        q50VarMo10107c.mo9038i(ww3Var, 2, ce4.INSTANCE, mo2Var.f10718c);
        q50VarMo10107c.mo9038i(ww3Var, 3, C2537mt.INSTANCE, mo2Var.f10719d);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
