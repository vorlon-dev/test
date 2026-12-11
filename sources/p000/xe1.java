package p000;

import java.util.List;
import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class xe1 implements lb1 {
    public static final xe1 INSTANCE;
    private static final ww3 descriptor;

    static {
        xe1 xe1Var = new xe1();
        INSTANCE = xe1Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.GridRenderer", xe1Var, 3);
        yd3Var.m11591j("header", false);
        yd3Var.m11591j("items", false);
        yd3Var.m11591j("continuations", false);
        descriptor = yd3Var;
    }

    private xe1() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.lb1
    public final r42[] childSerializers() {
        w52[] w52VarArr = ef1.f4296d;
        return new r42[]{BuiltinSerializersKt.m6900b(ye1.INSTANCE), w52VarArr[1].getValue(), BuiltinSerializersKt.m6900b((r42) w52VarArr[2].getValue())};
    }

    @Override // p000.r42
    public final ef1 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        w52[] w52VarArr = ef1.f4296d;
        boolean z = true;
        int i = 0;
        bf1 bf1Var = null;
        List list = null;
        List list2 = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else if (iMo6241v == 0) {
                bf1Var = (bf1) p50VarMo3016c.mo3026n(ww3Var, 0, ye1.INSTANCE, bf1Var);
                i |= 1;
            } else if (iMo6241v == 1) {
                list = (List) p50VarMo3016c.mo3035x(ww3Var, 1, (r42) w52VarArr[1].getValue(), list);
                i |= 2;
            } else {
                if (iMo6241v != 2) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                list2 = (List) p50VarMo3016c.mo3026n(ww3Var, 2, (r42) w52VarArr[2].getValue(), list2);
                i |= 4;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new ef1(i, bf1Var, list, list2);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, ef1 ef1Var) {
        tr0Var.getClass();
        ef1Var.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        w52[] w52VarArr = ef1.f4296d;
        q50VarMo10107c.mo9038i(ww3Var, 0, ye1.INSTANCE, ef1Var.f4297a);
        ((y64) q50VarMo10107c).m11501y(ww3Var, 1, (r42) w52VarArr[1].getValue(), ef1Var.f4298b);
        q50VarMo10107c.mo9038i(ww3Var, 2, (r42) w52VarArr[2].getValue(), ef1Var.f4299c);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
