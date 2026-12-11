package p000;

import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class fe4 implements lb1 {
    public static final fe4 INSTANCE;
    private static final ww3 descriptor;

    static {
        fe4 fe4Var = new fe4();
        INSTANCE = fe4Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.ThumbnailRenderer.MusicThumbnailRenderer", fe4Var, 3);
        yd3Var.m11591j("thumbnail", false);
        yd3Var.m11591j("thumbnailCrop", false);
        yd3Var.m11591j("thumbnailScale", false);
        descriptor = yd3Var;
    }

    private fe4() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        e74 e74Var = e74.f4140a;
        return new r42[]{ie4.INSTANCE, BuiltinSerializersKt.m6900b(e74Var), BuiltinSerializersKt.m6900b(e74Var)};
    }

    @Override // p000.r42
    public final ge4 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        boolean z = true;
        int i = 0;
        je4 je4Var = null;
        String str = null;
        String str2 = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else if (iMo6241v == 0) {
                je4Var = (je4) p50VarMo3016c.mo3035x(ww3Var, 0, ie4.INSTANCE, je4Var);
                i |= 1;
            } else if (iMo6241v == 1) {
                str = (String) p50VarMo3016c.mo3026n(ww3Var, 1, e74.f4140a, str);
                i |= 2;
            } else {
                if (iMo6241v != 2) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                str2 = (String) p50VarMo3016c.mo3026n(ww3Var, 2, e74.f4140a, str2);
                i |= 4;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new ge4(i, je4Var, str, str2);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, ge4 ge4Var) {
        tr0Var.getClass();
        ge4Var.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        y64 y64Var = (y64) q50VarMo10107c;
        y64Var.m11501y(ww3Var, 0, ie4.INSTANCE, ge4Var.f5831a);
        e74 e74Var = e74.f4140a;
        y64Var.mo9038i(ww3Var, 1, e74Var, ge4Var.f5832b);
        y64Var.mo9038i(ww3Var, 2, e74Var, ge4Var.f5833c);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
