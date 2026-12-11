package p000;

import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class bt2 implements lb1 {
    public static final bt2 INSTANCE;
    private static final ww3 descriptor;

    static {
        bt2 bt2Var = new bt2();
        INSTANCE = bt2Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.response.NextResponse.Contents", bt2Var, 2);
        yd3Var.m11591j("singleColumnMusicWatchNextResultsRenderer", false);
        yd3Var.m11591j("twoColumnWatchNextResults", false);
        descriptor = yd3Var;
    }

    private bt2() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        return new r42[]{BuiltinSerializersKt.m6900b(ct2.INSTANCE), BuiltinSerializersKt.m6900b(yy4.INSTANCE)};
    }

    @Override // p000.r42
    public final it2 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        boolean z = true;
        int i = 0;
        ht2 ht2Var = null;
        t05 t05Var = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else if (iMo6241v == 0) {
                ht2Var = (ht2) p50VarMo3016c.mo3026n(ww3Var, 0, ct2.INSTANCE, ht2Var);
                i |= 1;
            } else {
                if (iMo6241v != 1) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                t05Var = (t05) p50VarMo3016c.mo3026n(ww3Var, 1, yy4.INSTANCE, t05Var);
                i |= 2;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new it2(i, ht2Var, t05Var);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, it2 it2Var) {
        tr0Var.getClass();
        it2Var.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        q50VarMo10107c.mo9038i(ww3Var, 0, ct2.INSTANCE, it2Var.f7525a);
        q50VarMo10107c.mo9038i(ww3Var, 1, yy4.INSTANCE, it2Var.f7526b);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
