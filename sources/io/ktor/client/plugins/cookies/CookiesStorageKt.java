package io.ktor.client.plugins.cookies;

import io.ktor.http.Cookie;
import io.ktor.http.IpParserKt;
import io.ktor.http.URLProtocolKt;
import io.ktor.http.URLUtilsKt;
import io.ktor.http.Url;
import io.ktor.util.TextKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.nz1;
import p000.o74;
import p000.v74;
import p000.vz1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class CookiesStorageKt {
    public static final Object addCookie(CookiesStorage cookiesStorage, String str, Cookie cookie, Continuation<? super Unit> continuation) {
        Object objAddCookie = cookiesStorage.addCookie(URLUtilsKt.Url(str), cookie, continuation);
        return objAddCookie == vz1.getCOROUTINE_SUSPENDED() ? objAddCookie : Unit.INSTANCE;
    }

    public static final Cookie fillDefaults(Cookie cookie, Url url) {
        cookie.getClass();
        url.getClass();
        String path = cookie.getPath();
        if (path == null || !v74.m10604R0(path, "/", false)) {
            cookie = Cookie.copy$default(cookie, null, null, null, null, null, null, url.getEncodedPath(), false, false, null, 959, null);
        }
        Cookie cookie2 = cookie;
        String domain = cookie2.getDomain();
        return (domain == null || o74.m7986g1(domain)) ? Cookie.copy$default(cookie2, null, null, null, null, null, url.getHost(), null, false, false, null, 991, null) : cookie2;
    }

    public static final boolean matches(Cookie cookie, Url url) {
        String lowerCasePreservingASCIIRules;
        CharSequence charSequenceSubSequence;
        cookie.getClass();
        url.getClass();
        String domain = cookie.getDomain();
        if (domain != null && (lowerCasePreservingASCIIRules = TextKt.toLowerCasePreservingASCIIRules(domain)) != null) {
            char[] cArr = {'.'};
            int length = lowerCasePreservingASCIIRules.length();
            int i = 0;
            while (true) {
                if (i >= length) {
                    charSequenceSubSequence = "";
                    break;
                }
                char cCharAt = lowerCasePreservingASCIIRules.charAt(i);
                int i2 = 0;
                while (true) {
                    if (i2 >= 1) {
                        i2 = -1;
                        break;
                    }
                    if (cCharAt == cArr[i2]) {
                        break;
                    }
                    i2++;
                }
                if (!(i2 >= 0)) {
                    charSequenceSubSequence = lowerCasePreservingASCIIRules.subSequence(i, lowerCasePreservingASCIIRules.length());
                    break;
                }
                i++;
            }
            String string = charSequenceSubSequence.toString();
            if (string != null) {
                cookie.getPath();
                String path = cookie.getPath();
                if (path == null) {
                    C0522cg.m1953m("Path field should have the default value");
                    return false;
                }
                if (!o74.m7978Y0(path, '/')) {
                    path = cookie.getPath() + '/';
                }
                String lowerCasePreservingASCIIRules2 = TextKt.toLowerCasePreservingASCIIRules(url.getHost());
                String encodedPath = url.getEncodedPath();
                if (!o74.m7978Y0(encodedPath, '/')) {
                    encodedPath = encodedPath + '/';
                }
                return (nz1.m7903b(lowerCasePreservingASCIIRules2, string) || (!IpParserKt.hostIsIp(lowerCasePreservingASCIIRules2) && v74.m10598L0(lowerCasePreservingASCIIRules2, ".".concat(string), false))) && (path.equals("/") || nz1.m7903b(encodedPath, path) || v74.m10604R0(encodedPath, path, false)) && (!cookie.getSecure() || URLProtocolKt.isSecure(url.getProtocol()));
            }
        }
        C0522cg.m1953m("Domain field should have the default value");
        return false;
    }
}
