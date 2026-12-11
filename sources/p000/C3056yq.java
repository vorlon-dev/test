package p000;

import java.util.List;
import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: renamed from: yq */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C3056yq implements lb1 {
    public static final C3056yq INSTANCE;
    private static final ww3 descriptor;

    static {
        C3056yq c3056yq = new C3056yq();
        INSTANCE = c3056yq;
        yd3 yd3Var = new yd3("com.music.innertube.models.response.BrowseResponse", c3056yq, 7);
        yd3Var.m11591j("contents", false);
        yd3Var.m11591j("continuationContents", false);
        yd3Var.m11591j("onResponseReceivedActions", false);
        yd3Var.m11591j("header", false);
        yd3Var.m11591j("microformat", false);
        yd3Var.m11591j("responseContext", false);
        yd3Var.m11591j("background", false);
        descriptor = yd3Var;
    }

    private C3056yq() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        return new r42[]{BuiltinSerializersKt.m6900b(C3103zq.INSTANCE), BuiltinSerializersKt.m6900b(C0490br.INSTANCE), BuiltinSerializersKt.m6900b((r42) C2575ns.f11340h[2].getValue()), BuiltinSerializersKt.m6900b(C2379jr.INSTANCE), BuiltinSerializersKt.m6900b(C0491bs.INSTANCE), dp3.INSTANCE, BuiltinSerializersKt.m6900b(ce4.INSTANCE)};
    }

    @Override // p000.r42
    public final C2575ns deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        w52[] w52VarArr = C2575ns.f11340h;
        C2575ns c2575ns = null;
        boolean z = true;
        int i = 0;
        C0442ar c0442ar = null;
        C2127ir c2127ir = null;
        List list = null;
        C0443as c0443as = null;
        C1399es c1399es = null;
        jp3 jp3Var = null;
        he4 he4Var = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            switch (iMo6241v) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    c0442ar = (C0442ar) p50VarMo3016c.mo3026n(ww3Var, 0, C3103zq.INSTANCE, c0442ar);
                    i |= 1;
                    break;
                case 1:
                    c2127ir = (C2127ir) p50VarMo3016c.mo3026n(ww3Var, 1, C0490br.INSTANCE, c2127ir);
                    i |= 2;
                    break;
                case 2:
                    list = (List) p50VarMo3016c.mo3026n(ww3Var, 2, (r42) w52VarArr[2].getValue(), list);
                    i |= 4;
                    break;
                case 3:
                    c0443as = (C0443as) p50VarMo3016c.mo3026n(ww3Var, 3, C2379jr.INSTANCE, c0443as);
                    i |= 8;
                    break;
                case 4:
                    c1399es = (C1399es) p50VarMo3016c.mo3026n(ww3Var, 4, C0491bs.INSTANCE, c1399es);
                    i |= 16;
                    break;
                case 5:
                    jp3Var = (jp3) p50VarMo3016c.mo3035x(ww3Var, 5, dp3.INSTANCE, jp3Var);
                    i |= 32;
                    break;
                case 6:
                    he4Var = (he4) p50VarMo3016c.mo3026n(ww3Var, 6, ce4.INSTANCE, he4Var);
                    i |= 64;
                    break;
                default:
                    C0522cg.m1946f(iMo6241v);
                    return c2575ns;
            }
            c2575ns = null;
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new C2575ns(i, c0442ar, c2127ir, list, c0443as, c1399es, jp3Var, he4Var);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, C2575ns c2575ns) {
        tr0Var.getClass();
        c2575ns.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        w52[] w52VarArr = C2575ns.f11340h;
        q50VarMo10107c.mo9038i(ww3Var, 0, C3103zq.INSTANCE, c2575ns.f11341a);
        q50VarMo10107c.mo9038i(ww3Var, 1, C0490br.INSTANCE, c2575ns.f11342b);
        q50VarMo10107c.mo9038i(ww3Var, 2, (r42) w52VarArr[2].getValue(), c2575ns.f11343c);
        q50VarMo10107c.mo9038i(ww3Var, 3, C2379jr.INSTANCE, c2575ns.f11344d);
        q50VarMo10107c.mo9038i(ww3Var, 4, C0491bs.INSTANCE, c2575ns.f11345e);
        ((y64) q50VarMo10107c).m11501y(ww3Var, 5, dp3.INSTANCE, c2575ns.f11346f);
        q50VarMo10107c.mo9038i(ww3Var, 6, ce4.INSTANCE, c2575ns.f11347g);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
