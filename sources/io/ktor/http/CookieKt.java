package io.ktor.http;

import io.ktor.http.CookieKt;
import io.ktor.util.Base64Kt;
import io.ktor.util.TextKt;
import io.ktor.util.date.GMTDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import p000.AbstractC2606oe;
import p000.C0522cg;
import p000.C2440ky;
import p000.ba0;
import p000.c93;
import p000.h10;
import p000.i10;
import p000.i15;
import p000.is0;
import p000.jh2;
import p000.kh2;
import p000.lh2;
import p000.n32;
import p000.n91;
import p000.nr0;
import p000.nz1;
import p000.o74;
import p000.oh2;
import p000.ph2;
import p000.pm3;
import p000.qw3;
import p000.rm3;
import p000.tw3;
import p000.tz0;
import p000.v74;
import p000.w95;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class CookieKt {
    private static final Set<String> loweredPartNames = i15.m4789u(io.ktor.client.utils.CacheControl.MAX_AGE, "expires", "domain", "path", "secure", "httponly", "$x-enc");
    private static final rm3 clientCookieHeaderPattern = new rm3("(^|;)\\s*([^;=\\{\\}\\s]+)\\s*(=\\s*(\"[^\"]*\"|[^;]*))?");
    private static final Set<Character> cookieCharsShouldBeEscaped = i15.m4789u(';', ',', '\"');

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CookieEncoding.values().length];
            try {
                iArr[CookieEncoding.RAW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CookieEncoding.DQUOTES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CookieEncoding.BASE64_ENCODING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CookieEncoding.URI_ENCODING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private static final String assertCookieName(String str) {
        for (int i = 0; i < str.length(); i++) {
            if (shouldEscapeInCookies(str.charAt(i))) {
                C0522cg.m1952l(n32.m7632h("Cookie name is not valid: ", str));
                return null;
            }
        }
        return str;
    }

    private static final String cookiePart(String str, Object obj, CookieEncoding cookieEncoding) {
        if (obj == null) {
            return "";
        }
        return str + '=' + encodeCookieValue(obj.toString(), cookieEncoding);
    }

    private static final String cookiePartExt(String str, String str2) {
        if (str2 == null) {
            return str;
        }
        return str + '=' + encodeCookieValue(str2.toString(), CookieEncoding.RAW);
    }

    private static final String cookiePartFlag(String str, boolean z) {
        return z ? str : "";
    }

    private static final String cookiePartUnencoded(String str, Object obj) {
        if (obj == null) {
            return "";
        }
        return str + '=' + obj;
    }

    public static final String decodeCookieValue(String str, CookieEncoding cookieEncoding) {
        CharSequence charSequenceSubSequence;
        CharSequence charSequenceSubSequence2;
        str.getClass();
        cookieEncoding.getClass();
        int i = WhenMappings.$EnumSwitchMapping$0[cookieEncoding.ordinal()];
        if (i != 1 && i != 2) {
            if (i == 3) {
                return Base64Kt.decodeBase64String(str);
            }
            if (i == 4) {
                return CodecsKt.decodeURLQueryComponent$default(str, 0, 0, true, null, 11, null);
            }
            C0522cg.m1945e();
            return null;
        }
        int length = str.length();
        int i2 = 0;
        while (true) {
            charSequenceSubSequence = "";
            if (i2 >= length) {
                charSequenceSubSequence2 = "";
                break;
            }
            if (!AbstractC2606oe.m8055J(str.charAt(i2))) {
                charSequenceSubSequence2 = str.subSequence(i2, str.length());
                break;
            }
            i2++;
        }
        if (v74.m10604R0(charSequenceSubSequence2.toString(), "\"", false)) {
            int length2 = str.length() - 1;
            if (length2 >= 0) {
                while (true) {
                    int i3 = length2 - 1;
                    if (!AbstractC2606oe.m8055J(str.charAt(length2))) {
                        charSequenceSubSequence = str.subSequence(0, length2 + 1);
                        break;
                    }
                    if (i3 < 0) {
                        break;
                    }
                    length2 = i3;
                }
            }
            if (v74.m10598L0(charSequenceSubSequence.toString(), "\"", false)) {
                return o74.m7997r1(o74.m7974G1(str).toString());
            }
        }
        return str;
    }

    public static final String encodeCookieValue(String str, CookieEncoding cookieEncoding) {
        str.getClass();
        cookieEncoding.getClass();
        int i = WhenMappings.$EnumSwitchMapping$0[cookieEncoding.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return Base64Kt.encodeBase64(str);
                }
                if (i == 4) {
                    return CodecsKt.encodeURLParameter(str, true);
                }
                C0522cg.m1945e();
                return null;
            }
            if (o74.m7976W0(str, '\"')) {
                C0522cg.m1952l("The cookie value contains characters that cannot be encoded in DQUOTES format. Consider URL_ENCODING mode");
                return null;
            }
            for (int i2 = 0; i2 < str.length(); i2++) {
                if (shouldEscapeInCookies(str.charAt(i2))) {
                    return ba0.m1371j('\"', "\"", str);
                }
            }
        }
        return str;
    }

    public static final Map<String, String> parseClientCookiesHeader(String str, final boolean z) {
        str.getClass();
        rm3 rm3Var = clientCookieHeaderPattern;
        rm3Var.getClass();
        if (str.length() < 0) {
            throw new IndexOutOfBoundsException("Start index out of bounds: 0, input length: " + str.length());
        }
        tz0 tz0VarM10161T = tw3.m10161T(new tz0(tw3.m10161T(new tz0(new is0(8, rm3Var, str), pm3.f13532a), new C2440ky(11)), new n91() { // from class: w90
            @Override // p000.n91
            public final Object invoke(Object obj) {
                return Boolean.valueOf(CookieKt.parseClientCookiesHeader$lambda$5(z, (c93) obj));
            }
        }, 0), new C2440ky(12));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = ((qw3) tz0VarM10161T.f16630b).iterator();
        while (it.hasNext()) {
            c93 c93Var = (c93) tz0VarM10161T.f16631c.invoke(it.next());
            linkedHashMap.put(c93Var.f2126a, c93Var.f2127b);
        }
        int size = linkedHashMap.size();
        if (size == 0) {
            return nr0.f11321a;
        }
        if (size != 1) {
            return linkedHashMap;
        }
        Map.Entry entry = (Map.Entry) linkedHashMap.entrySet().iterator().next();
        Map<String, String> mapSingletonMap = Collections.singletonMap(entry.getKey(), entry.getValue());
        mapSingletonMap.getClass();
        return mapSingletonMap;
    }

    public static /* synthetic */ Map parseClientCookiesHeader$default(String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        return parseClientCookiesHeader(str, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c93 parseClientCookiesHeader$lambda$4(lh2 lh2Var) {
        lh2Var.getClass();
        oh2 oh2Var = ((ph2) lh2Var).f13443c;
        kh2 kh2VarM8135b = oh2Var.m8135b(2);
        String str = kh2VarM8135b != null ? kh2VarM8135b.f9238a : "";
        kh2 kh2VarM8135b2 = oh2Var.m8135b(4);
        return new c93(str, kh2VarM8135b2 != null ? kh2VarM8135b2.f9238a : "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean parseClientCookiesHeader$lambda$5(boolean z, c93 c93Var) {
        c93Var.getClass();
        return (z && v74.m10604R0((String) c93Var.f2126a, "$", false)) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c93 parseClientCookiesHeader$lambda$6(c93 c93Var) {
        c93Var.getClass();
        String str = (String) c93Var.f2127b;
        if (!v74.m10604R0(str, "\"", false) || !v74.m10598L0(str, "\"", false)) {
            return c93Var;
        }
        return new c93(c93Var.f2126a, o74.m7997r1(str));
    }

    public static final Cookie parseServerSetCookieHeader(String str) {
        CookieEncoding cookieEncodingValueOf;
        str.getClass();
        Map<String, String> clientCookiesHeader = parseClientCookiesHeader(str, false);
        Iterator<T> it = clientCookiesHeader.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!v74.m10604R0((String) entry.getKey(), "$", false)) {
                String str2 = clientCookiesHeader.get("$x-enc");
                if (str2 == null || (cookieEncodingValueOf = CookieEncoding.valueOf(str2)) == null) {
                    cookieEncodingValueOf = CookieEncoding.RAW;
                }
                CookieEncoding cookieEncoding = cookieEncodingValueOf;
                LinkedHashMap linkedHashMap = new LinkedHashMap(jh2.m6505K(clientCookiesHeader.size()));
                Iterator<T> it2 = clientCookiesHeader.entrySet().iterator();
                while (it2.hasNext()) {
                    Map.Entry entry2 = (Map.Entry) it2.next();
                    linkedHashMap.put(TextKt.toLowerCasePreservingASCIIRules((String) entry2.getKey()), entry2.getValue());
                }
                String str3 = (String) entry.getKey();
                String strDecodeCookieValue = decodeCookieValue((String) entry.getValue(), cookieEncoding);
                String str4 = (String) linkedHashMap.get(io.ktor.client.utils.CacheControl.MAX_AGE);
                Integer numValueOf = str4 != null ? Integer.valueOf(toIntClamping(str4)) : null;
                String str5 = (String) linkedHashMap.get("expires");
                GMTDate gMTDateFromCookieToGmtDate = str5 != null ? DateUtilsKt.fromCookieToGmtDate(str5) : null;
                String str6 = (String) linkedHashMap.get("domain");
                String str7 = (String) linkedHashMap.get("path");
                boolean zContainsKey = linkedHashMap.containsKey("secure");
                boolean zContainsKey2 = linkedHashMap.containsKey("httponly");
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry<String, String> entry3 : clientCookiesHeader.entrySet()) {
                    String key = entry3.getKey();
                    if (!loweredPartNames.contains(TextKt.toLowerCasePreservingASCIIRules(key)) && !nz1.m7903b(key, entry.getKey())) {
                        linkedHashMap2.put(entry3.getKey(), entry3.getValue());
                    }
                }
                return new Cookie(str3, strDecodeCookieValue, cookieEncoding, numValueOf, gMTDateFromCookieToGmtDate, str6, str7, zContainsKey, zContainsKey2, linkedHashMap2);
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public static final String renderCookieHeader(Cookie cookie) {
        cookie.getClass();
        return cookie.getName() + '=' + encodeCookieValue(cookie.getValue(), cookie.getEncoding());
    }

    public static final String renderSetCookieHeader(String str, String str2, CookieEncoding cookieEncoding, Integer num, GMTDate gMTDate, String str3, String str4, boolean z, boolean z2, Map<String, String> map, boolean z3) {
        str.getClass();
        str2.getClass();
        cookieEncoding.getClass();
        map.getClass();
        String str5 = assertCookieName(str) + '=' + encodeCookieValue(str2.toString(), cookieEncoding);
        String str6 = "";
        String str7 = num != null ? "Max-Age=" + num : "";
        String httpDate = gMTDate != null ? DateUtilsKt.toHttpDate(gMTDate) : null;
        String str8 = httpDate != null ? "Expires=" + ((Object) httpDate) : "";
        CookieEncoding cookieEncoding2 = CookieEncoding.RAW;
        List listM4763p0 = i10.m4763p0(str5, str7, str8, str3 != null ? "Domain=" + encodeCookieValue(str3.toString(), cookieEncoding2) : "", str4 != null ? "Path=" + encodeCookieValue(str4.toString(), cookieEncoding2) : "", z ? "Secure" : "", z2 ? "HttpOnly" : "");
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String strAssertCookieName = assertCookieName(entry.getKey());
            String value = entry.getValue();
            if (value != null) {
                strAssertCookieName = strAssertCookieName + '=' + encodeCookieValue(value.toString(), CookieEncoding.RAW);
            }
            arrayList.add(strAssertCookieName);
        }
        ArrayList arrayListM4372N0 = h10.m4372N0(arrayList, listM4763p0);
        if (z3) {
            String strName = cookieEncoding.name();
            str6 = strName == null ? "$x-enc" : "$x-enc=" + encodeCookieValue(strName.toString(), CookieEncoding.RAW);
        }
        ArrayList arrayListM4373O0 = h10.m4373O0(arrayListM4372N0, str6);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayListM4373O0) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        return h10.m4367I0(arrayList2, "; ", null, null, null, 62);
    }

    public static /* synthetic */ String renderSetCookieHeader$default(String str, String str2, CookieEncoding cookieEncoding, Integer num, GMTDate gMTDate, String str3, String str4, boolean z, boolean z2, Map map, boolean z3, int i, Object obj) {
        return renderSetCookieHeader(str, str2, (i & 4) != 0 ? CookieEncoding.URI_ENCODING : cookieEncoding, (i & 8) != 0 ? null : num, (i & 16) != 0 ? null : gMTDate, (i & 32) != 0 ? null : str3, (i & 64) == 0 ? str4 : null, (i & 128) != 0 ? false : z, (i & 256) == 0 ? z2 : false, (i & 512) != 0 ? nr0.f11321a : map, (i & 1024) != 0 ? true : z3);
    }

    private static final boolean shouldEscapeInCookies(char c) {
        return AbstractC2606oe.m8055J(c) || nz1.m7911j(c, 32) < 0 || cookieCharsShouldBeEscaped.contains(Character.valueOf(c));
    }

    private static final int toIntClamping(String str) {
        return (int) w95.m10944g(Long.parseLong(str), 0L, 2147483647L);
    }

    public static final String renderSetCookieHeader(Cookie cookie) {
        cookie.getClass();
        return renderSetCookieHeader$default(cookie.getName(), cookie.getValue(), cookie.getEncoding(), cookie.getMaxAgeInt(), cookie.getExpires(), cookie.getDomain(), cookie.getPath(), cookie.getSecure(), cookie.getHttpOnly(), cookie.getExtensions(), false, 1024, null);
    }
}
