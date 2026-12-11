package p000;

import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ce4 implements lb1 {
    public static final ce4 INSTANCE;
    private static final ww3 descriptor;

    static {
        ce4 ce4Var = new ce4();
        INSTANCE = ce4Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.ThumbnailRenderer", ce4Var, 3);
        yd3Var.m11591j("musicThumbnailRenderer", false);
        yd3Var.m11592k(new u80(new String[]{"croppedSquareThumbnailRenderer"}, 3));
        yd3Var.m11591j("musicAnimatedThumbnailRenderer", false);
        yd3Var.m11591j("croppedSquareThumbnailRenderer", false);
        descriptor = yd3Var;
    }

    private ce4() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        fe4 fe4Var = fe4.INSTANCE;
        return new r42[]{BuiltinSerializersKt.m6900b(fe4Var), BuiltinSerializersKt.m6900b(de4.INSTANCE), BuiltinSerializersKt.m6900b(fe4Var)};
    }

    @Override // p000.r42
    public final he4 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        boolean z = true;
        int i = 0;
        ge4 ge4Var = null;
        ee4 ee4Var = null;
        ge4 ge4Var2 = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else if (iMo6241v == 0) {
                ge4Var = (ge4) p50VarMo3016c.mo3026n(ww3Var, 0, fe4.INSTANCE, ge4Var);
                i |= 1;
            } else if (iMo6241v == 1) {
                ee4Var = (ee4) p50VarMo3016c.mo3026n(ww3Var, 1, de4.INSTANCE, ee4Var);
                i |= 2;
            } else {
                if (iMo6241v != 2) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                ge4Var2 = (ge4) p50VarMo3016c.mo3026n(ww3Var, 2, fe4.INSTANCE, ge4Var2);
                i |= 4;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new he4(i, ge4Var, ee4Var, ge4Var2);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, he4 he4Var) {
        tr0Var.getClass();
        he4Var.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        fe4 fe4Var = fe4.INSTANCE;
        q50VarMo10107c.mo9038i(ww3Var, 0, fe4Var, he4Var.f6576a);
        q50VarMo10107c.mo9038i(ww3Var, 1, de4.INSTANCE, he4Var.f6577b);
        q50VarMo10107c.mo9038i(ww3Var, 2, fe4Var, he4Var.f6578c);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
