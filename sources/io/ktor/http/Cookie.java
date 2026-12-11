package io.ktor.http;

import io.ktor.util.date.GMTDate;
import io.ktor.util.date.GMTDate$$serializer;
import io.ktor.utils.p007io.JvmSerializable_jvmKt;
import java.io.Serializable;
import java.util.Map;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import p000.ba0;
import p000.bg1;
import p000.dx3;
import p000.e74;
import p000.ex3;
import p000.fy1;
import p000.i62;
import p000.js0;
import p000.n32;
import p000.nr0;
import p000.nz1;
import p000.q50;
import p000.r42;
import p000.si0;
import p000.tx3;
import p000.u30;
import p000.v90;
import p000.w52;
import p000.ww3;
import p000.y64;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class Cookie implements Serializable {
    private static final w52[] $childSerializers;
    public static final Companion Companion = new Companion(null);
    private final String domain;
    private final CookieEncoding encoding;
    private final GMTDate expires;
    private final Map<String, String> extensions;
    private final boolean httpOnly;
    private final Integer maxAge;
    private final String name;
    private final String path;
    private final boolean secure;
    private final String value;

    static {
        v90 v90Var = new v90(0);
        i62 i62Var = i62.f6985a;
        $childSerializers = new w52[]{null, null, tx3.m10190r(i62Var, v90Var), null, null, null, null, null, null, tx3.m10190r(i62Var, new v90(1))};
    }

    public /* synthetic */ Cookie(int i, String str, String str2, CookieEncoding cookieEncoding, Integer num, GMTDate gMTDate, String str3, String str4, boolean z, boolean z2, Map map, ex3 ex3Var) {
        if (3 != (i & 3)) {
            u30.m10260U(i, 3, Cookie$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.name = str;
        this.value = str2;
        if ((i & 4) == 0) {
            this.encoding = CookieEncoding.URI_ENCODING;
        } else {
            this.encoding = cookieEncoding;
        }
        if ((i & 8) == 0) {
            this.maxAge = null;
        } else {
            this.maxAge = num;
        }
        if ((i & 16) == 0) {
            this.expires = null;
        } else {
            this.expires = gMTDate;
        }
        if ((i & 32) == 0) {
            this.domain = null;
        } else {
            this.domain = str3;
        }
        if ((i & 64) == 0) {
            this.path = null;
        } else {
            this.path = str4;
        }
        if ((i & 128) == 0) {
            this.secure = false;
        } else {
            this.secure = z;
        }
        if ((i & 256) == 0) {
            this.httpOnly = false;
        } else {
            this.httpOnly = z2;
        }
        if ((i & 512) == 0) {
            this.extensions = nr0.f11321a;
        } else {
            this.extensions = map;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r42 _childSerializers$_anonymous_() {
        CookieEncoding[] cookieEncodingArrValues = CookieEncoding.values();
        cookieEncodingArrValues.getClass();
        return new js0("io.ktor.http.CookieEncoding", cookieEncodingArrValues);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ r42 _childSerializers$_anonymous_$0() {
        e74 e74Var = e74.f4140a;
        return new bg1(e74Var, BuiltinSerializersKt.m6900b(e74Var), 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Cookie copy$default(Cookie cookie, String str, String str2, CookieEncoding cookieEncoding, Integer num, GMTDate gMTDate, String str3, String str4, boolean z, boolean z2, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            str = cookie.name;
        }
        if ((i & 2) != 0) {
            str2 = cookie.value;
        }
        if ((i & 4) != 0) {
            cookieEncoding = cookie.encoding;
        }
        if ((i & 8) != 0) {
            num = cookie.maxAge;
        }
        if ((i & 16) != 0) {
            gMTDate = cookie.expires;
        }
        if ((i & 32) != 0) {
            str3 = cookie.domain;
        }
        if ((i & 64) != 0) {
            str4 = cookie.path;
        }
        if ((i & 128) != 0) {
            z = cookie.secure;
        }
        if ((i & 256) != 0) {
            z2 = cookie.httpOnly;
        }
        if ((i & 512) != 0) {
            map = cookie.extensions;
        }
        boolean z3 = z2;
        Map map2 = map;
        String str5 = str4;
        boolean z4 = z;
        GMTDate gMTDate2 = gMTDate;
        String str6 = str3;
        return cookie.copy(str, str2, cookieEncoding, num, gMTDate2, str6, str5, z4, z3, map2);
    }

    public static final /* synthetic */ void write$Self$ktor_http(Cookie cookie, q50 q50Var, ww3 ww3Var) {
        w52[] w52VarArr = $childSerializers;
        y64 y64Var = (y64) q50Var;
        y64Var.m11502z(ww3Var, 0, cookie.name);
        y64Var.m11502z(ww3Var, 1, cookie.value);
        if (y64Var.mo9037d(ww3Var) || cookie.encoding != CookieEncoding.URI_ENCODING) {
            y64Var.m11501y(ww3Var, 2, (r42) w52VarArr[2].getValue(), cookie.encoding);
        }
        if (y64Var.mo9037d(ww3Var) || cookie.maxAge != null) {
            y64Var.mo9038i(ww3Var, 3, fy1.f5452a, cookie.maxAge);
        }
        if (y64Var.mo9037d(ww3Var) || cookie.expires != null) {
            y64Var.mo9038i(ww3Var, 4, GMTDate$$serializer.INSTANCE, cookie.expires);
        }
        if (y64Var.mo9037d(ww3Var) || cookie.domain != null) {
            y64Var.mo9038i(ww3Var, 5, e74.f4140a, cookie.domain);
        }
        if (y64Var.mo9037d(ww3Var) || cookie.path != null) {
            y64Var.mo9038i(ww3Var, 6, e74.f4140a, cookie.path);
        }
        if (y64Var.mo9037d(ww3Var) || cookie.secure) {
            y64Var.m11495s(ww3Var, 7, cookie.secure);
        }
        if (y64Var.mo9037d(ww3Var) || cookie.httpOnly) {
            y64Var.m11495s(ww3Var, 8, cookie.httpOnly);
        }
        if (!y64Var.mo9037d(ww3Var) && nz1.m7903b(cookie.extensions, nr0.f11321a)) {
            return;
        }
        y64Var.m11501y(ww3Var, 9, (r42) w52VarArr[9].getValue(), cookie.extensions);
    }

    private final Object writeReplace() {
        return JvmSerializable_jvmKt.JvmSerializerReplacement(CookieJvmSerializer.INSTANCE, this);
    }

    public final String component1() {
        return this.name;
    }

    public final Map<String, String> component10() {
        return this.extensions;
    }

    public final String component2() {
        return this.value;
    }

    public final CookieEncoding component3() {
        return this.encoding;
    }

    public final Integer component4() {
        return this.maxAge;
    }

    public final GMTDate component5() {
        return this.expires;
    }

    public final String component6() {
        return this.domain;
    }

    public final String component7() {
        return this.path;
    }

    public final boolean component8() {
        return this.secure;
    }

    public final boolean component9() {
        return this.httpOnly;
    }

    public final Cookie copy(String str, String str2, CookieEncoding cookieEncoding, Integer num, GMTDate gMTDate, String str3, String str4, boolean z, boolean z2, Map<String, String> map) {
        str.getClass();
        str2.getClass();
        cookieEncoding.getClass();
        map.getClass();
        return new Cookie(str, str2, cookieEncoding, num, gMTDate, str3, str4, z, z2, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Cookie)) {
            return false;
        }
        Cookie cookie = (Cookie) obj;
        return nz1.m7903b(this.name, cookie.name) && nz1.m7903b(this.value, cookie.value) && this.encoding == cookie.encoding && nz1.m7903b(this.maxAge, cookie.maxAge) && nz1.m7903b(this.expires, cookie.expires) && nz1.m7903b(this.domain, cookie.domain) && nz1.m7903b(this.path, cookie.path) && this.secure == cookie.secure && this.httpOnly == cookie.httpOnly && nz1.m7903b(this.extensions, cookie.extensions);
    }

    public final String getDomain() {
        return this.domain;
    }

    public final CookieEncoding getEncoding() {
        return this.encoding;
    }

    public final GMTDate getExpires() {
        return this.expires;
    }

    public final Map<String, String> getExtensions() {
        return this.extensions;
    }

    public final boolean getHttpOnly() {
        return this.httpOnly;
    }

    public final Integer getMaxAgeInt() {
        return this.maxAge;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPath() {
        return this.path;
    }

    public final boolean getSecure() {
        return this.secure;
    }

    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        int iHashCode = (this.encoding.hashCode() + ba0.m1367f(this.name.hashCode() * 31, 31, this.value)) * 31;
        Integer num = this.maxAge;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        GMTDate gMTDate = this.expires;
        int iHashCode3 = (iHashCode2 + (gMTDate == null ? 0 : gMTDate.hashCode())) * 31;
        String str = this.domain;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.path;
        return this.extensions.hashCode() + n32.m7626b(n32.m7626b((iHashCode4 + (str2 != null ? str2.hashCode() : 0)) * 31, 31, this.secure), 31, this.httpOnly);
    }

    public String toString() {
        return "Cookie(name=" + this.name + ", value=" + this.value + ", encoding=" + this.encoding + ", maxAge=" + this.maxAge + ", expires=" + this.expires + ", domain=" + this.domain + ", path=" + this.path + ", secure=" + this.secure + ", httpOnly=" + this.httpOnly + ", extensions=" + this.extensions + ')';
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        private Companion() {
        }

        public final r42 serializer() {
            return Cookie$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }
    }

    public Cookie(String str, String str2, CookieEncoding cookieEncoding, Integer num, GMTDate gMTDate, String str3, String str4, boolean z, boolean z2, Map<String, String> map) {
        str.getClass();
        str2.getClass();
        cookieEncoding.getClass();
        map.getClass();
        this.name = str;
        this.value = str2;
        this.encoding = cookieEncoding;
        this.maxAge = num;
        this.expires = gMTDate;
        this.domain = str3;
        this.path = str4;
        this.secure = z;
        this.httpOnly = z2;
        this.extensions = map;
    }

    public /* synthetic */ Cookie(String str, String str2, CookieEncoding cookieEncoding, Integer num, GMTDate gMTDate, String str3, String str4, boolean z, boolean z2, Map map, int i, si0 si0Var) {
        this(str, str2, (i & 4) != 0 ? CookieEncoding.URI_ENCODING : cookieEncoding, (i & 8) != 0 ? null : num, (i & 16) != 0 ? null : gMTDate, (i & 32) != 0 ? null : str3, (i & 64) != 0 ? null : str4, (i & 128) != 0 ? false : z, (i & 256) != 0 ? false : z2, (i & 512) != 0 ? nr0.f11321a : map);
    }
}
