package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ui2 implements lb1 {
    public static final ui2 INSTANCE;
    private static final ww3 descriptor;

    static {
        ui2 ui2Var = new ui2();
        INSTANCE = ui2Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.Menu.MenuRenderer.Item.MenuNavigationItemRenderer", ui2Var, 3);
        yd3Var.m11591j("text", false);
        yd3Var.m11591j("icon", false);
        yd3Var.m11591j("navigationEndpoint", false);
        descriptor = yd3Var;
    }

    private ui2() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        return new r42[]{vr3.INSTANCE, cq1.INSTANCE, ur2.INSTANCE};
    }

    @Override // p000.r42
    public final vi2 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        boolean z = true;
        int i = 0;
        wr3 wr3Var = null;
        dq1 dq1Var = null;
        xr2 xr2Var = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else if (iMo6241v == 0) {
                wr3Var = (wr3) p50VarMo3016c.mo3035x(ww3Var, 0, vr3.INSTANCE, wr3Var);
                i |= 1;
            } else if (iMo6241v == 1) {
                dq1Var = (dq1) p50VarMo3016c.mo3035x(ww3Var, 1, cq1.INSTANCE, dq1Var);
                i |= 2;
            } else {
                if (iMo6241v != 2) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                xr2Var = (xr2) p50VarMo3016c.mo3035x(ww3Var, 2, ur2.INSTANCE, xr2Var);
                i |= 4;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new vi2(i, wr3Var, dq1Var, xr2Var);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, vi2 vi2Var) {
        tr0Var.getClass();
        vi2Var.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        y64 y64Var = (y64) q50VarMo10107c;
        y64Var.m11501y(ww3Var, 0, vr3.INSTANCE, vi2Var.f17718a);
        y64Var.m11501y(ww3Var, 1, cq1.INSTANCE, vi2Var.f17719b);
        y64Var.m11501y(ww3Var, 2, ur2.INSTANCE, vi2Var.f17720c);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
