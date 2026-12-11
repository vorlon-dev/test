package p000;

import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: renamed from: jr */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2379jr implements lb1 {
    public static final C2379jr INSTANCE;
    private static final ww3 descriptor;

    static {
        C2379jr c2379jr = new C2379jr();
        INSTANCE = c2379jr;
        yd3 yd3Var = new yd3("com.music.innertube.models.response.BrowseResponse.Header", c2379jr, 5);
        yd3Var.m11591j("musicImmersiveHeaderRenderer", false);
        yd3Var.m11591j("musicDetailHeaderRenderer", false);
        yd3Var.m11591j("musicEditablePlaylistDetailHeaderRenderer", false);
        yd3Var.m11591j("musicVisualHeaderRenderer", false);
        yd3Var.m11591j("musicHeaderRenderer", false);
        descriptor = yd3Var;
    }

    private C2379jr() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        return new r42[]{BuiltinSerializersKt.m6900b(C2625or.INSTANCE), BuiltinSerializersKt.m6900b(ro2.INSTANCE), BuiltinSerializersKt.m6900b(to2.INSTANCE), BuiltinSerializersKt.m6900b(C3057yr.INSTANCE), BuiltinSerializersKt.m6900b(C2535mr.INSTANCE)};
    }

    @Override // p000.r42
    public final C0443as deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        boolean z = true;
        int i = 0;
        C2844tr c2844tr = null;
        so2 so2Var = null;
        yo2 yo2Var = null;
        C3104zr c3104zr = null;
        C2574nr c2574nr = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else if (iMo6241v == 0) {
                c2844tr = (C2844tr) p50VarMo3016c.mo3026n(ww3Var, 0, C2625or.INSTANCE, c2844tr);
                i |= 1;
            } else if (iMo6241v == 1) {
                so2Var = (so2) p50VarMo3016c.mo3026n(ww3Var, 1, ro2.INSTANCE, so2Var);
                i |= 2;
            } else if (iMo6241v == 2) {
                yo2Var = (yo2) p50VarMo3016c.mo3026n(ww3Var, 2, to2.INSTANCE, yo2Var);
                i |= 4;
            } else if (iMo6241v == 3) {
                c3104zr = (C3104zr) p50VarMo3016c.mo3026n(ww3Var, 3, C3057yr.INSTANCE, c3104zr);
                i |= 8;
            } else {
                if (iMo6241v != 4) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                c2574nr = (C2574nr) p50VarMo3016c.mo3026n(ww3Var, 4, C2535mr.INSTANCE, c2574nr);
                i |= 16;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new C0443as(i, c2844tr, so2Var, yo2Var, c3104zr, c2574nr);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, C0443as c0443as) {
        tr0Var.getClass();
        c0443as.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        q50VarMo10107c.mo9038i(ww3Var, 0, C2625or.INSTANCE, c0443as.f1065a);
        q50VarMo10107c.mo9038i(ww3Var, 1, ro2.INSTANCE, c0443as.f1066b);
        q50VarMo10107c.mo9038i(ww3Var, 2, to2.INSTANCE, c0443as.f1067c);
        q50VarMo10107c.mo9038i(ww3Var, 3, C3057yr.INSTANCE, c0443as.f1068d);
        q50VarMo10107c.mo9038i(ww3Var, 4, C2535mr.INSTANCE, c0443as.f1069e);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
