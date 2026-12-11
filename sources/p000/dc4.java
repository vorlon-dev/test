package p000;

import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class dc4 implements lb1 {
    public static final dc4 INSTANCE;
    private static final ww3 descriptor;

    static {
        dc4 dc4Var = new dc4();
        INSTANCE = dc4Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.Tabs.Tab.TabRenderer.Content", dc4Var, 2);
        yd3Var.m11591j("sectionListRenderer", false);
        yd3Var.m11591j("musicQueueRenderer", false);
        descriptor = yd3Var;
    }

    private dc4() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        return new r42[]{BuiltinSerializersKt.m6900b(iv3.INSTANCE), BuiltinSerializersKt.m6900b(lp2.INSTANCE)};
    }

    @Override // p000.r42
    public final ec4 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        boolean z = true;
        int i = 0;
        tv3 tv3Var = null;
        sp2 sp2Var = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else if (iMo6241v == 0) {
                tv3Var = (tv3) p50VarMo3016c.mo3026n(ww3Var, 0, iv3.INSTANCE, tv3Var);
                i |= 1;
            } else {
                if (iMo6241v != 1) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                sp2Var = (sp2) p50VarMo3016c.mo3026n(ww3Var, 1, lp2.INSTANCE, sp2Var);
                i |= 2;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new ec4(i, tv3Var, sp2Var);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, ec4 ec4Var) {
        tr0Var.getClass();
        ec4Var.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        q50VarMo10107c.mo9038i(ww3Var, 0, iv3.INSTANCE, ec4Var.f4253a);
        q50VarMo10107c.mo9038i(ww3Var, 1, lp2.INSTANCE, ec4Var.f4254b);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
