package p000;

import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: renamed from: kr */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2432kr implements lb1 {
    public static final C2432kr INSTANCE;
    private static final ww3 descriptor;

    static {
        C2432kr c2432kr = new C2432kr();
        INSTANCE = c2432kr;
        yd3 yd3Var = new yd3("com.music.innertube.models.response.BrowseResponse.Header.Buttons", c2432kr, 1);
        yd3Var.m11591j("menuRenderer", false);
        descriptor = yd3Var;
    }

    private C2432kr() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        return new r42[]{BuiltinSerializersKt.m6900b(si2.INSTANCE)};
    }

    @Override // p000.r42
    public final C2484lr deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        boolean z = true;
        int i = 0;
        fj2 fj2Var = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else {
                if (iMo6241v != 0) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                fj2Var = (fj2) p50VarMo3016c.mo3026n(ww3Var, 0, si2.INSTANCE, fj2Var);
                i = 1;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new C2484lr(i, fj2Var);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, C2484lr c2484lr) {
        tr0Var.getClass();
        c2484lr.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        q50VarMo10107c.mo9038i(ww3Var, 0, si2.INSTANCE, c2484lr.f10145a);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
