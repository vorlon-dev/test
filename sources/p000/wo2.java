package p000;

import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class wo2 implements lb1 {
    public static final wo2 INSTANCE;
    private static final ww3 descriptor;

    static {
        wo2 wo2Var = new wo2();
        INSTANCE = wo2Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.MusicEditablePlaylistDetailHeaderRenderer.Header", wo2Var, 2);
        yd3Var.m11591j("musicDetailHeaderRenderer", false);
        yd3Var.m11591j("musicResponsiveHeaderRenderer", false);
        descriptor = yd3Var;
    }

    private wo2() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        return new r42[]{BuiltinSerializersKt.m6900b(ro2.INSTANCE), BuiltinSerializersKt.m6900b(tp2.INSTANCE)};
    }

    @Override // p000.r42
    public final xo2 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        boolean z = true;
        int i = 0;
        so2 so2Var = null;
        yp2 yp2Var = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else if (iMo6241v == 0) {
                so2Var = (so2) p50VarMo3016c.mo3026n(ww3Var, 0, ro2.INSTANCE, so2Var);
                i |= 1;
            } else {
                if (iMo6241v != 1) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                yp2Var = (yp2) p50VarMo3016c.mo3026n(ww3Var, 1, tp2.INSTANCE, yp2Var);
                i |= 2;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new xo2(i, so2Var, yp2Var);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, xo2 xo2Var) {
        tr0Var.getClass();
        xo2Var.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        q50VarMo10107c.mo9038i(ww3Var, 0, ro2.INSTANCE, xo2Var.f19095a);
        q50VarMo10107c.mo9038i(ww3Var, 1, tp2.INSTANCE, xo2Var.f19096b);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
