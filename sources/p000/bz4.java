package p000;

import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class bz4 implements lb1 {
    public static final bz4 INSTANCE;
    private static final ww3 descriptor;

    static {
        bz4 bz4Var = new bz4();
        INSTANCE = bz4Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.YouTubeDataPage.Contents.TwoColumnWatchNextResults.Results.Results.Content", bz4Var, 4);
        yd3Var.m11591j("videoPrimaryInfoRenderer", true);
        yd3Var.m11591j("videoSecondaryInfoRenderer", true);
        yd3Var.m11591j("itemSectionRenderer", true);
        yd3Var.m11591j("continuationItemRenderer", true);
        descriptor = yd3Var;
    }

    private bz4() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        return new r42[]{BuiltinSerializersKt.m6900b(mz4.INSTANCE), BuiltinSerializersKt.m6900b(a05.INSTANCE), BuiltinSerializersKt.m6900b(cz4.INSTANCE), BuiltinSerializersKt.m6900b(ez4.INSTANCE)};
    }

    @Override // p000.r42
    public final q05 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        boolean z = true;
        int i = 0;
        zz4 zz4Var = null;
        p05 p05Var = null;
        lz4 lz4Var = null;
        jz4 jz4Var = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else if (iMo6241v == 0) {
                zz4Var = (zz4) p50VarMo3016c.mo3026n(ww3Var, 0, mz4.INSTANCE, zz4Var);
                i |= 1;
            } else if (iMo6241v == 1) {
                p05Var = (p05) p50VarMo3016c.mo3026n(ww3Var, 1, a05.INSTANCE, p05Var);
                i |= 2;
            } else if (iMo6241v == 2) {
                lz4Var = (lz4) p50VarMo3016c.mo3026n(ww3Var, 2, cz4.INSTANCE, lz4Var);
                i |= 4;
            } else {
                if (iMo6241v != 3) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                jz4Var = (jz4) p50VarMo3016c.mo3026n(ww3Var, 3, ez4.INSTANCE, jz4Var);
                i |= 8;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new q05(i, zz4Var, p05Var, lz4Var, jz4Var);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, q05 q05Var) {
        tr0Var.getClass();
        q05Var.getClass();
        jz4 jz4Var = q05Var.f13797d;
        lz4 lz4Var = q05Var.f13796c;
        p05 p05Var = q05Var.f13795b;
        zz4 zz4Var = q05Var.f13794a;
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        if (q50VarMo10107c.mo9037d(ww3Var) || zz4Var != null) {
            q50VarMo10107c.mo9038i(ww3Var, 0, mz4.INSTANCE, zz4Var);
        }
        if (q50VarMo10107c.mo9037d(ww3Var) || p05Var != null) {
            q50VarMo10107c.mo9038i(ww3Var, 1, a05.INSTANCE, p05Var);
        }
        if (q50VarMo10107c.mo9037d(ww3Var) || lz4Var != null) {
            q50VarMo10107c.mo9038i(ww3Var, 2, cz4.INSTANCE, lz4Var);
        }
        if (q50VarMo10107c.mo9037d(ww3Var) || jz4Var != null) {
            q50VarMo10107c.mo9038i(ww3Var, 3, ez4.INSTANCE, jz4Var);
        }
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
