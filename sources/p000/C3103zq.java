package p000;

import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: renamed from: zq */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C3103zq implements lb1 {
    public static final C3103zq INSTANCE;
    private static final ww3 descriptor;

    static {
        C3103zq c3103zq = new C3103zq();
        INSTANCE = c3103zq;
        yd3 yd3Var = new yd3("com.music.innertube.models.response.BrowseResponse.Contents", c3103zq, 3);
        yd3Var.m11591j("singleColumnBrowseResultsRenderer", false);
        yd3Var.m11591j("sectionListRenderer", false);
        yd3Var.m11591j("twoColumnBrowseResultsRenderer", false);
        descriptor = yd3Var;
    }

    private C3103zq() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        return new r42[]{BuiltinSerializersKt.m6900b(ac4.INSTANCE), BuiltinSerializersKt.m6900b(iv3.INSTANCE), BuiltinSerializersKt.m6900b(C2485ls.INSTANCE)};
    }

    @Override // p000.r42
    public final C0442ar deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        boolean z = true;
        int i = 0;
        hc4 hc4Var = null;
        tv3 tv3Var = null;
        C2536ms c2536ms = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else if (iMo6241v == 0) {
                hc4Var = (hc4) p50VarMo3016c.mo3026n(ww3Var, 0, ac4.INSTANCE, hc4Var);
                i |= 1;
            } else if (iMo6241v == 1) {
                tv3Var = (tv3) p50VarMo3016c.mo3026n(ww3Var, 1, iv3.INSTANCE, tv3Var);
                i |= 2;
            } else {
                if (iMo6241v != 2) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                c2536ms = (C2536ms) p50VarMo3016c.mo3026n(ww3Var, 2, C2485ls.INSTANCE, c2536ms);
                i |= 4;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new C0442ar(i, hc4Var, tv3Var, c2536ms);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, C0442ar c0442ar) {
        tr0Var.getClass();
        c0442ar.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        q50VarMo10107c.mo9038i(ww3Var, 0, ac4.INSTANCE, c0442ar.f1061a);
        q50VarMo10107c.mo9038i(ww3Var, 1, iv3.INSTANCE, c0442ar.f1062b);
        q50VarMo10107c.mo9038i(ww3Var, 2, C2485ls.INSTANCE, c0442ar.f1063c);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
