package okhttp3;

import androidx.webkit.ProxyConfig;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import okhttp3.internal._HostnamesCommonKt;
import okhttp3.internal._UtilCommonKt;
import okhttp3.internal.url._UrlKt;
import p000.C0522cg;
import p000.cy1;
import p000.i10;
import p000.j10;
import p000.n32;
import p000.nz1;
import p000.o74;
import p000.qg1;
import p000.v74;
import p000.w95;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class HttpUrl {
    public static final Companion Companion = new Companion();

    /* JADX INFO: renamed from: a */
    public final String f12024a;

    /* JADX INFO: renamed from: b */
    public final String f12025b;

    /* JADX INFO: renamed from: c */
    public final String f12026c;

    /* JADX INFO: renamed from: d */
    public final String f12027d;

    /* JADX INFO: renamed from: e */
    public final int f12028e;

    /* JADX INFO: renamed from: f */
    public final List f12029f;

    /* JADX INFO: renamed from: g */
    public final String f12030g;

    /* JADX INFO: renamed from: h */
    public final String f12031h;

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Builder {

        /* JADX INFO: renamed from: a */
        public String f12032a;

        /* JADX INFO: renamed from: d */
        public String f12035d;

        /* JADX INFO: renamed from: g */
        public ArrayList f12038g;

        /* JADX INFO: renamed from: h */
        public String f12039h;

        /* JADX INFO: renamed from: b */
        public String f12033b = "";

        /* JADX INFO: renamed from: c */
        public String f12034c = "";

        /* JADX INFO: renamed from: e */
        public int f12036e = -1;

        /* JADX INFO: renamed from: f */
        public final ArrayList f12037f = i10.m4764q0("");

        /* JADX INFO: renamed from: c */
        public static ArrayList m8221c(String str) {
            ArrayList arrayList = new ArrayList();
            int i = 0;
            while (i <= str.length()) {
                int iM7983d1 = o74.m7983d1(str, '&', i, 4);
                if (iM7983d1 == -1) {
                    iM7983d1 = str.length();
                }
                int iM7983d2 = o74.m7983d1(str, '=', i, 4);
                if (iM7983d2 == -1 || iM7983d2 > iM7983d1) {
                    arrayList.add(str.substring(i, iM7983d1));
                    arrayList.add(null);
                } else {
                    arrayList.add(str.substring(i, iM7983d2));
                    arrayList.add(str.substring(iM7983d2 + 1, iM7983d1));
                }
                i = iM7983d1 + 1;
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: a */
        public final HttpUrl m8222a() {
            ArrayList arrayList;
            String str = this.f12032a;
            if (str == null) {
                C0522cg.m1953m("scheme == null");
                return null;
            }
            String strM8526c = _UrlKt.m8526c(0, 0, 7, this.f12033b);
            String strM8526c2 = _UrlKt.m8526c(0, 0, 7, this.f12034c);
            String str2 = this.f12035d;
            if (str2 == null) {
                C0522cg.m1953m("host == null");
                return null;
            }
            int iM8225b = this.f12036e;
            if (iM8225b == -1) {
                Companion companion = HttpUrl.Companion;
                String str3 = this.f12032a;
                str3.getClass();
                companion.getClass();
                iM8225b = Companion.m8225b(str3);
            }
            ArrayList arrayList2 = this.f12037f;
            ArrayList arrayList3 = new ArrayList(j10.m6215t0(arrayList2, 10));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList3.add(_UrlKt.m8526c(0, 0, 7, (String) it.next()));
            }
            ArrayList<String> arrayList4 = this.f12038g;
            if (arrayList4 != null) {
                arrayList = new ArrayList(j10.m6215t0(arrayList4, 10));
                for (String str4 : arrayList4) {
                    arrayList.add(str4 != null ? _UrlKt.m8526c(0, 0, 3, str4) : null);
                }
            } else {
                arrayList = null;
            }
            String str5 = this.f12039h;
            return new HttpUrl(str, strM8526c, strM8526c2, str2, iM8225b, arrayList3, arrayList, str5 != null ? _UrlKt.m8526c(0, 0, 7, str5) : null, toString());
        }

        /* JADX WARN: Code duplicated, block: B:4:0x0025  */
        /* JADX INFO: renamed from: b */
        public final void m8223b(HttpUrl httpUrl, String str) {
            int i;
            char c;
            char c2;
            int iM8260e;
            int i2;
            char cCharAt;
            byte[] bArr = _UtilCommonKt.f12192a;
            int iM8265j = _UtilCommonKt.m8265j(0, str.length(), str);
            int iM8266k = _UtilCommonKt.m8266k(iM8265j, str.length(), str);
            if (iM8266k - iM8265j >= 2) {
                char cCharAt2 = str.charAt(iM8265j);
                if ((nz1.m7911j(cCharAt2, 97) >= 0 && nz1.m7911j(cCharAt2, 122) <= 0) || (nz1.m7911j(cCharAt2, 65) >= 0 && nz1.m7911j(cCharAt2, 90) <= 0)) {
                    i = iM8265j + 1;
                    while (true) {
                        if (i < iM8266k) {
                            char cCharAt3 = str.charAt(i);
                            if (('a' > cCharAt3 || cCharAt3 >= '{') && (('A' > cCharAt3 || cCharAt3 >= '[') && !(('0' <= cCharAt3 && cCharAt3 < ':') || cCharAt3 == '+' || cCharAt3 == '-' || cCharAt3 == '.'))) {
                                if (cCharAt3 == ':') {
                                    break;
                                } else {
                                    break;
                                }
                            }
                            i++;
                        }
                        i = -1;
                        break;
                    }
                } else {
                    i = -1;
                    break;
                }
            } else {
                i = -1;
                break;
            }
            if (i != -1) {
                if (v74.m10605S0(true, str, iM8265j, "https:")) {
                    this.f12032a = ProxyConfig.MATCH_HTTPS;
                    iM8265j += 6;
                } else if (!v74.m10605S0(true, str, iM8265j, "http:")) {
                    qg1.m9211t(str.substring(0, i), "Expected URL scheme 'http' or 'https' but was '");
                    return;
                } else {
                    this.f12032a = ProxyConfig.MATCH_HTTP;
                    iM8265j += 5;
                }
            } else {
                if (httpUrl == null) {
                    C0522cg.m1952l("Expected URL scheme 'http' or 'https' but no scheme was found for ".concat(str.length() > 6 ? o74.m7972E1(6, str).concat("...") : str));
                    return;
                }
                this.f12032a = httpUrl.f12024a;
            }
            int i3 = iM8265j;
            int i4 = 0;
            while (true) {
                c = '\\';
                c2 = '/';
                if (i3 >= iM8266k || !((cCharAt = str.charAt(i3)) == '/' || cCharAt == '\\')) {
                    break;
                }
                i4++;
                i3++;
            }
            ArrayList arrayList = this.f12037f;
            char c3 = '#';
            if (i4 >= 2 || httpUrl == null || !nz1.m7903b(httpUrl.f12024a, this.f12032a)) {
                int i5 = iM8265j + i4;
                boolean z = false;
                boolean z2 = false;
                while (true) {
                    iM8260e = _UtilCommonKt.m8260e(i5, iM8266k, str, "@/\\?#");
                    byte bCharAt = iM8260e != iM8266k ? str.charAt(iM8260e) : (byte) -1;
                    if (bCharAt == -1 || bCharAt == c3 || bCharAt == c2 || bCharAt == c || bCharAt == 63) {
                        break;
                    }
                    if (bCharAt == 64) {
                        if (z) {
                            this.f12034c += "%40" + _UrlKt.m8524a(str, i5, iM8260e, " \"':;<=>@[]^`{}|/\\?#", 112);
                        } else {
                            int iM8261f = _UtilCommonKt.m8261f(str, i5, iM8260e, ':');
                            String strM8524a = _UrlKt.m8524a(str, i5, iM8261f, " \"':;<=>@[]^`{}|/\\?#", 112);
                            if (z2) {
                                strM8524a = n32.m7636l(new StringBuilder(), this.f12033b, "%40", strM8524a);
                            }
                            this.f12033b = strM8524a;
                            if (iM8261f != iM8260e) {
                                this.f12034c = _UrlKt.m8524a(str, iM8261f + 1, iM8260e, " \"':;<=>@[]^`{}|/\\?#", 112);
                                z = true;
                            }
                            z2 = true;
                        }
                        i5 = iM8260e + 1;
                        c3 = '#';
                        c = '\\';
                        c2 = '/';
                    }
                }
                int i6 = i5;
                while (true) {
                    if (i6 < iM8260e) {
                        char cCharAt4 = str.charAt(i6);
                        if (cCharAt4 == ':') {
                            break;
                        }
                        if (cCharAt4 == '[') {
                            do {
                                i6++;
                                if (i6 >= iM8260e) {
                                    break;
                                }
                            } while (str.charAt(i6) != ']');
                        }
                        i6++;
                    } else {
                        i6 = iM8260e;
                        break;
                    }
                }
                int i7 = i6 + 1;
                if (i7 < iM8260e) {
                    this.f12035d = _HostnamesCommonKt.m8255b(_UrlKt.m8526c(i5, i6, 4, str));
                    try {
                        i2 = Integer.parseInt(_UrlKt.m8524a(str, i7, iM8260e, "", 120));
                        if (1 > i2 || i2 >= 65536) {
                            i2 = -1;
                        }
                    } catch (NumberFormatException unused) {
                    }
                    this.f12036e = i2;
                    if (i2 == -1) {
                        throw new IllegalArgumentException(("Invalid URL port: \"" + str.substring(i7, iM8260e) + '\"').toString());
                    }
                } else {
                    this.f12035d = _HostnamesCommonKt.m8255b(_UrlKt.m8526c(i5, i6, 4, str));
                    Companion companion = HttpUrl.Companion;
                    String str2 = this.f12032a;
                    str2.getClass();
                    companion.getClass();
                    this.f12036e = Companion.m8225b(str2);
                }
                if (this.f12035d == null) {
                    throw new IllegalArgumentException(("Invalid URL host: \"" + str.substring(i5, i6) + '\"').toString());
                }
                iM8265j = iM8260e;
            } else {
                this.f12033b = httpUrl.m8217e();
                this.f12034c = httpUrl.m8213a();
                this.f12035d = httpUrl.f12027d;
                this.f12036e = httpUrl.f12028e;
                arrayList.clear();
                arrayList.addAll(httpUrl.m8215c());
                if (iM8265j == iM8266k || str.charAt(iM8265j) == '#') {
                    String strM8216d = httpUrl.m8216d();
                    this.f12038g = strM8216d != null ? m8221c(_UrlKt.m8524a(strM8216d, 0, 0, " \"'<>#", 83)) : null;
                }
            }
            int iM8260e2 = _UtilCommonKt.m8260e(iM8265j, iM8266k, str, "?#");
            if (iM8265j != iM8260e2) {
                char cCharAt5 = str.charAt(iM8265j);
                if (cCharAt5 == '/' || cCharAt5 == '\\') {
                    arrayList.clear();
                    arrayList.add("");
                    iM8265j++;
                } else {
                    arrayList.set(arrayList.size() - 1, "");
                }
                while (iM8265j < iM8260e2) {
                    int iM8260e3 = _UtilCommonKt.m8260e(iM8265j, iM8260e2, str, "/\\");
                    boolean z3 = iM8260e3 < iM8260e2;
                    String strM8524a2 = _UrlKt.m8524a(str, iM8265j, iM8260e3, " \"<>^`{}|/\\?#", 112);
                    if (!strM8524a2.equals(".") && !strM8524a2.equalsIgnoreCase("%2e")) {
                        if (!strM8524a2.equals("..") && !strM8524a2.equalsIgnoreCase("%2e.") && !strM8524a2.equalsIgnoreCase(".%2e") && !strM8524a2.equalsIgnoreCase("%2e%2e")) {
                            if (((CharSequence) arrayList.get(arrayList.size() - 1)).length() == 0) {
                                arrayList.set(arrayList.size() - 1, strM8524a2);
                            } else {
                                arrayList.add(strM8524a2);
                            }
                            if (z3) {
                                arrayList.add("");
                            }
                        } else if (((String) arrayList.remove(arrayList.size() - 1)).length() != 0 || arrayList.isEmpty()) {
                            arrayList.add("");
                        } else {
                            arrayList.set(arrayList.size() - 1, "");
                        }
                    }
                    iM8265j = z3 ? iM8260e3 + 1 : iM8260e3;
                }
            }
            if (iM8260e2 < iM8266k && str.charAt(iM8260e2) == '?') {
                int iM8261f2 = _UtilCommonKt.m8261f(str, iM8260e2, iM8266k, '#');
                this.f12038g = m8221c(_UrlKt.m8524a(str, iM8260e2 + 1, iM8261f2, " \"'<>#", 80));
                iM8260e2 = iM8261f2;
            }
            if (iM8260e2 >= iM8266k || str.charAt(iM8260e2) != '#') {
                return;
            }
            this.f12039h = _UrlKt.m8524a(str, iM8260e2 + 1, iM8266k, "", 48);
        }

        /* JADX WARN: Code duplicated, block: B:32:0x008c  */
        public final String toString() {
            StringBuilder sb = new StringBuilder();
            String str = this.f12032a;
            if (str != null) {
                sb.append(str);
                sb.append("://");
            } else {
                sb.append("//");
            }
            if (this.f12033b.length() > 0 || this.f12034c.length() > 0) {
                sb.append(this.f12033b);
                if (this.f12034c.length() > 0) {
                    sb.append(':');
                    sb.append(this.f12034c);
                }
                sb.append('@');
            }
            String str2 = this.f12035d;
            if (str2 != null) {
                if (o74.m7976W0(str2, ':')) {
                    sb.append('[');
                    sb.append(this.f12035d);
                    sb.append(']');
                } else {
                    sb.append(this.f12035d);
                }
            }
            int iM8225b = this.f12036e;
            if (iM8225b != -1 || this.f12032a != null) {
                if (iM8225b == -1) {
                    Companion companion = HttpUrl.Companion;
                    String str3 = this.f12032a;
                    str3.getClass();
                    companion.getClass();
                    iM8225b = Companion.m8225b(str3);
                }
                String str4 = this.f12032a;
                if (str4 != null) {
                    HttpUrl.Companion.getClass();
                    if (iM8225b != Companion.m8225b(str4)) {
                        sb.append(':');
                        sb.append(iM8225b);
                    }
                } else {
                    sb.append(':');
                    sb.append(iM8225b);
                }
            }
            ArrayList arrayList = this.f12037f;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                sb.append('/');
                sb.append((String) arrayList.get(i));
            }
            if (this.f12038g != null) {
                sb.append('?');
                Companion companion2 = HttpUrl.Companion;
                ArrayList arrayList2 = this.f12038g;
                arrayList2.getClass();
                Companion.m8224a(companion2, arrayList2, sb);
            }
            if (this.f12039h != null) {
                sb.append('#');
                sb.append(this.f12039h);
            }
            return sb.toString();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        /* JADX INFO: renamed from: a */
        public static final void m8224a(Companion companion, List list, StringBuilder sb) {
            companion.getClass();
            cy1 cy1VarM10962x = w95.m10962x(w95.m10964z(0, list.size()), 2);
            int i = cy1VarM10962x.f3315a;
            int i2 = cy1VarM10962x.f3316b;
            int i3 = cy1VarM10962x.f3317c;
            if ((i3 <= 0 || i > i2) && (i3 >= 0 || i2 > i)) {
                return;
            }
            while (true) {
                String str = (String) list.get(i);
                String str2 = (String) list.get(i + 1);
                if (i > 0) {
                    sb.append('&');
                }
                sb.append(str);
                if (str2 != null) {
                    sb.append('=');
                    sb.append(str2);
                }
                if (i == i2) {
                    return;
                } else {
                    i += i3;
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public static int m8225b(String str) {
            str.getClass();
            if (str.equals(ProxyConfig.MATCH_HTTP)) {
                return 80;
            }
            return str.equals(ProxyConfig.MATCH_HTTPS) ? 443 : -1;
        }
    }

    public HttpUrl(String str, String str2, String str3, String str4, int i, ArrayList arrayList, ArrayList arrayList2, String str5, String str6) {
        this.f12024a = str;
        this.f12025b = str2;
        this.f12026c = str3;
        this.f12027d = str4;
        this.f12028e = i;
        this.f12029f = arrayList2;
        this.f12030g = str5;
        this.f12031h = str6;
    }

    /* JADX INFO: renamed from: a */
    public final String m8213a() {
        if (this.f12026c.length() == 0) {
            return "";
        }
        int length = this.f12024a.length() + 3;
        String str = this.f12031h;
        return str.substring(o74.m7983d1(str, ':', length, 4) + 1, o74.m7983d1(str, '@', 0, 6));
    }

    /* JADX INFO: renamed from: b */
    public final String m8214b() {
        int length = this.f12024a.length() + 3;
        String str = this.f12031h;
        int iM7983d1 = o74.m7983d1(str, '/', length, 4);
        return str.substring(iM7983d1, _UtilCommonKt.m8260e(iM7983d1, str.length(), str, "?#"));
    }

    /* JADX INFO: renamed from: c */
    public final ArrayList m8215c() {
        int length = this.f12024a.length() + 3;
        String str = this.f12031h;
        int iM7983d1 = o74.m7983d1(str, '/', length, 4);
        int iM8260e = _UtilCommonKt.m8260e(iM7983d1, str.length(), str, "?#");
        ArrayList arrayList = new ArrayList();
        while (iM7983d1 < iM8260e) {
            int i = iM7983d1 + 1;
            int iM8261f = _UtilCommonKt.m8261f(str, i, iM8260e, '/');
            arrayList.add(str.substring(i, iM8261f));
            iM7983d1 = iM8261f;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: d */
    public final String m8216d() {
        if (this.f12029f == null) {
            return null;
        }
        String str = this.f12031h;
        int iM7983d1 = o74.m7983d1(str, '?', 0, 6) + 1;
        return str.substring(iM7983d1, _UtilCommonKt.m8261f(str, iM7983d1, str.length(), '#'));
    }

    /* JADX INFO: renamed from: e */
    public final String m8217e() {
        if (this.f12025b.length() == 0) {
            return "";
        }
        int length = this.f12024a.length() + 3;
        String str = this.f12031h;
        return str.substring(length, _UtilCommonKt.m8260e(length, str.length(), str, ":@"));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof HttpUrl) && ((HttpUrl) obj).f12031h.equals(this.f12031h);
    }

    /* JADX INFO: renamed from: f */
    public final boolean m8218f() {
        return nz1.m7903b(this.f12024a, ProxyConfig.MATCH_HTTPS);
    }

    /* JADX INFO: renamed from: g */
    public final String m8219g() {
        Builder builder;
        try {
            builder = new Builder();
            builder.m8223b(this, "/...");
        } catch (IllegalArgumentException unused) {
            builder = null;
        }
        builder.getClass();
        builder.f12033b = _UrlKt.m8524a("", 0, 0, " \"':;<=>@[]^`{}|/\\?#", 123);
        builder.f12034c = _UrlKt.m8524a("", 0, 0, " \"':;<=>@[]^`{}|/\\?#", 123);
        return builder.m8222a().f12031h;
    }

    /* JADX INFO: renamed from: h */
    public final URI m8220h() {
        String strSubstring;
        String strReplaceAll;
        Builder builder = new Builder();
        String str = this.f12024a;
        builder.f12032a = str;
        builder.f12033b = m8217e();
        builder.f12034c = m8213a();
        builder.f12035d = this.f12027d;
        Companion.getClass();
        int iM8225b = Companion.m8225b(str);
        int i = this.f12028e;
        if (i == iM8225b) {
            i = -1;
        }
        builder.f12036e = i;
        ArrayList arrayList = builder.f12037f;
        arrayList.clear();
        arrayList.addAll(m8215c());
        String strM8216d = m8216d();
        builder.f12038g = strM8216d != null ? Builder.m8221c(_UrlKt.m8524a(strM8216d, 0, 0, " \"'<>#", 83)) : null;
        if (this.f12030g == null) {
            strSubstring = null;
        } else {
            String str2 = this.f12031h;
            strSubstring = str2.substring(o74.m7983d1(str2, '#', 0, 6) + 1);
        }
        builder.f12039h = strSubstring;
        String str3 = builder.f12035d;
        if (str3 != null) {
            Pattern patternCompile = Pattern.compile("[\"<>^`{|}]");
            patternCompile.getClass();
            strReplaceAll = patternCompile.matcher(str3).replaceAll("");
            strReplaceAll.getClass();
        } else {
            strReplaceAll = null;
        }
        builder.f12035d = strReplaceAll;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.set(i2, _UrlKt.m8524a((String) arrayList.get(i2), 0, 0, "[]", 99));
        }
        ArrayList arrayList2 = builder.f12038g;
        if (arrayList2 != null) {
            int size2 = arrayList2.size();
            for (int i3 = 0; i3 < size2; i3++) {
                String str4 = (String) arrayList2.get(i3);
                arrayList2.set(i3, str4 != null ? _UrlKt.m8524a(str4, 0, 0, "\\^`{|}", 67) : null);
            }
        }
        String str5 = builder.f12039h;
        builder.f12039h = str5 != null ? _UrlKt.m8524a(str5, 0, 0, " \"#<>\\^`{|}", 35) : null;
        String string = builder.toString();
        try {
            return new URI(string);
        } catch (URISyntaxException e) {
            try {
                Pattern patternCompile2 = Pattern.compile("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]");
                patternCompile2.getClass();
                String strReplaceAll2 = patternCompile2.matcher(string).replaceAll("");
                strReplaceAll2.getClass();
                URI uriCreate = URI.create(strReplaceAll2);
                uriCreate.getClass();
                return uriCreate;
            } catch (Exception unused) {
                qg1.m9205m(e);
                return null;
            }
        }
    }

    public final int hashCode() {
        return this.f12031h.hashCode();
    }

    public final String toString() {
        return this.f12031h;
    }
}
