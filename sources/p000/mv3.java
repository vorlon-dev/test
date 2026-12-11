package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class mv3 implements lb1 {
    public static final mv3 INSTANCE;
    private static final ww3 descriptor;

    static {
        mv3 mv3Var = new mv3();
        INSTANCE = mv3Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.SectionListRenderer.Header.ChipCloudRenderer", mv3Var, 1);
        yd3Var.m11591j("chips", false);
        descriptor = yd3Var;
    }

    private mv3() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.lb1
    public final r42[] childSerializers() {
        return new r42[]{rv3.f15038b[0].getValue()};
    }

    @Override // p000.r42
    public final rv3 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        w52[] w52VarArr = rv3.f15038b;
        boolean z = true;
        int i = 0;
        List list = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else {
                if (iMo6241v != 0) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                list = (List) p50VarMo3016c.mo3035x(ww3Var, 0, (r42) w52VarArr[0].getValue(), list);
                i = 1;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new rv3(i, list);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, rv3 rv3Var) {
        tr0Var.getClass();
        rv3Var.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        ((y64) q50VarMo10107c).m11501y(ww3Var, 0, (r42) rv3.f15038b[0].getValue(), rv3Var.f15039a);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
