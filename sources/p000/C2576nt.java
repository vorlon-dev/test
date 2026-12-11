package p000;

import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: renamed from: nt */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2576nt implements lb1 {
    public static final C2576nt INSTANCE;
    private static final ww3 descriptor;

    static {
        C2576nt c2576nt = new C2576nt();
        INSTANCE = c2576nt;
        yd3 yd3Var = new yd3("com.music.innertube.models.Button.ButtonRenderer", c2576nt, 4);
        yd3Var.m11591j("text", false);
        yd3Var.m11591j("navigationEndpoint", false);
        yd3Var.m11591j("command", false);
        yd3Var.m11591j("icon", false);
        descriptor = yd3Var;
    }

    private C2576nt() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        ur2 ur2Var = ur2.INSTANCE;
        return new r42[]{vr3.INSTANCE, BuiltinSerializersKt.m6900b(ur2Var), BuiltinSerializersKt.m6900b(ur2Var), BuiltinSerializersKt.m6900b(cq1.INSTANCE)};
    }

    @Override // p000.r42
    public final C2627ot deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        boolean z = true;
        int i = 0;
        wr3 wr3Var = null;
        xr2 xr2Var = null;
        xr2 xr2Var2 = null;
        dq1 dq1Var = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else if (iMo6241v == 0) {
                wr3Var = (wr3) p50VarMo3016c.mo3035x(ww3Var, 0, vr3.INSTANCE, wr3Var);
                i |= 1;
            } else if (iMo6241v == 1) {
                xr2Var = (xr2) p50VarMo3016c.mo3026n(ww3Var, 1, ur2.INSTANCE, xr2Var);
                i |= 2;
            } else if (iMo6241v == 2) {
                xr2Var2 = (xr2) p50VarMo3016c.mo3026n(ww3Var, 2, ur2.INSTANCE, xr2Var2);
                i |= 4;
            } else {
                if (iMo6241v != 3) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                dq1Var = (dq1) p50VarMo3016c.mo3026n(ww3Var, 3, cq1.INSTANCE, dq1Var);
                i |= 8;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new C2627ot(i, wr3Var, xr2Var, xr2Var2, dq1Var);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, C2627ot c2627ot) {
        tr0Var.getClass();
        c2627ot.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        y64 y64Var = (y64) q50VarMo10107c;
        y64Var.m11501y(ww3Var, 0, vr3.INSTANCE, c2627ot.f12895a);
        ur2 ur2Var = ur2.INSTANCE;
        y64Var.mo9038i(ww3Var, 1, ur2Var, c2627ot.f12896b);
        y64Var.mo9038i(ww3Var, 2, ur2Var, c2627ot.f12897c);
        y64Var.mo9038i(ww3Var, 3, cq1.INSTANCE, c2627ot.f12898d);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
