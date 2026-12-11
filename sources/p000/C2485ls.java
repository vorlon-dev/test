package p000;

import java.util.List;
import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: renamed from: ls */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2485ls implements lb1 {
    public static final C2485ls INSTANCE;
    private static final ww3 descriptor;

    static {
        C2485ls c2485ls = new C2485ls();
        INSTANCE = c2485ls;
        yd3 yd3Var = new yd3("com.music.innertube.models.response.BrowseResponse.TwoColumnBrowseResultsRenderer", c2485ls, 2);
        yd3Var.m11591j("tabs", false);
        yd3Var.m11591j("secondaryContents", false);
        descriptor = yd3Var;
    }

    private C2485ls() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        return new r42[]{BuiltinSerializersKt.m6900b((r42) C2536ms.f10760c[0].getValue()), BuiltinSerializersKt.m6900b(C2380js.INSTANCE)};
    }

    @Override // p000.r42
    public final C2536ms deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        w52[] w52VarArr = C2536ms.f10760c;
        boolean z = true;
        int i = 0;
        List list = null;
        C2433ks c2433ks = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else if (iMo6241v == 0) {
                list = (List) p50VarMo3016c.mo3026n(ww3Var, 0, (r42) w52VarArr[0].getValue(), list);
                i |= 1;
            } else {
                if (iMo6241v != 1) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                c2433ks = (C2433ks) p50VarMo3016c.mo3026n(ww3Var, 1, C2380js.INSTANCE, c2433ks);
                i |= 2;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new C2536ms(i, list, c2433ks);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, C2536ms c2536ms) {
        tr0Var.getClass();
        c2536ms.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        q50VarMo10107c.mo9038i(ww3Var, 0, (r42) C2536ms.f10760c[0].getValue(), c2536ms.f10761a);
        q50VarMo10107c.mo9038i(ww3Var, 1, C2380js.INSTANCE, c2536ms.f10762b);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
