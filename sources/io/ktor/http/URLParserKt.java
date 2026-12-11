package io.ktor.http;

import io.flutter.plugins.firebase.crashlytics.Constants;
import io.ktor.util.CharsetKt;
import java.util.List;
import kotlin.Unit;
import p000.AbstractC2606oe;
import p000.C0522cg;
import p000.h10;
import p000.jd1;
import p000.mr0;
import p000.n32;
import p000.nz1;
import p000.o74;
import p000.s70;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class URLParserKt {
    private static final List<String> ROOT_PATH = jd1.m6413S("");

    private static final int count(String str, int i, int i2, char c) {
        int i3 = 0;
        while (true) {
            int i4 = i + i3;
            if (i4 >= i2 || str.charAt(i4) != c) {
                break;
            }
            i3++;
        }
        return i3;
    }

    private static final void fillHost(URLBuilder uRLBuilder, String str, int i, int i2) {
        Integer numValueOf = Integer.valueOf(indexOfColonInHostPort(str, i, i2));
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : i2;
        uRLBuilder.setHost(str.substring(i, iIntValue));
        int i3 = iIntValue + 1;
        uRLBuilder.setPort(i3 < i2 ? Integer.parseInt(str.substring(i3, i2)) : 0);
    }

    private static final int findScheme(String str, int i, int i2) {
        int i3;
        int i4;
        char cCharAt = str.charAt(i);
        if (('a' > cCharAt || cCharAt >= '{') && ('A' > cCharAt || cCharAt >= '[')) {
            i3 = i;
            i4 = i3;
        } else {
            i3 = i;
            i4 = -1;
        }
        while (i3 < i2) {
            char cCharAt2 = str.charAt(i3);
            if (cCharAt2 == ':') {
                if (i4 == -1) {
                    return i3 - i;
                }
                C0522cg.m1952l(n32.m7629e(i4, "Illegal character in scheme at position "));
                return 0;
            }
            if (cCharAt2 == '#' || cCharAt2 == '/' || cCharAt2 == '?') {
                break;
            }
            if (i4 == -1 && (('a' > cCharAt2 || cCharAt2 >= '{') && (('A' > cCharAt2 || cCharAt2 >= '[') && (('0' > cCharAt2 || cCharAt2 >= ':') && cCharAt2 != '.' && cCharAt2 != '+' && cCharAt2 != '-')))) {
                i4 = i3;
            }
            i3++;
        }
        return -1;
    }

    public static final List<String> getROOT_PATH() {
        return ROOT_PATH;
    }

    private static final int indexOfColonInHostPort(String str, int i, int i2) {
        boolean z = false;
        while (i < i2) {
            char cCharAt = str.charAt(i);
            if (cCharAt != ':') {
                if (cCharAt == '[') {
                    z = true;
                } else if (cCharAt == ']') {
                    z = false;
                }
            } else if (!z) {
                return i;
            }
            i++;
        }
        return -1;
    }

    private static final boolean isLetter(char c) {
        char lowerCase = Character.toLowerCase(c);
        return 'a' <= lowerCase && lowerCase < '{';
    }

    private static final void parseFile(URLBuilder uRLBuilder, String str, int i, int i2, int i3) {
        if (i3 == 1) {
            uRLBuilder.setHost("");
            URLBuilderKt.setEncodedPath(uRLBuilder, str.substring(i, i2));
            return;
        }
        if (i3 != 2) {
            if (i3 != 3) {
                C0522cg.m1952l(n32.m7632h("Invalid file url: ", str));
                return;
            } else {
                uRLBuilder.setHost("");
                URLBuilderKt.setEncodedPath(uRLBuilder, "/".concat(str.substring(i, i2)));
                return;
            }
        }
        int iM7983d1 = o74.m7983d1(str, '/', i, 4);
        if (iM7983d1 == -1 || iM7983d1 == i2) {
            uRLBuilder.setHost(str.substring(i, i2));
        } else {
            uRLBuilder.setHost(str.substring(i, iM7983d1));
            URLBuilderKt.setEncodedPath(uRLBuilder, str.substring(iM7983d1, i2));
        }
    }

    private static final void parseFragment(URLBuilder uRLBuilder, String str, int i, int i2) {
        if (i >= i2 || str.charAt(i) != '#') {
            return;
        }
        uRLBuilder.setEncodedFragment(str.substring(i + 1, i2));
    }

    private static final void parseMailto(URLBuilder uRLBuilder, String str, int i, int i2) {
        int iM7984e1 = o74.m7984e1(str, "@", i, false, 4);
        if (iM7984e1 == -1) {
            C0522cg.m1952l(n32.m7633i("Invalid mailto url: ", str, ", it should contain '@'."));
        } else {
            uRLBuilder.setUser(CodecsKt.decodeURLPart$default(str.substring(i, iM7984e1), 0, 0, null, 7, null));
            uRLBuilder.setHost(str.substring(iM7984e1 + 1, i2));
        }
    }

    private static final int parseQuery(URLBuilder uRLBuilder, String str, int i, int i2) {
        int i3 = i + 1;
        if (i3 == i2) {
            uRLBuilder.setTrailingQuery(true);
            return i2;
        }
        int iM7983d1 = o74.m7983d1(str, '#', i3, 4);
        Integer numValueOf = Integer.valueOf(iM7983d1);
        if (iM7983d1 <= 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            i2 = numValueOf.intValue();
        }
        QueryKt.parseQueryString$default(str.substring(i3, i2), 0, 0, false, 6, null).forEach(new s70(uRLBuilder, 5));
        return i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit parseQuery$lambda$5(URLBuilder uRLBuilder, String str, List list) {
        str.getClass();
        list.getClass();
        uRLBuilder.getEncodedParameters().appendAll(str, list);
        return Unit.INSTANCE;
    }

    public static final URLBuilder takeFrom(URLBuilder uRLBuilder, String str) {
        uRLBuilder.getClass();
        str.getClass();
        if (o74.m7986g1(str)) {
            return uRLBuilder;
        }
        try {
            return takeFromUnsafe(uRLBuilder, str);
        } catch (Throwable th) {
            throw new URLParserException(str, th);
        }
    }

    public static final URLBuilder takeFromUnsafe(URLBuilder uRLBuilder, String str) {
        int iIntValue;
        uRLBuilder.getClass();
        str.getClass();
        int length = str.length();
        int i = 0;
        while (true) {
            if (i >= length) {
                i = -1;
                break;
            }
            if (!AbstractC2606oe.m8055J(str.charAt(i))) {
                break;
            }
            i++;
        }
        int length2 = str.length() - 1;
        if (length2 < 0) {
            length2 = -1;
            break;
        }
        while (true) {
            int i2 = length2 - 1;
            if (!AbstractC2606oe.m8055J(str.charAt(length2))) {
                break;
            }
            if (i2 < 0) {
                length2 = -1;
                break;
            }
            length2 = i2;
        }
        int i3 = length2 + 1;
        int iFindScheme = findScheme(str, i, i3);
        if (iFindScheme > 0) {
            uRLBuilder.setProtocol(URLProtocol.Companion.createOrDefault(str.substring(i, i + iFindScheme)));
            i += iFindScheme + 1;
        }
        int iCount = count(str, i, i3, '/');
        int query = i + iCount;
        if (nz1.m7903b(uRLBuilder.getProtocol().getName(), Constants.FILE)) {
            parseFile(uRLBuilder, str, query, i3, iCount);
            return uRLBuilder;
        }
        if (nz1.m7903b(uRLBuilder.getProtocol().getName(), "mailto")) {
            if (iCount == 0) {
                parseMailto(uRLBuilder, str, query, i3);
                return uRLBuilder;
            }
            C0522cg.m1952l("Failed requirement.");
            return null;
        }
        if (nz1.m7903b(uRLBuilder.getProtocol().getName(), "about")) {
            if (iCount == 0) {
                uRLBuilder.setHost(str.substring(query, i3));
                return uRLBuilder;
            }
            C0522cg.m1952l("Failed requirement.");
            return null;
        }
        if (nz1.m7903b(uRLBuilder.getProtocol().getName(), "tel")) {
            if (iCount == 0) {
                uRLBuilder.setHost(str.substring(query, i3));
                return uRLBuilder;
            }
            C0522cg.m1952l("Failed requirement.");
            return null;
        }
        if (iCount >= 2) {
            while (true) {
                int iM7985f1 = o74.m7985f1(str, CharsetKt.toCharArray("@/\\?#"), query, false);
                Integer numValueOf = Integer.valueOf(iM7985f1);
                if (iM7985f1 <= 0) {
                    numValueOf = null;
                }
                iIntValue = numValueOf != null ? numValueOf.intValue() : i3;
                if (iIntValue >= i3 || str.charAt(iIntValue) != '@') {
                    break;
                }
                int iIndexOfColonInHostPort = indexOfColonInHostPort(str, query, iIntValue);
                if (iIndexOfColonInHostPort != -1) {
                    uRLBuilder.setEncodedUser(str.substring(query, iIndexOfColonInHostPort));
                    uRLBuilder.setEncodedPassword(str.substring(iIndexOfColonInHostPort + 1, iIntValue));
                } else {
                    uRLBuilder.setEncodedUser(str.substring(query, iIntValue));
                }
                query = iIntValue + 1;
            }
            fillHost(uRLBuilder, str, query, iIntValue);
            query = iIntValue;
        }
        List<String> list = mr0.f10746a;
        if (query >= i3) {
            if (str.charAt(length2) == '/') {
                list = ROOT_PATH;
            }
            uRLBuilder.setEncodedPathSegments(list);
            return uRLBuilder;
        }
        uRLBuilder.setEncodedPathSegments(iCount == 0 ? h10.m4396z0(uRLBuilder.getEncodedPathSegments()) : list);
        int iM7985f2 = o74.m7985f1(str, CharsetKt.toCharArray("?#"), query, false);
        Integer numValueOf2 = iM7985f2 > 0 ? Integer.valueOf(iM7985f2) : null;
        int iIntValue2 = numValueOf2 != null ? numValueOf2.intValue() : i3;
        if (iIntValue2 > query) {
            String strSubstring = str.substring(query, iIntValue2);
            List<String> encodedPathSegments = (uRLBuilder.getEncodedPathSegments().size() == 1 && ((CharSequence) h10.m4361C0(uRLBuilder.getEncodedPathSegments())).length() == 0) ? list : uRLBuilder.getEncodedPathSegments();
            List<String> listM8002w1 = strSubstring.equals("/") ? ROOT_PATH : o74.m8002w1(strSubstring, new char[]{'/'});
            if (iCount == 1) {
                list = ROOT_PATH;
            }
            uRLBuilder.setEncodedPathSegments(h10.m4372N0(h10.m4372N0(listM8002w1, list), encodedPathSegments));
            query = iIntValue2;
        }
        if (query < i3 && str.charAt(query) == '?') {
            query = parseQuery(uRLBuilder, str, query, i3);
        }
        parseFragment(uRLBuilder, str, query, i3);
        return uRLBuilder;
    }
}
