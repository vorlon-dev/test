package p000;

import java.util.List;
import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class rb1 implements lb1 {
    public static final rb1 INSTANCE;
    private static final ww3 descriptor;

    static {
        rb1 rb1Var = new rb1();
        INSTANCE = rb1Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.body.GetQueueBody", rb1Var, 3);
        yd3Var.m11591j("context", false);
        yd3Var.m11591j("videoIds", false);
        yd3Var.m11591j("playlistId", false);
        descriptor = yd3Var;
    }

    private rb1() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        return new r42[]{a80.INSTANCE, BuiltinSerializersKt.m6900b((r42) sb1.f15319d[1].getValue()), BuiltinSerializersKt.m6900b(e74.f4140a)};
    }

    @Override // p000.r42
    public final sb1 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        w52[] w52VarArr = sb1.f15319d;
        boolean z = true;
        int i = 0;
        n80 n80Var = null;
        List list = null;
        String str = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else if (iMo6241v == 0) {
                n80Var = (n80) p50VarMo3016c.mo3035x(ww3Var, 0, a80.INSTANCE, n80Var);
                i |= 1;
            } else if (iMo6241v == 1) {
                list = (List) p50VarMo3016c.mo3026n(ww3Var, 1, (r42) w52VarArr[1].getValue(), list);
                i |= 2;
            } else {
                if (iMo6241v != 2) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                str = (String) p50VarMo3016c.mo3026n(ww3Var, 2, e74.f4140a, str);
                i |= 4;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new sb1(i, n80Var, str, list);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, sb1 sb1Var) {
        tr0Var.getClass();
        sb1Var.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        w52[] w52VarArr = sb1.f15319d;
        y64 y64Var = (y64) q50VarMo10107c;
        y64Var.m11501y(ww3Var, 0, a80.INSTANCE, sb1Var.f15320a);
        y64Var.mo9038i(ww3Var, 1, (r42) w52VarArr[1].getValue(), sb1Var.f15321b);
        y64Var.mo9038i(ww3Var, 2, e74.f4140a, sb1Var.f15322c);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
