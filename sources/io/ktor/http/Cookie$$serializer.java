package io.ktor.http;

import io.ktor.util.date.GMTDate;
import io.ktor.util.date.GMTDate$$serializer;
import java.util.Map;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import p000.C0489bq;
import p000.C0522cg;
import p000.e74;
import p000.ex3;
import p000.fy1;
import p000.im4;
import p000.lb1;
import p000.nh0;
import p000.p50;
import p000.q50;
import p000.r42;
import p000.tr0;
import p000.w52;
import p000.ww3;
import p000.yd3;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public /* synthetic */ class Cookie$$serializer implements lb1 {
    public static final Cookie$$serializer INSTANCE;
    private static final ww3 descriptor;

    static {
        Cookie$$serializer cookie$$serializer = new Cookie$$serializer();
        INSTANCE = cookie$$serializer;
        yd3 yd3Var = new yd3("io.ktor.http.Cookie", cookie$$serializer, 10);
        yd3Var.m11591j("name", false);
        yd3Var.m11591j("value", false);
        yd3Var.m11591j("encoding", true);
        yd3Var.m11591j("maxAge", true);
        yd3Var.m11591j("expires", true);
        yd3Var.m11591j("domain", true);
        yd3Var.m11591j("path", true);
        yd3Var.m11591j("secure", true);
        yd3Var.m11591j("httpOnly", true);
        yd3Var.m11591j("extensions", true);
        descriptor = yd3Var;
    }

    private Cookie$$serializer() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.lb1
    public final r42[] childSerializers() {
        w52[] w52VarArr = Cookie.$childSerializers;
        e74 e74Var = e74.f4140a;
        C0489bq c0489bq = C0489bq.f1675a;
        return new r42[]{e74Var, e74Var, w52VarArr[2].getValue(), BuiltinSerializersKt.m6900b(fy1.f5452a), BuiltinSerializersKt.m6900b(GMTDate$$serializer.INSTANCE), BuiltinSerializersKt.m6900b(e74Var), BuiltinSerializersKt.m6900b(e74Var), c0489bq, c0489bq, w52VarArr[9].getValue()};
    }

    @Override // p000.r42
    public final Cookie deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        w52[] w52VarArr = Cookie.$childSerializers;
        Cookie cookie = null;
        boolean z = true;
        Map map = null;
        String strMo3021i = null;
        String strMo3021i2 = null;
        CookieEncoding cookieEncoding = null;
        Integer num = null;
        GMTDate gMTDate = null;
        String str = null;
        String str2 = null;
        int i = 0;
        boolean zMo3011B = false;
        boolean zMo3011B2 = false;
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
                    cookieEncoding = (CookieEncoding) p50VarMo3016c.mo3035x(ww3Var, 2, (r42) w52VarArr[2].getValue(), cookieEncoding);
                    i |= 4;
                    break;
                case 3:
                    num = (Integer) p50VarMo3016c.mo3026n(ww3Var, 3, fy1.f5452a, num);
                    i |= 8;
                    break;
                case 4:
                    gMTDate = (GMTDate) p50VarMo3016c.mo3026n(ww3Var, 4, GMTDate$$serializer.INSTANCE, gMTDate);
                    i |= 16;
                    break;
                case 5:
                    str = (String) p50VarMo3016c.mo3026n(ww3Var, 5, e74.f4140a, str);
                    i |= 32;
                    break;
                case 6:
                    str2 = (String) p50VarMo3016c.mo3026n(ww3Var, 6, e74.f4140a, str2);
                    i |= 64;
                    break;
                case 7:
                    zMo3011B = p50VarMo3016c.mo3011B(ww3Var, 7);
                    i |= 128;
                    break;
                case 8:
                    zMo3011B2 = p50VarMo3016c.mo3011B(ww3Var, 8);
                    i |= 256;
                    break;
                case 9:
                    map = (Map) p50VarMo3016c.mo3035x(ww3Var, 9, (r42) w52VarArr[9].getValue(), map);
                    i |= 512;
                    break;
                default:
                    C0522cg.m1946f(iMo6241v);
                    return cookie;
            }
            cookie = null;
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new Cookie(i, strMo3021i, strMo3021i2, cookieEncoding, num, gMTDate, str, str2, zMo3011B, zMo3011B2, map, (ex3) null);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, Cookie cookie) {
        tr0Var.getClass();
        cookie.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        Cookie.write$Self$ktor_http(cookie, q50VarMo10107c, ww3Var);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ /* synthetic */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
