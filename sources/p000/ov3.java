package p000;

import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ov3 implements lb1 {
    public static final ov3 INSTANCE;
    private static final ww3 descriptor;

    static {
        ov3 ov3Var = new ov3();
        INSTANCE = ov3Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.SectionListRenderer.Header.ChipCloudRenderer.Chip.ChipCloudChipRenderer", ov3Var, 5);
        yd3Var.m11591j("isSelected", false);
        yd3Var.m11591j("navigationEndpoint", false);
        yd3Var.m11591j("onDeselectedCommand", true);
        yd3Var.m11591j("text", false);
        yd3Var.m11591j("uniqueId", false);
        descriptor = yd3Var;
    }

    private ov3() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        ur2 ur2Var = ur2.INSTANCE;
        return new r42[]{C0489bq.f1675a, ur2Var, BuiltinSerializersKt.m6900b(ur2Var), BuiltinSerializersKt.m6900b(vr3.INSTANCE), BuiltinSerializersKt.m6900b(e74.f4140a)};
    }

    @Override // p000.r42
    public final pv3 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        boolean z = true;
        int i = 0;
        boolean zMo3011B = false;
        xr2 xr2Var = null;
        xr2 xr2Var2 = null;
        wr3 wr3Var = null;
        String str = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else if (iMo6241v == 0) {
                zMo3011B = p50VarMo3016c.mo3011B(ww3Var, 0);
                i |= 1;
            } else if (iMo6241v == 1) {
                xr2Var = (xr2) p50VarMo3016c.mo3035x(ww3Var, 1, ur2.INSTANCE, xr2Var);
                i |= 2;
            } else if (iMo6241v == 2) {
                xr2Var2 = (xr2) p50VarMo3016c.mo3026n(ww3Var, 2, ur2.INSTANCE, xr2Var2);
                i |= 4;
            } else if (iMo6241v == 3) {
                wr3Var = (wr3) p50VarMo3016c.mo3026n(ww3Var, 3, vr3.INSTANCE, wr3Var);
                i |= 8;
            } else {
                if (iMo6241v != 4) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                str = (String) p50VarMo3016c.mo3026n(ww3Var, 4, e74.f4140a, str);
                i |= 16;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new pv3(i, zMo3011B, xr2Var, xr2Var2, wr3Var, str);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, pv3 pv3Var) {
        tr0Var.getClass();
        pv3Var.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        boolean z = pv3Var.f13709a;
        xr2 xr2Var = pv3Var.f13711c;
        y64 y64Var = (y64) q50VarMo10107c;
        y64Var.m11495s(ww3Var, 0, z);
        ur2 ur2Var = ur2.INSTANCE;
        y64Var.m11501y(ww3Var, 1, ur2Var, pv3Var.f13710b);
        if (y64Var.mo9037d(ww3Var) || xr2Var != null) {
            y64Var.mo9038i(ww3Var, 2, ur2Var, xr2Var);
        }
        y64Var.mo9038i(ww3Var, 3, vr3.INSTANCE, pv3Var.f13712d);
        y64Var.mo9038i(ww3Var, 4, e74.f4140a, pv3Var.f13713e);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
