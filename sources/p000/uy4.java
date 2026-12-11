package p000;

import io.flutter.plugins.firebase.crashlytics.Constants;
import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class uy4 implements lb1 {
    public static final uy4 INSTANCE;
    private static final ww3 descriptor;

    static {
        uy4 uy4Var = new uy4();
        INSTANCE = uy4Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.YouTubeClient", uy4Var, 18);
        yd3Var.m11591j("clientName", false);
        yd3Var.m11591j("clientVersion", false);
        yd3Var.m11591j("clientId", false);
        yd3Var.m11591j("userAgent", false);
        yd3Var.m11591j("osName", true);
        yd3Var.m11591j("osVersion", true);
        yd3Var.m11591j("deviceMake", true);
        yd3Var.m11591j("deviceModel", true);
        yd3Var.m11591j("androidSdkVersion", true);
        yd3Var.m11591j(Constants.BUILD_ID, true);
        yd3Var.m11591j("cronetVersion", true);
        yd3Var.m11591j("packageName", true);
        yd3Var.m11591j("friendlyName", true);
        yd3Var.m11591j("loginSupported", true);
        yd3Var.m11591j("loginRequired", true);
        yd3Var.m11591j("useSignatureTimestamp", true);
        yd3Var.m11591j("isEmbedded", true);
        yd3Var.m11591j("useWebPoTokens", true);
        descriptor = yd3Var;
    }

    private uy4() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        e74 e74Var = e74.f4140a;
        r42 r42VarM6900b = BuiltinSerializersKt.m6900b(e74Var);
        r42 r42VarM6900b2 = BuiltinSerializersKt.m6900b(e74Var);
        r42 r42VarM6900b3 = BuiltinSerializersKt.m6900b(e74Var);
        r42 r42VarM6900b4 = BuiltinSerializersKt.m6900b(e74Var);
        r42 r42VarM6900b5 = BuiltinSerializersKt.m6900b(e74Var);
        r42 r42VarM6900b6 = BuiltinSerializersKt.m6900b(e74Var);
        r42 r42VarM6900b7 = BuiltinSerializersKt.m6900b(e74Var);
        r42 r42VarM6900b8 = BuiltinSerializersKt.m6900b(e74Var);
        r42 r42VarM6900b9 = BuiltinSerializersKt.m6900b(e74Var);
        C0489bq c0489bq = C0489bq.f1675a;
        return new r42[]{e74Var, e74Var, e74Var, e74Var, r42VarM6900b, r42VarM6900b2, r42VarM6900b3, r42VarM6900b4, r42VarM6900b5, r42VarM6900b6, r42VarM6900b7, r42VarM6900b8, r42VarM6900b9, c0489bq, c0489bq, c0489bq, c0489bq, c0489bq};
    }

    @Override // p000.r42
    public final vy4 deserialize(nh0 nh0Var) {
        int i;
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        int i2 = 0;
        String strMo3021i = null;
        String strMo3021i2 = null;
        String strMo3021i3 = null;
        String strMo3021i4 = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        String str9 = null;
        boolean z = true;
        boolean zMo3011B = false;
        boolean zMo3011B2 = false;
        boolean zMo3011B3 = false;
        boolean zMo3011B4 = false;
        boolean zMo3011B5 = false;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            switch (iMo6241v) {
                case -1:
                    strMo3021i2 = strMo3021i2;
                    z = false;
                    strMo3021i2 = strMo3021i2;
                    break;
                case 0:
                    strMo3021i2 = strMo3021i2;
                    i2 |= 1;
                    strMo3021i = p50VarMo3016c.mo3021i(ww3Var, 0);
                    strMo3021i2 = strMo3021i2;
                    break;
                case 1:
                    strMo3021i = strMo3021i;
                    strMo3021i2 = p50VarMo3016c.mo3021i(ww3Var, 1);
                    i2 |= 2;
                    strMo3021i = strMo3021i;
                    break;
                case 2:
                    strMo3021i = strMo3021i;
                    strMo3021i3 = p50VarMo3016c.mo3021i(ww3Var, 2);
                    i2 |= 4;
                    strMo3021i = strMo3021i;
                    break;
                case 3:
                    strMo3021i = strMo3021i;
                    strMo3021i4 = p50VarMo3016c.mo3021i(ww3Var, 3);
                    i2 |= 8;
                    strMo3021i = strMo3021i;
                    break;
                case 4:
                    str6 = (String) p50VarMo3016c.mo3026n(ww3Var, 4, e74.f4140a, str6);
                    i2 |= 16;
                    strMo3021i = strMo3021i;
                    strMo3021i2 = strMo3021i2;
                    break;
                case 5:
                    str7 = (String) p50VarMo3016c.mo3026n(ww3Var, 5, e74.f4140a, str7);
                    i2 |= 32;
                    strMo3021i = strMo3021i;
                    strMo3021i2 = strMo3021i2;
                    break;
                case 6:
                    str8 = (String) p50VarMo3016c.mo3026n(ww3Var, 6, e74.f4140a, str8);
                    i2 |= 64;
                    strMo3021i = strMo3021i;
                    strMo3021i2 = strMo3021i2;
                    break;
                case 7:
                    str9 = (String) p50VarMo3016c.mo3026n(ww3Var, 7, e74.f4140a, str9);
                    i2 |= 128;
                    strMo3021i = strMo3021i;
                    strMo3021i2 = strMo3021i2;
                    break;
                case 8:
                    str5 = (String) p50VarMo3016c.mo3026n(ww3Var, 8, e74.f4140a, str5);
                    i2 |= 256;
                    strMo3021i = strMo3021i;
                    strMo3021i2 = strMo3021i2;
                    break;
                case 9:
                    str3 = (String) p50VarMo3016c.mo3026n(ww3Var, 9, e74.f4140a, str3);
                    i2 |= 512;
                    strMo3021i = strMo3021i;
                    strMo3021i2 = strMo3021i2;
                    break;
                case 10:
                    str2 = (String) p50VarMo3016c.mo3026n(ww3Var, 10, e74.f4140a, str2);
                    i2 |= 1024;
                    strMo3021i = strMo3021i;
                    strMo3021i2 = strMo3021i2;
                    break;
                case 11:
                    str = (String) p50VarMo3016c.mo3026n(ww3Var, 11, e74.f4140a, str);
                    i2 |= 2048;
                    strMo3021i = strMo3021i;
                    strMo3021i2 = strMo3021i2;
                    break;
                case 12:
                    str4 = (String) p50VarMo3016c.mo3026n(ww3Var, 12, e74.f4140a, str4);
                    i2 |= 4096;
                    strMo3021i = strMo3021i;
                    strMo3021i2 = strMo3021i2;
                    break;
                case 13:
                    strMo3021i = strMo3021i;
                    zMo3011B = p50VarMo3016c.mo3011B(ww3Var, 13);
                    i2 |= 8192;
                    strMo3021i = strMo3021i;
                    break;
                case 14:
                    strMo3021i = strMo3021i;
                    zMo3011B2 = p50VarMo3016c.mo3011B(ww3Var, 14);
                    i2 |= 16384;
                    strMo3021i = strMo3021i;
                    break;
                case 15:
                    zMo3011B3 = p50VarMo3016c.mo3011B(ww3Var, 15);
                    i = 32768;
                    i2 |= i;
                    strMo3021i = strMo3021i;
                    break;
                case 16:
                    zMo3011B4 = p50VarMo3016c.mo3011B(ww3Var, 16);
                    i = 65536;
                    i2 |= i;
                    strMo3021i = strMo3021i;
                    break;
                case 17:
                    zMo3011B5 = p50VarMo3016c.mo3011B(ww3Var, 17);
                    i = 131072;
                    i2 |= i;
                    strMo3021i = strMo3021i;
                    break;
                default:
                    C0522cg.m1946f(iMo6241v);
                    return null;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new vy4(i2, strMo3021i, strMo3021i2, strMo3021i3, strMo3021i4, str6, str7, str8, str9, str5, str3, str2, str, str4, zMo3011B, zMo3011B2, zMo3011B3, zMo3011B4, zMo3011B5);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, vy4 vy4Var) {
        tr0Var.getClass();
        vy4Var.getClass();
        boolean z = vy4Var.f17986r;
        boolean z2 = vy4Var.f17985q;
        boolean z3 = vy4Var.f17984p;
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        String str = vy4Var.f17969a;
        boolean z4 = vy4Var.f17983o;
        boolean z5 = vy4Var.f17982n;
        String str2 = vy4Var.f17981m;
        String str3 = vy4Var.f17980l;
        String str4 = vy4Var.f17979k;
        String str5 = vy4Var.f17978j;
        String str6 = vy4Var.f17977i;
        String str7 = vy4Var.f17976h;
        String str8 = vy4Var.f17975g;
        String str9 = vy4Var.f17974f;
        String str10 = vy4Var.f17973e;
        y64 y64Var = (y64) q50VarMo10107c;
        y64Var.m11502z(ww3Var, 0, str);
        y64Var.m11502z(ww3Var, 1, vy4Var.f17970b);
        y64Var.m11502z(ww3Var, 2, vy4Var.f17971c);
        y64Var.m11502z(ww3Var, 3, vy4Var.f17972d);
        if (y64Var.mo9037d(ww3Var) || str10 != null) {
            y64Var.mo9038i(ww3Var, 4, e74.f4140a, str10);
        }
        if (y64Var.mo9037d(ww3Var) || str9 != null) {
            y64Var.mo9038i(ww3Var, 5, e74.f4140a, str9);
        }
        if (y64Var.mo9037d(ww3Var) || str8 != null) {
            y64Var.mo9038i(ww3Var, 6, e74.f4140a, str8);
        }
        if (y64Var.mo9037d(ww3Var) || str7 != null) {
            y64Var.mo9038i(ww3Var, 7, e74.f4140a, str7);
        }
        if (y64Var.mo9037d(ww3Var) || str6 != null) {
            y64Var.mo9038i(ww3Var, 8, e74.f4140a, str6);
        }
        if (y64Var.mo9037d(ww3Var) || str5 != null) {
            y64Var.mo9038i(ww3Var, 9, e74.f4140a, str5);
        }
        if (y64Var.mo9037d(ww3Var) || str4 != null) {
            y64Var.mo9038i(ww3Var, 10, e74.f4140a, str4);
        }
        if (y64Var.mo9037d(ww3Var) || str3 != null) {
            y64Var.mo9038i(ww3Var, 11, e74.f4140a, str3);
        }
        if (y64Var.mo9037d(ww3Var) || str2 != null) {
            y64Var.mo9038i(ww3Var, 12, e74.f4140a, str2);
        }
        if (y64Var.mo9037d(ww3Var) || z5) {
            y64Var.m11495s(ww3Var, 13, z5);
        }
        if (y64Var.mo9037d(ww3Var) || z4) {
            y64Var.m11495s(ww3Var, 14, z4);
        }
        if (y64Var.mo9037d(ww3Var) || z3) {
            y64Var.m11495s(ww3Var, 15, z3);
        }
        if (y64Var.mo9037d(ww3Var) || z2) {
            y64Var.m11495s(ww3Var, 16, z2);
        }
        if (y64Var.mo9037d(ww3Var) || z) {
            y64Var.m11495s(ww3Var, 17, z);
        }
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
