package p000;

import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b80 implements lb1 {
    public static final b80 INSTANCE;
    private static final ww3 descriptor;

    static {
        b80 b80Var = new b80();
        INSTANCE = b80Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.Context.Client", b80Var, 10);
        yd3Var.m11591j("clientName", false);
        yd3Var.m11591j("clientVersion", false);
        yd3Var.m11591j("osName", true);
        yd3Var.m11591j("osVersion", true);
        yd3Var.m11591j("deviceMake", true);
        yd3Var.m11591j("deviceModel", true);
        yd3Var.m11591j("androidSdkVersion", true);
        yd3Var.m11591j("gl", false);
        yd3Var.m11591j("hl", false);
        yd3Var.m11591j("visitorData", false);
        descriptor = yd3Var;
    }

    private b80() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        e74 e74Var = e74.f4140a;
        return new r42[]{e74Var, e74Var, BuiltinSerializersKt.m6900b(e74Var), BuiltinSerializersKt.m6900b(e74Var), BuiltinSerializersKt.m6900b(e74Var), BuiltinSerializersKt.m6900b(e74Var), BuiltinSerializersKt.m6900b(e74Var), e74Var, e74Var, BuiltinSerializersKt.m6900b(e74Var)};
    }

    @Override // p000.r42
    public final c80 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        c80 c80Var = null;
        boolean z = true;
        String str = null;
        String strMo3021i = null;
        String strMo3021i2 = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String strMo3021i3 = null;
        String strMo3021i4 = null;
        int i = 0;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            switch (iMo6241v) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    strMo3021i = p50VarMo3016c.mo3021i(ww3Var, 0);
                    i |= 1;
                    break;
                case 1:
                    strMo3021i2 = p50VarMo3016c.mo3021i(ww3Var, 1);
                    i |= 2;
                    break;
                case 2:
                    str2 = (String) p50VarMo3016c.mo3026n(ww3Var, 2, e74.f4140a, str2);
                    i |= 4;
                    break;
                case 3:
                    str3 = (String) p50VarMo3016c.mo3026n(ww3Var, 3, e74.f4140a, str3);
                    i |= 8;
                    break;
                case 4:
                    str4 = (String) p50VarMo3016c.mo3026n(ww3Var, 4, e74.f4140a, str4);
                    i |= 16;
                    break;
                case 5:
                    str5 = (String) p50VarMo3016c.mo3026n(ww3Var, 5, e74.f4140a, str5);
                    i |= 32;
                    break;
                case 6:
                    str6 = (String) p50VarMo3016c.mo3026n(ww3Var, 6, e74.f4140a, str6);
                    i |= 64;
                    break;
                case 7:
                    strMo3021i3 = p50VarMo3016c.mo3021i(ww3Var, 7);
                    i |= 128;
                    break;
                case 8:
                    strMo3021i4 = p50VarMo3016c.mo3021i(ww3Var, 8);
                    i |= 256;
                    break;
                case 9:
                    str = (String) p50VarMo3016c.mo3026n(ww3Var, 9, e74.f4140a, str);
                    i |= 512;
                    break;
                default:
                    C0522cg.m1946f(iMo6241v);
                    return c80Var;
            }
            c80Var = null;
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new c80(i, strMo3021i, strMo3021i2, str2, str3, str4, str5, str6, strMo3021i3, strMo3021i4, str);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, c80 c80Var) {
        tr0Var.getClass();
        c80Var.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        String str = c80Var.f2093a;
        String str2 = c80Var.f2099g;
        String str3 = c80Var.f2098f;
        String str4 = c80Var.f2097e;
        String str5 = c80Var.f2096d;
        String str6 = c80Var.f2095c;
        y64 y64Var = (y64) q50VarMo10107c;
        y64Var.m11502z(ww3Var, 0, str);
        y64Var.m11502z(ww3Var, 1, c80Var.f2094b);
        if (y64Var.mo9037d(ww3Var) || str6 != null) {
            y64Var.mo9038i(ww3Var, 2, e74.f4140a, str6);
        }
        if (y64Var.mo9037d(ww3Var) || str5 != null) {
            y64Var.mo9038i(ww3Var, 3, e74.f4140a, str5);
        }
        if (y64Var.mo9037d(ww3Var) || str4 != null) {
            y64Var.mo9038i(ww3Var, 4, e74.f4140a, str4);
        }
        if (y64Var.mo9037d(ww3Var) || str3 != null) {
            y64Var.mo9038i(ww3Var, 5, e74.f4140a, str3);
        }
        if (y64Var.mo9037d(ww3Var) || str2 != null) {
            y64Var.mo9038i(ww3Var, 6, e74.f4140a, str2);
        }
        y64Var.m11502z(ww3Var, 7, c80Var.f2100h);
        y64Var.m11502z(ww3Var, 8, c80Var.f2101i);
        y64Var.mo9038i(ww3Var, 9, e74.f4140a, c80Var.f2102j);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
