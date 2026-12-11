package p000;

import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class em4 implements lb1 {
    public static final em4 INSTANCE;
    private static final ww3 descriptor;

    static {
        em4 em4Var = new em4();
        INSTANCE = em4Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.TwoColumnBrowseResultsRenderer.SectionListRenderer.Content", em4Var, 2);
        yd3Var.m11591j("musicPlaylistShelfRenderer", false);
        yd3Var.m11591j("musicShelfRenderer", false);
        descriptor = yd3Var;
    }

    private em4() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        return new r42[]{BuiltinSerializersKt.m6900b(jp2.INSTANCE), BuiltinSerializersKt.m6900b(pq2.INSTANCE)};
    }

    @Override // p000.r42
    public final fm4 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        boolean z = true;
        int i = 0;
        kp2 kp2Var = null;
        sq2 sq2Var = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else if (iMo6241v == 0) {
                kp2Var = (kp2) p50VarMo3016c.mo3026n(ww3Var, 0, jp2.INSTANCE, kp2Var);
                i |= 1;
            } else {
                if (iMo6241v != 1) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                sq2Var = (sq2) p50VarMo3016c.mo3026n(ww3Var, 1, pq2.INSTANCE, sq2Var);
                i |= 2;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new fm4(i, kp2Var, sq2Var);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, fm4 fm4Var) {
        tr0Var.getClass();
        fm4Var.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        q50VarMo10107c.mo9038i(ww3Var, 0, jp2.INSTANCE, fm4Var.f5139a);
        q50VarMo10107c.mo9038i(ww3Var, 1, pq2.INSTANCE, fm4Var.f5140b);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
