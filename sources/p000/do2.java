package p000;

import io.ktor.http.LinkHeader;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class do2 implements lb1 {
    public static final do2 INSTANCE;
    private static final ww3 descriptor;

    static {
        do2 do2Var = new do2();
        INSTANCE = do2Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.MusicCardShelfRenderer.Header.MusicCardShelfHeaderBasicRenderer", do2Var, 1);
        yd3Var.m11591j(LinkHeader.Parameters.Title, false);
        descriptor = yd3Var;
    }

    private do2() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        return new r42[]{vr3.INSTANCE};
    }

    @Override // p000.r42
    public final eo2 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        boolean z = true;
        int i = 0;
        wr3 wr3Var = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else {
                if (iMo6241v != 0) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                wr3Var = (wr3) p50VarMo3016c.mo3035x(ww3Var, 0, vr3.INSTANCE, wr3Var);
                i = 1;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new eo2(i, wr3Var);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, eo2 eo2Var) {
        tr0Var.getClass();
        eo2Var.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        ((y64) q50VarMo10107c).m11501y(ww3Var, 0, vr3.INSTANCE, eo2Var.f4496a);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
