package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class rc4 implements lb1 {
    public static final rc4 INSTANCE;
    private static final ww3 descriptor;

    static {
        rc4 rc4Var = new rc4();
        INSTANCE = rc4Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.TasteSignals", rc4Var, 3);
        yd3Var.m11591j("videoId", false);
        yd3Var.m11591j("genres", true);
        yd3Var.m11591j("moodTags", true);
        descriptor = yd3Var;
    }

    private rc4() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.lb1
    public final r42[] childSerializers() {
        w52[] w52VarArr = sc4.f15355d;
        return new r42[]{e74.f4140a, w52VarArr[1].getValue(), w52VarArr[2].getValue()};
    }

    @Override // p000.r42
    public final sc4 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        w52[] w52VarArr = sc4.f15355d;
        boolean z = true;
        int i = 0;
        String strMo3021i = null;
        List list = null;
        List list2 = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else if (iMo6241v == 0) {
                strMo3021i = p50VarMo3016c.mo3021i(ww3Var, 0);
                i |= 1;
            } else if (iMo6241v == 1) {
                list = (List) p50VarMo3016c.mo3035x(ww3Var, 1, (r42) w52VarArr[1].getValue(), list);
                i |= 2;
            } else {
                if (iMo6241v != 2) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                list2 = (List) p50VarMo3016c.mo3035x(ww3Var, 2, (r42) w52VarArr[2].getValue(), list2);
                i |= 4;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new sc4(i, strMo3021i, list, list2);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, sc4 sc4Var) {
        tr0Var.getClass();
        sc4Var.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        w52[] w52VarArr = sc4.f15355d;
        String str = sc4Var.f15356a;
        List list = sc4Var.f15358c;
        List list2 = sc4Var.f15357b;
        y64 y64Var = (y64) q50VarMo10107c;
        y64Var.m11502z(ww3Var, 0, str);
        boolean zMo9037d = y64Var.mo9037d(ww3Var);
        mr0 mr0Var = mr0.f10746a;
        if (zMo9037d || !nz1.m7903b(list2, mr0Var)) {
            y64Var.m11501y(ww3Var, 1, (r42) w52VarArr[1].getValue(), list2);
        }
        if (y64Var.mo9037d(ww3Var) || !nz1.m7903b(list, mr0Var)) {
            y64Var.m11501y(ww3Var, 2, (r42) w52VarArr[2].getValue(), list);
        }
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
