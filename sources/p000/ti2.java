package p000;

import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ti2 implements lb1 {
    public static final ti2 INSTANCE;
    private static final ww3 descriptor;

    static {
        ti2 ti2Var = new ti2();
        INSTANCE = ti2Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.Menu.MenuRenderer.Item", ti2Var, 3);
        yd3Var.m11591j("menuNavigationItemRenderer", false);
        yd3Var.m11591j("menuServiceItemRenderer", false);
        yd3Var.m11591j("toggleMenuServiceItemRenderer", false);
        descriptor = yd3Var;
    }

    private ti2() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        return new r42[]{BuiltinSerializersKt.m6900b(ui2.INSTANCE), BuiltinSerializersKt.m6900b(wi2.INSTANCE), BuiltinSerializersKt.m6900b(yi2.INSTANCE)};
    }

    @Override // p000.r42
    public final aj2 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        boolean z = true;
        int i = 0;
        vi2 vi2Var = null;
        xi2 xi2Var = null;
        zi2 zi2Var = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else if (iMo6241v == 0) {
                vi2Var = (vi2) p50VarMo3016c.mo3026n(ww3Var, 0, ui2.INSTANCE, vi2Var);
                i |= 1;
            } else if (iMo6241v == 1) {
                xi2Var = (xi2) p50VarMo3016c.mo3026n(ww3Var, 1, wi2.INSTANCE, xi2Var);
                i |= 2;
            } else {
                if (iMo6241v != 2) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                zi2Var = (zi2) p50VarMo3016c.mo3026n(ww3Var, 2, yi2.INSTANCE, zi2Var);
                i |= 4;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new aj2(i, vi2Var, xi2Var, zi2Var);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, aj2 aj2Var) {
        tr0Var.getClass();
        aj2Var.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        q50VarMo10107c.mo9038i(ww3Var, 0, ui2.INSTANCE, aj2Var.f388a);
        q50VarMo10107c.mo9038i(ww3Var, 1, wi2.INSTANCE, aj2Var.f389b);
        q50VarMo10107c.mo9038i(ww3Var, 2, yi2.INSTANCE, aj2Var.f390c);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
