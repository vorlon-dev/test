package p000;

import io.ktor.http.LinkHeader;
import java.util.List;
import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class pq2 implements lb1 {
    public static final pq2 INSTANCE;
    private static final ww3 descriptor;

    static {
        pq2 pq2Var = new pq2();
        INSTANCE = pq2Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.MusicShelfRenderer", pq2Var, 5);
        yd3Var.m11591j(LinkHeader.Parameters.Title, false);
        yd3Var.m11591j("contents", false);
        yd3Var.m11591j("continuations", false);
        yd3Var.m11591j("bottomEndpoint", false);
        yd3Var.m11591j("moreContentButton", false);
        descriptor = yd3Var;
    }

    private pq2() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        w52[] w52VarArr = sq2.f15639f;
        return new r42[]{BuiltinSerializersKt.m6900b(vr3.INSTANCE), BuiltinSerializersKt.m6900b((r42) w52VarArr[1].getValue()), BuiltinSerializersKt.m6900b((r42) w52VarArr[2].getValue()), BuiltinSerializersKt.m6900b(ur2.INSTANCE), BuiltinSerializersKt.m6900b(C2537mt.INSTANCE)};
    }

    @Override // p000.r42
    public final sq2 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        w52[] w52VarArr = sq2.f15639f;
        boolean z = true;
        int i = 0;
        wr3 wr3Var = null;
        List list = null;
        List list2 = null;
        xr2 xr2Var = null;
        C2672pt c2672pt = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else if (iMo6241v == 0) {
                wr3Var = (wr3) p50VarMo3016c.mo3026n(ww3Var, 0, vr3.INSTANCE, wr3Var);
                i |= 1;
            } else if (iMo6241v == 1) {
                list = (List) p50VarMo3016c.mo3026n(ww3Var, 1, (r42) w52VarArr[1].getValue(), list);
                i |= 2;
            } else if (iMo6241v == 2) {
                list2 = (List) p50VarMo3016c.mo3026n(ww3Var, 2, (r42) w52VarArr[2].getValue(), list2);
                i |= 4;
            } else if (iMo6241v == 3) {
                xr2Var = (xr2) p50VarMo3016c.mo3026n(ww3Var, 3, ur2.INSTANCE, xr2Var);
                i |= 8;
            } else {
                if (iMo6241v != 4) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                c2672pt = (C2672pt) p50VarMo3016c.mo3026n(ww3Var, 4, C2537mt.INSTANCE, c2672pt);
                i |= 16;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new sq2(i, wr3Var, list, list2, xr2Var, c2672pt);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, sq2 sq2Var) {
        tr0Var.getClass();
        sq2Var.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        w52[] w52VarArr = sq2.f15639f;
        q50VarMo10107c.mo9038i(ww3Var, 0, vr3.INSTANCE, sq2Var.f15640a);
        q50VarMo10107c.mo9038i(ww3Var, 1, (r42) w52VarArr[1].getValue(), sq2Var.f15641b);
        q50VarMo10107c.mo9038i(ww3Var, 2, (r42) w52VarArr[2].getValue(), sq2Var.f15642c);
        q50VarMo10107c.mo9038i(ww3Var, 3, ur2.INSTANCE, sq2Var.f15643d);
        q50VarMo10107c.mo9038i(ww3Var, 4, C2537mt.INSTANCE, sq2Var.f15644e);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
