package p000;

import io.ktor.sse.ServerSentEventKt;
import java.net.URL;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.function.Supplier;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class j74 {

    /* JADX INFO: renamed from: a */
    public static final String[] f8247a = {"", ServerSentEventKt.SPACE, "  ", "   ", "    ", "     ", "      ", "       ", "        ", "         ", "          ", "           ", "            ", "             ", "              ", "               ", "                ", "                 ", "                  ", "                   ", "                    "};

    /* JADX INFO: renamed from: b */
    public static final Pattern f8248b = Pattern.compile("^/(?>(?>\\.\\.?/)+)");

    /* JADX INFO: renamed from: c */
    public static final Pattern f8249c = Pattern.compile("^[a-zA-Z][a-zA-Z0-9+-.]*:");

    /* JADX INFO: renamed from: d */
    public static final Pattern f8250d = Pattern.compile("[\\x00-\\x1f]*");

    /* JADX INFO: renamed from: e */
    public static final se3 f8251e = new se3((Supplier) new C2134iy(5));

    /* JADX INFO: renamed from: a */
    public static void m6342a(StringBuilder sb, String str, boolean z) {
        int length = str.length();
        int iCharCount = 0;
        boolean z2 = false;
        boolean z3 = false;
        while (iCharCount < length) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (iCodePointAt == 32 || iCodePointAt == 9 || iCodePointAt == 10 || iCodePointAt == 12 || iCodePointAt == 13 || iCodePointAt == 160) {
                if ((!z || z2) && !z3) {
                    sb.append(' ');
                    z3 = true;
                }
            } else if (iCodePointAt != 8203 && iCodePointAt != 173) {
                sb.appendCodePoint(iCodePointAt);
                z3 = false;
                z2 = true;
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
    }

    /* JADX INFO: renamed from: b */
    public static StringBuilder m6343b() {
        return (StringBuilder) f8251e.m9817g();
    }

    /* JADX INFO: renamed from: c */
    public static boolean m6344c(String str, String... strArr) {
        for (String str2 : strArr) {
            if (str2.equals(str)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m6345d(String str, String[] strArr) {
        return Arrays.binarySearch(strArr, str) >= 0;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m6346e(char c) {
        if (c < 'a' || c > 'z') {
            return c >= 'A' && c <= 'Z';
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m6347f(String str) {
        if (str != null && !str.isEmpty()) {
            int length = str.length();
            for (int i = 0; i < length; i++) {
                if (!m6350i(str.codePointAt(i))) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: g */
    public static boolean m6348g(char c) {
        return c >= '0' && c <= '9';
    }

    /* JADX INFO: renamed from: h */
    public static boolean m6349h(char c) {
        if (m6348g(c)) {
            return true;
        }
        if (c < 'a' || c > 'f') {
            return c >= 'A' && c <= 'F';
        }
        return true;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m6350i(int i) {
        return i == 32 || i == 9 || i == 10 || i == 12 || i == 13;
    }

    /* JADX INFO: renamed from: j */
    public static String m6351j(String str, List list) {
        Iterator it = list.iterator();
        if (!it.hasNext()) {
            return "";
        }
        String string = it.next().toString();
        if (!it.hasNext()) {
            return string;
        }
        StringBuilder sbM6343b = m6343b();
        oq4.m8563C(sbM6343b);
        sbM6343b.append((Object) string);
        while (it.hasNext()) {
            Object next = it.next();
            sbM6343b.append(str);
            sbM6343b.append(next);
        }
        return m6352k(sbM6343b);
    }

    /* JADX INFO: renamed from: k */
    public static String m6352k(StringBuilder sb) {
        oq4.m8563C(sb);
        String string = sb.toString();
        if (sb.length() <= 8192) {
            sb.delete(0, sb.length());
            f8251e.m9824o(sb);
        }
        return string;
    }

    /* JADX INFO: renamed from: l */
    public static URL m6353l(URL url, String str) {
        String strReplaceAll = f8250d.matcher(str).replaceAll("");
        if (strReplaceAll.startsWith("?")) {
            strReplaceAll = url.getPath() + strReplaceAll;
        }
        URL url2 = new URL(url, strReplaceAll);
        String strReplaceFirst = f8248b.matcher(url2.getFile()).replaceFirst("/");
        if (url2.getRef() != null) {
            StringBuilder sbM7641q = n32.m7641q(strReplaceFirst, "#");
            sbM7641q.append(url2.getRef());
            strReplaceFirst = sbM7641q.toString();
        }
        return new URL(url2.getProtocol(), url2.getHost(), url2.getPort(), strReplaceFirst);
    }
}
