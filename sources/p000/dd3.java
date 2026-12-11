package p000;

import com.google.firebase.firestore.FirebaseFirestoreSettings;
import io.flutter.plugins.urllauncher.WebViewActivity;
import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class dd3 implements lb1 {
    public static final dd3 INSTANCE;
    private static final ww3 descriptor;

    static {
        dd3 dd3Var = new dd3();
        INSTANCE = dd3Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.response.PlayerResponse.StreamingData.Format", dd3Var, 20);
        yd3Var.m11591j("itag", false);
        yd3Var.m11591j(WebViewActivity.URL_EXTRA, false);
        yd3Var.m11591j("mimeType", false);
        yd3Var.m11591j("bitrate", false);
        yd3Var.m11591j("width", false);
        yd3Var.m11591j("height", false);
        yd3Var.m11591j("contentLength", false);
        yd3Var.m11591j("quality", false);
        yd3Var.m11591j("fps", false);
        yd3Var.m11591j("qualityLabel", false);
        yd3Var.m11591j("averageBitrate", false);
        yd3Var.m11591j("audioQuality", false);
        yd3Var.m11591j("approxDurationMs", false);
        yd3Var.m11591j("audioSampleRate", false);
        yd3Var.m11591j("audioChannels", false);
        yd3Var.m11591j("loudnessDb", false);
        yd3Var.m11591j("lastModified", false);
        yd3Var.m11591j("signatureCipher", false);
        yd3Var.m11591j("cipher", false);
        yd3Var.m11591j("audioTrack", false);
        descriptor = yd3Var;
    }

    private dd3() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        fy1 fy1Var = fy1.f5452a;
        e74 e74Var = e74.f4140a;
        r42 r42VarM6900b = BuiltinSerializersKt.m6900b(e74Var);
        r42 r42VarM6900b2 = BuiltinSerializersKt.m6900b(fy1Var);
        r42 r42VarM6900b3 = BuiltinSerializersKt.m6900b(fy1Var);
        ve2 ve2Var = ve2.f17627a;
        return new r42[]{fy1Var, r42VarM6900b, e74Var, fy1Var, r42VarM6900b2, r42VarM6900b3, BuiltinSerializersKt.m6900b(ve2Var), e74Var, BuiltinSerializersKt.m6900b(fy1Var), BuiltinSerializersKt.m6900b(e74Var), BuiltinSerializersKt.m6900b(fy1Var), BuiltinSerializersKt.m6900b(e74Var), BuiltinSerializersKt.m6900b(e74Var), BuiltinSerializersKt.m6900b(fy1Var), BuiltinSerializersKt.m6900b(fy1Var), BuiltinSerializersKt.m6900b(jo0.f8586a), BuiltinSerializersKt.m6900b(ve2Var), BuiltinSerializersKt.m6900b(e74Var), BuiltinSerializersKt.m6900b(e74Var), BuiltinSerializersKt.m6900b(ed3.INSTANCE)};
    }

    @Override // p000.r42
    public final gd3 deserialize(nh0 nh0Var) {
        int i;
        Long l;
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        String str = null;
        Integer num = null;
        String str2 = null;
        String str3 = null;
        Integer num2 = null;
        int i2 = 0;
        Integer num3 = null;
        String str4 = null;
        Integer num4 = null;
        Double d = null;
        String str5 = null;
        fd3 fd3Var = null;
        Long l2 = null;
        Long l3 = null;
        boolean z = true;
        int iMo3024l = 0;
        String strMo3021i = null;
        int iMo3024l2 = 0;
        String strMo3021i2 = null;
        String str6 = null;
        Integer num5 = null;
        Integer num6 = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            switch (iMo6241v) {
                case -1:
                    l = l2;
                    z = false;
                    l2 = l;
                    num2 = num2;
                    str = str;
                    break;
                case 0:
                    l = l2;
                    iMo3024l = p50VarMo3016c.mo3024l(ww3Var, 0);
                    i2 |= 1;
                    l2 = l;
                    num2 = num2;
                    str = str;
                    break;
                case 1:
                    l = l2;
                    str6 = (String) p50VarMo3016c.mo3026n(ww3Var, 1, e74.f4140a, str6);
                    i2 |= 2;
                    num5 = num5;
                    l2 = l;
                    num2 = num2;
                    str = str;
                    break;
                case 2:
                    str = str;
                    num2 = num2;
                    strMo3021i = p50VarMo3016c.mo3021i(ww3Var, 2);
                    i2 |= 4;
                    num2 = num2;
                    str = str;
                    break;
                case 3:
                    str = str;
                    num2 = num2;
                    iMo3024l2 = p50VarMo3016c.mo3024l(ww3Var, 3);
                    i2 |= 8;
                    num2 = num2;
                    str = str;
                    break;
                case 4:
                    l = l2;
                    num5 = (Integer) p50VarMo3016c.mo3026n(ww3Var, 4, fy1.f5452a, num5);
                    i2 |= 16;
                    l2 = l;
                    num2 = num2;
                    str = str;
                    break;
                case 5:
                    l = l2;
                    num6 = (Integer) p50VarMo3016c.mo3026n(ww3Var, 5, fy1.f5452a, num6);
                    i2 |= 32;
                    l2 = l;
                    num2 = num2;
                    str = str;
                    break;
                case 6:
                    str = str;
                    num2 = num2;
                    l2 = (Long) p50VarMo3016c.mo3026n(ww3Var, 6, ve2.f17627a, l2);
                    i2 |= 64;
                    num2 = num2;
                    str = str;
                    break;
                case 7:
                    str = str;
                    strMo3021i2 = p50VarMo3016c.mo3021i(ww3Var, 7);
                    i2 |= 128;
                    num2 = num2;
                    str = str;
                    break;
                case 8:
                    str = str;
                    num2 = (Integer) p50VarMo3016c.mo3026n(ww3Var, 8, fy1.f5452a, num2);
                    i2 |= 256;
                    l2 = l2;
                    str = str;
                    break;
                case 9:
                    num2 = num2;
                    l2 = l2;
                    str2 = (String) p50VarMo3016c.mo3026n(ww3Var, 9, e74.f4140a, str2);
                    i2 |= 512;
                    l2 = l2;
                    num2 = num2;
                    break;
                case 10:
                    num2 = num2;
                    l2 = l2;
                    num = (Integer) p50VarMo3016c.mo3026n(ww3Var, 10, fy1.f5452a, num);
                    i2 |= 1024;
                    l2 = l2;
                    num2 = num2;
                    break;
                case 11:
                    num2 = num2;
                    l2 = l2;
                    str = (String) p50VarMo3016c.mo3026n(ww3Var, 11, e74.f4140a, str);
                    i2 |= 2048;
                    l2 = l2;
                    num2 = num2;
                    break;
                case 12:
                    num2 = num2;
                    l2 = l2;
                    str3 = (String) p50VarMo3016c.mo3026n(ww3Var, 12, e74.f4140a, str3);
                    i2 |= 4096;
                    l2 = l2;
                    num2 = num2;
                    break;
                case 13:
                    num2 = num2;
                    l2 = l2;
                    num3 = (Integer) p50VarMo3016c.mo3026n(ww3Var, 13, fy1.f5452a, num3);
                    i2 |= 8192;
                    l2 = l2;
                    num2 = num2;
                    break;
                case 14:
                    num2 = num2;
                    l2 = l2;
                    num4 = (Integer) p50VarMo3016c.mo3026n(ww3Var, 14, fy1.f5452a, num4);
                    i2 |= 16384;
                    l2 = l2;
                    num2 = num2;
                    break;
                case 15:
                    d = (Double) p50VarMo3016c.mo3026n(ww3Var, 15, jo0.f8586a, d);
                    i = 32768;
                    i2 |= i;
                    l2 = l2;
                    num2 = num2;
                    break;
                case 16:
                    l3 = (Long) p50VarMo3016c.mo3026n(ww3Var, 16, ve2.f17627a, l3);
                    i = 65536;
                    i2 |= i;
                    l2 = l2;
                    num2 = num2;
                    break;
                case 17:
                    str4 = (String) p50VarMo3016c.mo3026n(ww3Var, 17, e74.f4140a, str4);
                    i = 131072;
                    i2 |= i;
                    l2 = l2;
                    num2 = num2;
                    break;
                case 18:
                    str5 = (String) p50VarMo3016c.mo3026n(ww3Var, 18, e74.f4140a, str5);
                    i = FirebaseFirestoreSettings.DEFAULT_GRPC_FLOW_CONTROL_WINDOW;
                    i2 |= i;
                    l2 = l2;
                    num2 = num2;
                    break;
                case 19:
                    fd3Var = (fd3) p50VarMo3016c.mo3026n(ww3Var, 19, ed3.INSTANCE, fd3Var);
                    i = 524288;
                    i2 |= i;
                    l2 = l2;
                    num2 = num2;
                    break;
                default:
                    C0522cg.m1946f(iMo6241v);
                    return null;
            }
        }
        Integer num7 = num2;
        Long l4 = l2;
        String str7 = str6;
        Integer num8 = num5;
        p50VarMo3016c.mo3015b(ww3Var);
        fd3 fd3Var2 = fd3Var;
        Integer num9 = num6;
        Long l5 = l3;
        return new gd3(i2, iMo3024l, str7, strMo3021i, iMo3024l2, num8, num9, l4, strMo3021i2, num7, str2, num, str, str3, num3, num4, d, l5, str4, str5, fd3Var2);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, gd3 gd3Var) {
        tr0Var.getClass();
        gd3Var.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        y64 y64Var = (y64) q50VarMo10107c;
        y64Var.m11499w(0, gd3Var.f5787a, ww3Var);
        e74 e74Var = e74.f4140a;
        y64Var.mo9038i(ww3Var, 1, e74Var, gd3Var.f5788b);
        y64Var.m11502z(ww3Var, 2, gd3Var.f5789c);
        y64Var.m11499w(3, gd3Var.f5790d, ww3Var);
        fy1 fy1Var = fy1.f5452a;
        y64Var.mo9038i(ww3Var, 4, fy1Var, gd3Var.f5791e);
        y64Var.mo9038i(ww3Var, 5, fy1Var, gd3Var.f5792f);
        ve2 ve2Var = ve2.f17627a;
        y64Var.mo9038i(ww3Var, 6, ve2Var, gd3Var.f5793g);
        y64Var.m11502z(ww3Var, 7, gd3Var.f5794h);
        y64Var.mo9038i(ww3Var, 8, fy1Var, gd3Var.f5795i);
        y64Var.mo9038i(ww3Var, 9, e74Var, gd3Var.f5796j);
        y64Var.mo9038i(ww3Var, 10, fy1Var, gd3Var.f5797k);
        y64Var.mo9038i(ww3Var, 11, e74Var, gd3Var.f5798l);
        y64Var.mo9038i(ww3Var, 12, e74Var, gd3Var.f5799m);
        y64Var.mo9038i(ww3Var, 13, fy1Var, gd3Var.f5800n);
        y64Var.mo9038i(ww3Var, 14, fy1Var, gd3Var.f5801o);
        y64Var.mo9038i(ww3Var, 15, jo0.f8586a, gd3Var.f5802p);
        y64Var.mo9038i(ww3Var, 16, ve2Var, gd3Var.f5803q);
        y64Var.mo9038i(ww3Var, 17, e74Var, gd3Var.f5804r);
        y64Var.mo9038i(ww3Var, 18, e74Var, gd3Var.f5805s);
        y64Var.mo9038i(ww3Var, 19, ed3.INSTANCE, gd3Var.f5806t);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
