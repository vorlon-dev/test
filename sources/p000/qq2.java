package p000;

import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class qq2 implements lb1 {
    public static final qq2 INSTANCE;
    private static final ww3 descriptor;

    static {
        qq2 qq2Var = new qq2();
        INSTANCE = qq2Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.MusicShelfRenderer.Content", qq2Var, 2);
        yd3Var.m11591j("musicResponsiveListItemRenderer", false);
        yd3Var.m11591j("continuationItemRenderer", false);
        descriptor = yd3Var;
    }

    private qq2() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        return new r42[]{BuiltinSerializersKt.m6900b(zp2.INSTANCE), BuiltinSerializersKt.m6900b(b90.INSTANCE)};
    }

    @Override // p000.r42
    public final rq2 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        boolean z = true;
        int i = 0;
        oq2 oq2Var = null;
        l90 l90Var = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else if (iMo6241v == 0) {
                oq2Var = (oq2) p50VarMo3016c.mo3026n(ww3Var, 0, zp2.INSTANCE, oq2Var);
                i |= 1;
            } else {
                if (iMo6241v != 1) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                l90Var = (l90) p50VarMo3016c.mo3026n(ww3Var, 1, b90.INSTANCE, l90Var);
                i |= 2;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new rq2(i, oq2Var, l90Var);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, rq2 rq2Var) {
        tr0Var.getClass();
        rq2Var.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        q50VarMo10107c.mo9038i(ww3Var, 0, zp2.INSTANCE, rq2Var.f14945a);
        q50VarMo10107c.mo9038i(ww3Var, 1, b90.INSTANCE, rq2Var.f14946b);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
