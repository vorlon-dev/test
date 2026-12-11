package p000;

import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a05 implements lb1 {
    public static final a05 INSTANCE;
    private static final ww3 descriptor;

    static {
        a05 a05Var = new a05();
        INSTANCE = a05Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.YouTubeDataPage.Contents.TwoColumnWatchNextResults.Results.Results.Content.VideoSecondaryInfoRenderer", a05Var, 2);
        yd3Var.m11591j("owner", true);
        yd3Var.m11591j("attributedDescription", true);
        descriptor = yd3Var;
    }

    private a05() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        return new r42[]{BuiltinSerializersKt.m6900b(d05.INSTANCE), BuiltinSerializersKt.m6900b(b05.INSTANCE)};
    }

    @Override // p000.r42
    public final p05 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        boolean z = true;
        int i = 0;
        o05 o05Var = null;
        c05 c05Var = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else if (iMo6241v == 0) {
                o05Var = (o05) p50VarMo3016c.mo3026n(ww3Var, 0, d05.INSTANCE, o05Var);
                i |= 1;
            } else {
                if (iMo6241v != 1) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                c05Var = (c05) p50VarMo3016c.mo3026n(ww3Var, 1, b05.INSTANCE, c05Var);
                i |= 2;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new p05(i, o05Var, c05Var);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, p05 p05Var) {
        tr0Var.getClass();
        p05Var.getClass();
        c05 c05Var = p05Var.f13052b;
        o05 o05Var = p05Var.f13051a;
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        if (q50VarMo10107c.mo9037d(ww3Var) || o05Var != null) {
            q50VarMo10107c.mo9038i(ww3Var, 0, d05.INSTANCE, o05Var);
        }
        if (q50VarMo10107c.mo9037d(ww3Var) || c05Var != null) {
            q50VarMo10107c.mo9038i(ww3Var, 1, b05.INSTANCE, c05Var);
        }
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
