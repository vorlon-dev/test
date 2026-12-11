package p000;

import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class bp2 implements lb1 {
    public static final bp2 INSTANCE;
    private static final ww3 descriptor;

    static {
        bp2 bp2Var = new bp2();
        INSTANCE = bp2Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.MusicNavigationButtonRenderer", bp2Var, 4);
        yd3Var.m11591j("buttonText", false);
        yd3Var.m11591j("solid", false);
        yd3Var.m11591j("iconStyle", false);
        yd3Var.m11591j("clickCommand", false);
        descriptor = yd3Var;
    }

    private bp2() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        return new r42[]{vr3.INSTANCE, BuiltinSerializersKt.m6900b(ep2.INSTANCE), BuiltinSerializersKt.m6900b(cp2.INSTANCE), ur2.INSTANCE};
    }

    @Override // p000.r42
    public final gp2 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        boolean z = true;
        int i = 0;
        wr3 wr3Var = null;
        fp2 fp2Var = null;
        dp2 dp2Var = null;
        xr2 xr2Var = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else if (iMo6241v == 0) {
                wr3Var = (wr3) p50VarMo3016c.mo3035x(ww3Var, 0, vr3.INSTANCE, wr3Var);
                i |= 1;
            } else if (iMo6241v == 1) {
                fp2Var = (fp2) p50VarMo3016c.mo3026n(ww3Var, 1, ep2.INSTANCE, fp2Var);
                i |= 2;
            } else if (iMo6241v == 2) {
                dp2Var = (dp2) p50VarMo3016c.mo3026n(ww3Var, 2, cp2.INSTANCE, dp2Var);
                i |= 4;
            } else {
                if (iMo6241v != 3) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                xr2Var = (xr2) p50VarMo3016c.mo3035x(ww3Var, 3, ur2.INSTANCE, xr2Var);
                i |= 8;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new gp2(i, wr3Var, fp2Var, dp2Var, xr2Var);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, gp2 gp2Var) {
        tr0Var.getClass();
        gp2Var.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        y64 y64Var = (y64) q50VarMo10107c;
        y64Var.m11501y(ww3Var, 0, vr3.INSTANCE, gp2Var.f6057a);
        y64Var.mo9038i(ww3Var, 1, ep2.INSTANCE, gp2Var.f6058b);
        y64Var.mo9038i(ww3Var, 2, cp2.INSTANCE, gp2Var.f6059c);
        y64Var.m11501y(ww3Var, 3, ur2.INSTANCE, gp2Var.f6060d);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
