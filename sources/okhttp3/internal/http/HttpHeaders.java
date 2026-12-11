package okhttp3.internal.http;

import io.ktor.client.utils.CacheControl;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import okhttp3.Challenge;
import okhttp3.Cookie;
import okhttp3.CookieJar;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.Response;
import okhttp3.internal._HostnamesCommonKt;
import okhttp3.internal._UtilCommonKt;
import okhttp3.internal._UtilJvmKt;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;
import p000.C0522cg;
import p000.C1331du;
import p000.C1545hu;
import p000.C2542my;
import p000.C2714qs;
import p000.ba0;
import p000.mr0;
import p000.nr0;
import p000.nz1;
import p000.o74;
import p000.v74;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class HttpHeaders {

    /* JADX INFO: renamed from: a */
    public static final C1545hu f12435a;

    /* JADX INFO: renamed from: b */
    public static final C1545hu f12436b;

    static {
        C1545hu.Companion.getClass();
        f12435a = C1331du.m3192c("\"\\");
        f12436b = C1331du.m3192c("\t ,=");
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m8410a(Response response) {
        if (nz1.m7903b(response.f12149a.f12121b, "HEAD")) {
            return false;
        }
        int i = response.f12152d;
        return (((i >= 100 && i < 200) || i == 204 || i == 304) && _UtilJvmKt.m8277e(response) == -1 && !"chunked".equalsIgnoreCase(Response.m8240i("Transfer-Encoding", response))) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0080  */
    /* JADX WARN: Code duplicated, block: B:52:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:76:0x0102 A[EDGE_INSN: B:76:0x0102->B:64:0x0102 BREAK  A[LOOP:2: B:22:0x006d->B:63:0x00ff], SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    public static final void m8411b(C2714qs c2714qs, ArrayList arrayList) throws EOFException {
        String strM8412c;
        while (true) {
            String strM8412c2 = null;
            while (true) {
                if (strM8412c2 == null) {
                    m8414e(c2714qs);
                    strM8412c2 = m8412c(c2714qs);
                    if (strM8412c2 == null) {
                        return;
                    }
                }
                boolean zM8414e = m8414e(c2714qs);
                String strM8412c3 = m8412c(c2714qs);
                if (strM8412c3 == null) {
                    if (c2714qs.mo1224e()) {
                        arrayList.add(new Challenge(strM8412c2, nr0.f11321a));
                        return;
                    }
                    return;
                }
                int iM8271p = _UtilCommonKt.m8271p(c2714qs);
                boolean zM8414e2 = m8414e(c2714qs);
                if (zM8414e || !(zM8414e2 || c2714qs.mo1224e())) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    int iM8271p2 = _UtilCommonKt.m8271p(c2714qs) + iM8271p;
                    while (true) {
                        if (strM8412c3 != null) {
                            if (iM8271p2 != 0) {
                                break;
                                break;
                            }
                            if (iM8271p2 <= 1) {
                                return;
                            }
                            if (c2714qs.mo1224e()) {
                                strM8412c = m8412c(c2714qs);
                            } else {
                                strM8412c = m8412c(c2714qs);
                            }
                            if (strM8412c != null) {
                                return;
                            }
                            if (m8414e(c2714qs)) {
                            }
                            strM8412c3 = null;
                        } else {
                            strM8412c3 = m8412c(c2714qs);
                            if (!m8414e(c2714qs)) {
                                iM8271p2 = _UtilCommonKt.m8271p(c2714qs);
                                if (iM8271p2 != 0) {
                                    break;
                                }
                                if (iM8271p2 <= 1 || m8414e(c2714qs)) {
                                    return;
                                }
                                if (c2714qs.mo1224e() || c2714qs.m9347z(0L) != 34) {
                                    strM8412c = m8412c(c2714qs);
                                } else {
                                    if (c2714qs.readByte() != 34) {
                                        C0522cg.m1952l("Failed requirement.");
                                        return;
                                    }
                                    C2714qs c2714qs2 = new C2714qs();
                                    while (true) {
                                        long jMo1226n = c2714qs.mo1226n(f12435a);
                                        if (jMo1226n != -1) {
                                            if (c2714qs.m9347z(jMo1226n) == 34) {
                                                c2714qs2.mo3071v(jMo1226n, c2714qs);
                                                c2714qs.readByte();
                                                strM8412c = c2714qs2.m9332X();
                                                break;
                                            } else if (c2714qs.f14365b != jMo1226n + 1) {
                                                c2714qs2.mo3071v(jMo1226n, c2714qs);
                                                c2714qs.readByte();
                                                c2714qs2.mo3071v(1L, c2714qs);
                                            }
                                        }
                                        strM8412c = null;
                                        break;
                                    }
                                }
                                if (strM8412c != null || ((String) linkedHashMap.put(strM8412c3, strM8412c)) != null) {
                                    return;
                                }
                                if (m8414e(c2714qs) && !c2714qs.mo1224e()) {
                                    return;
                                } else {
                                    strM8412c3 = null;
                                }
                            } else {
                                break;
                            }
                        }
                    }
                    arrayList.add(new Challenge(strM8412c2, linkedHashMap));
                    strM8412c2 = strM8412c3;
                } else {
                    StringBuilder sbM1381t = ba0.m1381t(strM8412c3);
                    sbM1381t.append(v74.m10602P0(iM8271p, "="));
                    Map mapSingletonMap = Collections.singletonMap(null, sbM1381t.toString());
                    mapSingletonMap.getClass();
                    arrayList.add(new Challenge(strM8412c2, mapSingletonMap));
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static final String m8412c(C2714qs c2714qs) {
        long jMo1226n = c2714qs.mo1226n(f12436b);
        if (jMo1226n == -1) {
            jMo1226n = c2714qs.f14365b;
        }
        if (jMo1226n != 0) {
            return c2714qs.m9331W(jMo1226n, C2542my.f10865b);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:18:0x0077  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    public static final void m8413d(CookieJar cookieJar, HttpUrl httpUrl, Headers headers) {
        List listUnmodifiableList;
        int i;
        Cookie cookie;
        long j;
        Cookie cookie2;
        String strSubstring;
        cookieJar.getClass();
        httpUrl.getClass();
        headers.getClass();
        if (cookieJar == CookieJar.f12007a) {
            return;
        }
        Cookie.Companion.getClass();
        List listM8208f = headers.m8208f("Set-Cookie");
        int size = listM8208f.size();
        int i2 = 0;
        int i3 = 0;
        ArrayList arrayList = null;
        while (i3 < size) {
            String str = (String) listM8208f.get(i3);
            str.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            char c = ';';
            int iM8262g = _UtilCommonKt.m8262g(str, ';', i2, i2, 6);
            char c2 = '=';
            int iM8262g2 = _UtilCommonKt.m8262g(str, '=', i2, iM8262g, 2);
            if (iM8262g2 == iM8262g) {
                i = i2;
                cookie = null;
            } else {
                int iM8265j = _UtilCommonKt.m8265j(i2, iM8262g2, str);
                String strSubstring2 = str.substring(iM8265j, _UtilCommonKt.m8266k(iM8265j, iM8262g2, str));
                if (strSubstring2.length() != 0 && _UtilCommonKt.m8264i(strSubstring2) == -1) {
                    int iM8265j2 = _UtilCommonKt.m8265j(iM8262g2 + 1, iM8262g, str);
                    String strSubstring3 = str.substring(iM8265j2, _UtilCommonKt.m8266k(iM8265j2, iM8262g, str));
                    if (_UtilCommonKt.m8264i(strSubstring3) == -1) {
                        int i4 = iM8262g + 1;
                        int length = str.length();
                        int i5 = i2;
                        int i6 = i5;
                        int i7 = i6;
                        long j2 = -1;
                        long jM8193b = 253402300799999L;
                        String strSubstring4 = null;
                        String str2 = null;
                        boolean z = true;
                        String str3 = null;
                        while (true) {
                            if (i4 >= length) {
                                if (j2 == Long.MIN_VALUE) {
                                    j = Long.MIN_VALUE;
                                } else if (j2 != -1) {
                                    long j3 = jCurrentTimeMillis + (j2 <= 9223372036854775L ? j2 * 1000 : Long.MAX_VALUE);
                                    j = (j3 < jCurrentTimeMillis || j3 > 253402300799999L) ? 253402300799999L : j3;
                                } else {
                                    j = jM8193b;
                                }
                                String str4 = httpUrl.f12027d;
                                if (str2 != null) {
                                    if (!nz1.m7903b(str4, str2) && (!v74.m10598L0(str4, str2, false) || str4.charAt((str4.length() - str2.length()) - 1) != '.' || _HostnamesCommonKt.f12191a.m9609b(str4))) {
                                        i = 0;
                                        cookie2 = null;
                                    }
                                    cookie = cookie2;
                                    break;
                                }
                                str2 = str4;
                                if (str4.length() != str2.length()) {
                                    PublicSuffixDatabase.Companion.getClass();
                                    if (PublicSuffixDatabase.f12665d.m8515a(str2) == null) {
                                        i = 0;
                                        cookie2 = null;
                                    }
                                    cookie = cookie2;
                                    break;
                                }
                                i = 0;
                                if (strSubstring4 == null || !v74.m10604R0(strSubstring4, "/", false)) {
                                    String strM8214b = httpUrl.m8214b();
                                    int iM7988i1 = o74.m7988i1(strM8214b, 0, 6, '/');
                                    strSubstring4 = iM7988i1 != 0 ? strM8214b.substring(0, iM7988i1) : "/";
                                }
                                cookie2 = new Cookie(strSubstring2, strSubstring3, j, str2, strSubstring4, i7, i5, i6, z, str3);
                                cookie = cookie2;
                                break;
                            }
                            int iM8261f = _UtilCommonKt.m8261f(str, i4, length, c);
                            int iM8261f2 = _UtilCommonKt.m8261f(str, i4, iM8261f, c2);
                            int iM8265j3 = _UtilCommonKt.m8265j(i4, iM8261f2, str);
                            String strSubstring5 = str.substring(iM8265j3, _UtilCommonKt.m8266k(iM8265j3, iM8261f2, str));
                            if (iM8261f2 < iM8261f) {
                                int iM8265j4 = _UtilCommonKt.m8265j(iM8261f2 + 1, iM8261f, str);
                                strSubstring = str.substring(iM8265j4, _UtilCommonKt.m8266k(iM8265j4, iM8261f, str));
                            } else {
                                strSubstring = "";
                            }
                            if (strSubstring5.equalsIgnoreCase("expires")) {
                                try {
                                    jM8193b = Cookie.Companion.m8193b(strSubstring.length(), strSubstring);
                                    i6 = 1;
                                } catch (NumberFormatException | IllegalArgumentException unused) {
                                }
                            } else if (strSubstring5.equalsIgnoreCase(CacheControl.MAX_AGE)) {
                                try {
                                    j2 = Long.parseLong(strSubstring);
                                    if (j2 <= 0) {
                                        j2 = Long.MIN_VALUE;
                                    }
                                } catch (NumberFormatException e) {
                                    Pattern patternCompile = Pattern.compile("-?\\d+");
                                    patternCompile.getClass();
                                    if (!patternCompile.matcher(strSubstring).matches()) {
                                        throw e;
                                    }
                                    j2 = v74.m10604R0(strSubstring, "-", false) ? Long.MIN_VALUE : Long.MAX_VALUE;
                                }
                                i6 = 1;
                            } else if (strSubstring5.equalsIgnoreCase("domain")) {
                                if (v74.m10598L0(strSubstring, ".", false)) {
                                    throw new IllegalArgumentException("Failed requirement.");
                                }
                                String strM8255b = _HostnamesCommonKt.m8255b(o74.m7995p1(strSubstring, "."));
                                if (strM8255b == null) {
                                    throw new IllegalArgumentException();
                                }
                                str2 = strM8255b;
                                z = false;
                            } else if (strSubstring5.equalsIgnoreCase("path")) {
                                strSubstring4 = strSubstring;
                            } else if (strSubstring5.equalsIgnoreCase("secure")) {
                                i7 = 1;
                            } else if (strSubstring5.equalsIgnoreCase("httponly")) {
                                i5 = 1;
                            } else if (strSubstring5.equalsIgnoreCase("samesite")) {
                                str3 = strSubstring;
                            }
                            i4 = iM8261f + 1;
                            c = ';';
                            c2 = '=';
                        }
                    } else {
                        i = i2;
                        cookie = null;
                    }
                } else {
                    i = i2;
                    cookie = null;
                }
            }
            if (cookie != null) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(cookie);
            }
            i3++;
            i2 = i;
        }
        if (arrayList != null) {
            listUnmodifiableList = Collections.unmodifiableList(arrayList);
            listUnmodifiableList.getClass();
        } else {
            listUnmodifiableList = null;
        }
        if (listUnmodifiableList == null) {
            listUnmodifiableList = mr0.f10746a;
        }
        if (listUnmodifiableList.isEmpty()) {
            return;
        }
        cookieJar.mo8195b(httpUrl, listUnmodifiableList);
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m8414e(C2714qs c2714qs) throws EOFException {
        boolean z = false;
        while (!c2714qs.mo1224e()) {
            byte bM9347z = c2714qs.m9347z(0L);
            if (bM9347z != 44) {
                if (bM9347z != 32 && bM9347z != 9) {
                    break;
                }
                c2714qs.readByte();
            } else {
                c2714qs.readByte();
                z = true;
            }
        }
        return z;
    }
}
