package p000;

import io.ktor.http.LinkHeader;
import java.util.List;
import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class hd0 implements lb1 {
    public static final hd0 INSTANCE;
    private static final ww3 descriptor;

    static {
        hd0 hd0Var = new hd0();
        INSTANCE = hd0Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.body.CreatePlaylistBody", hd0Var, 4);
        yd3Var.m11591j("context", false);
        yd3Var.m11591j(LinkHeader.Parameters.Title, false);
        yd3Var.m11591j("privacyStatus", true);
        yd3Var.m11591j("videoIds", true);
        descriptor = yd3Var;
    }

    private hd0() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        r42 r42VarM6900b = BuiltinSerializersKt.m6900b((r42) id0.f7138e[3].getValue());
        e74 e74Var = e74.f4140a;
        return new r42[]{a80.INSTANCE, e74Var, e74Var, r42VarM6900b};
    }

    @Override // p000.r42
    public final id0 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        w52[] w52VarArr = id0.f7138e;
        boolean z = true;
        int i = 0;
        n80 n80Var = null;
        String strMo3021i = null;
        String strMo3021i2 = null;
        List list = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else if (iMo6241v == 0) {
                n80Var = (n80) p50VarMo3016c.mo3035x(ww3Var, 0, a80.INSTANCE, n80Var);
                i |= 1;
            } else if (iMo6241v == 1) {
                strMo3021i = p50VarMo3016c.mo3021i(ww3Var, 1);
                i |= 2;
            } else if (iMo6241v == 2) {
                strMo3021i2 = p50VarMo3016c.mo3021i(ww3Var, 2);
                i |= 4;
            } else {
                if (iMo6241v != 3) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                list = (List) p50VarMo3016c.mo3026n(ww3Var, 3, (r42) w52VarArr[3].getValue(), list);
                i |= 8;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new id0(i, n80Var, strMo3021i, strMo3021i2, list);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, id0 id0Var) {
        tr0Var.getClass();
        id0Var.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        w52[] w52VarArr = id0.f7138e;
        a80 a80Var = a80.INSTANCE;
        n80 n80Var = id0Var.f7139a;
        List list = id0Var.f7142d;
        String str = id0Var.f7141c;
        y64 y64Var = (y64) q50VarMo10107c;
        y64Var.m11501y(ww3Var, 0, a80Var, n80Var);
        y64Var.m11502z(ww3Var, 1, id0Var.f7140b);
        if (y64Var.mo9037d(ww3Var) || !nz1.m7903b(str, "PRIVATE")) {
            y64Var.m11502z(ww3Var, 2, str);
        }
        if (y64Var.mo9037d(ww3Var) || list != null) {
            y64Var.mo9038i(ww3Var, 3, (r42) w52VarArr[3].getValue(), list);
        }
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
