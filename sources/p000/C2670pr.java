package p000;

import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: renamed from: pr */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2670pr implements lb1 {
    public static final C2670pr INSTANCE;
    private static final ww3 descriptor;

    static {
        C2670pr c2670pr = new C2670pr();
        INSTANCE = c2670pr;
        yd3 yd3Var = new yd3("com.music.innertube.models.response.BrowseResponse.Header.MusicImmersiveHeaderRenderer.SubscriptionButton2", c2670pr, 1);
        yd3Var.m11591j("subscribeButtonRenderer", false);
        descriptor = yd3Var;
    }

    private C2670pr() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        return new r42[]{BuiltinSerializersKt.m6900b(C2713qr.INSTANCE)};
    }

    @Override // p000.r42
    public final C2804sr deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        boolean z = true;
        int i = 0;
        C2756rr c2756rr = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else {
                if (iMo6241v != 0) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                c2756rr = (C2756rr) p50VarMo3016c.mo3026n(ww3Var, 0, C2713qr.INSTANCE, c2756rr);
                i = 1;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new C2804sr(i, c2756rr);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, C2804sr c2804sr) {
        tr0Var.getClass();
        c2804sr.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        q50VarMo10107c.mo9038i(ww3Var, 0, C2713qr.INSTANCE, c2804sr.f15653a);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
