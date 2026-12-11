package p000;

import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class au4 implements lb1 {
    public static final au4 INSTANCE;
    private static final ww3 descriptor;

    static {
        au4 au4Var = new au4();
        INSTANCE = au4Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.WatchEndpoint", au4Var, 6);
        yd3Var.m11591j("videoId", true);
        yd3Var.m11591j("playlistId", true);
        yd3Var.m11591j("playlistSetVideoId", true);
        yd3Var.m11591j("params", true);
        yd3Var.m11591j("index", true);
        yd3Var.m11591j("watchEndpointMusicSupportedConfigs", true);
        descriptor = yd3Var;
    }

    private au4() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        e74 e74Var = e74.f4140a;
        return new r42[]{BuiltinSerializersKt.m6900b(e74Var), BuiltinSerializersKt.m6900b(e74Var), BuiltinSerializersKt.m6900b(e74Var), BuiltinSerializersKt.m6900b(e74Var), BuiltinSerializersKt.m6900b(fy1.f5452a), BuiltinSerializersKt.m6900b(bu4.INSTANCE)};
    }

    @Override // p000.r42
    public final fu4 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        boolean z = true;
        int i = 0;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        Integer num = null;
        eu4 eu4Var = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            switch (iMo6241v) {
                case -1:
                    z = false;
                    break;
                case 0:
                    str = (String) p50VarMo3016c.mo3026n(ww3Var, 0, e74.f4140a, str);
                    i |= 1;
                    break;
                case 1:
                    str2 = (String) p50VarMo3016c.mo3026n(ww3Var, 1, e74.f4140a, str2);
                    i |= 2;
                    break;
                case 2:
                    str3 = (String) p50VarMo3016c.mo3026n(ww3Var, 2, e74.f4140a, str3);
                    i |= 4;
                    break;
                case 3:
                    str4 = (String) p50VarMo3016c.mo3026n(ww3Var, 3, e74.f4140a, str4);
                    i |= 8;
                    break;
                case 4:
                    num = (Integer) p50VarMo3016c.mo3026n(ww3Var, 4, fy1.f5452a, num);
                    i |= 16;
                    break;
                case 5:
                    eu4Var = (eu4) p50VarMo3016c.mo3026n(ww3Var, 5, bu4.INSTANCE, eu4Var);
                    i |= 32;
                    break;
                default:
                    C0522cg.m1946f(iMo6241v);
                    return null;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new fu4(i, str, str2, str3, str4, num, eu4Var);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, fu4 fu4Var) {
        tr0Var.getClass();
        fu4Var.getClass();
        eu4 eu4Var = fu4Var.f5415g;
        Integer num = fu4Var.f5414f;
        String str = fu4Var.f5413e;
        String str2 = fu4Var.f5412d;
        String str3 = fu4Var.f5411c;
        String str4 = fu4Var.f5410b;
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        if (q50VarMo10107c.mo9037d(ww3Var) || str4 != null) {
            q50VarMo10107c.mo9038i(ww3Var, 0, e74.f4140a, str4);
        }
        if (q50VarMo10107c.mo9037d(ww3Var) || str3 != null) {
            q50VarMo10107c.mo9038i(ww3Var, 1, e74.f4140a, str3);
        }
        if (q50VarMo10107c.mo9037d(ww3Var) || str2 != null) {
            q50VarMo10107c.mo9038i(ww3Var, 2, e74.f4140a, str2);
        }
        if (q50VarMo10107c.mo9037d(ww3Var) || str != null) {
            q50VarMo10107c.mo9038i(ww3Var, 3, e74.f4140a, str);
        }
        if (q50VarMo10107c.mo9037d(ww3Var) || num != null) {
            q50VarMo10107c.mo9038i(ww3Var, 4, fy1.f5452a, num);
        }
        if (q50VarMo10107c.mo9037d(ww3Var) || eu4Var != null) {
            q50VarMo10107c.mo9038i(ww3Var, 5, bu4.INSTANCE, eu4Var);
        }
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
