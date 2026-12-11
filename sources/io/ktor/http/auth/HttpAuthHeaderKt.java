package io.ktor.http.auth;

import io.ktor.http.CookieUtilsKt;
import io.ktor.http.parsing.ParseException;
import io.ktor.util.date.GMTDateParser;
import io.ktor.utils.p007io.InternalAPI;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import p000.C0522cg;
import p000.i15;
import p000.lh2;
import p000.mr0;
import p000.o74;
import p000.ph2;
import p000.rm3;
import p000.si0;
import p000.vx5;
import p000.w95;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class HttpAuthHeaderKt {
    private static final Set<Character> TOKEN_EXTRA = i15.m4789u('!', '#', '$', '%', '&', '\'', Character.valueOf(GMTDateParser.ANY), '+', '-', '.', '^', '_', '`', '|', '~');
    private static final Set<Character> TOKEN68_EXTRA = i15.m4789u('-', '.', '_', '~', '+', '/');
    private static final rm3 token68Pattern = new rm3("[a-zA-Z0-9\\-._~+/]+=*");
    private static final rm3 escapeRegex = new rm3("\\\\.");

    private static final boolean isToken(char c) {
        if ('a' > c || c >= '{') {
            return ('A' <= c && c < '[') || CookieUtilsKt.isDigit(c) || TOKEN_EXTRA.contains(Character.valueOf(c));
        }
        return true;
    }

    private static final boolean isToken68(char c) {
        if ('a' > c || c >= '{') {
            return ('A' <= c && c < '[') || CookieUtilsKt.isDigit(c) || TOKEN68_EXTRA.contains(Character.valueOf(c));
        }
        return true;
    }

    private static final int matchParameter(String str, int i, Map<String, String> map) {
        int i2;
        int iSkipSpaces = skipSpaces(str, i);
        int i3 = iSkipSpaces;
        while (i3 < str.length() && isToken(str.charAt(i3))) {
            i3++;
        }
        String strM8005z1 = o74.m8005z1(str, w95.m10964z(iSkipSpaces, i3));
        int iSkipSpaces2 = skipSpaces(str, i3);
        if (iSkipSpaces2 == str.length() || str.charAt(iSkipSpaces2) != '=') {
            return i;
        }
        int iSkipSpaces3 = skipSpaces(str, iSkipSpaces2 + 1);
        boolean z = false;
        if (str.charAt(iSkipSpaces3) == '\"') {
            iSkipSpaces3++;
            i2 = iSkipSpaces3;
            boolean z2 = false;
            while (i2 < str.length() && (str.charAt(i2) != '\"' || z2)) {
                z2 = !z2 && str.charAt(i2) == '\\';
                i2++;
            }
            if (i2 == str.length()) {
                throw new ParseException("Expected closing quote'\"' in parameter", null, 2, null);
            }
            z = true;
        } else {
            i2 = iSkipSpaces3;
            while (i2 < str.length() && str.charAt(i2) != ' ' && str.charAt(i2) != ',') {
                i2++;
            }
        }
        String strM8005z2 = o74.m8005z1(str, w95.m10964z(iSkipSpaces3, i2));
        if (z) {
            strM8005z2 = unescaped(strM8005z2);
        }
        map.put(strM8005z1, strM8005z2);
        return z ? i2 + 1 : i2;
    }

    private static final int matchParameters(String str, int i, Map<String, String> map) {
        while (i > 0 && i < str.length()) {
            int iMatchParameter = matchParameter(str, i, map);
            if (iMatchParameter == i) {
                break;
            }
            i = skipDelimiter(str, iMatchParameter, ',');
        }
        return i;
    }

    private static final int matchToken68(String str, int i) {
        int iSkipSpaces = skipSpaces(str, i);
        while (iSkipSpaces < str.length() && isToken68(str.charAt(iSkipSpaces))) {
            iSkipSpaces++;
        }
        while (iSkipSpaces < str.length() && str.charAt(iSkipSpaces) == '=') {
            iSkipSpaces++;
        }
        return skipSpaces(str, iSkipSpaces);
    }

    private static final Integer nextChallengeIndex(List<HttpAuthHeader> list, HttpAuthHeader httpAuthHeader, int i, String str) {
        if (i != str.length() && str.charAt(i) != ',') {
            return null;
        }
        list.add(httpAuthHeader);
        if (i == str.length()) {
            return -1;
        }
        if (str.charAt(i) == ',') {
            return Integer.valueOf(i + 1);
        }
        C0522cg.m1953m("");
        return null;
    }

    private static final int parseAuthorizationHeader(String str, int i, List<HttpAuthHeader> list) {
        Integer numNextChallengeIndex;
        int iSkipSpaces = skipSpaces(str, i);
        int i2 = iSkipSpaces;
        while (i2 < str.length() && isToken(str.charAt(i2))) {
            i2++;
        }
        String strM8005z1 = o74.m8005z1(str, w95.m10964z(iSkipSpaces, i2));
        if (o74.m7986g1(strM8005z1)) {
            throw new ParseException("Invalid authScheme value: it should be token, can't be blank", null, 2, null);
        }
        int iSkipSpaces2 = skipSpaces(str, i2);
        Integer numNextChallengeIndex2 = nextChallengeIndex(list, new HttpAuthHeader.Parameterized(strM8005z1, mr0.f10746a, (HeaderValueEncoding) null, 4, (si0) null), iSkipSpaces2, str);
        if (numNextChallengeIndex2 != null) {
            return numNextChallengeIndex2.intValue();
        }
        int iMatchToken68 = matchToken68(str, iSkipSpaces2);
        String string = o74.m7974G1(o74.m8005z1(str, w95.m10964z(iSkipSpaces2, iMatchToken68))).toString();
        if (string.length() > 0 && (numNextChallengeIndex = nextChallengeIndex(list, new HttpAuthHeader.Single(strM8005z1, string), iMatchToken68, str)) != null) {
            return numNextChallengeIndex.intValue();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int iMatchParameters = matchParameters(str, iSkipSpaces2, linkedHashMap);
        list.add(new HttpAuthHeader.Parameterized(strM8005z1, linkedHashMap, (HeaderValueEncoding) null, 4, (si0) null));
        return iMatchParameters;
    }

    @InternalAPI
    public static final List<HttpAuthHeader> parseAuthorizationHeaders(String str) {
        str.getClass();
        ArrayList arrayList = new ArrayList();
        int authorizationHeader = 0;
        while (authorizationHeader != -1) {
            authorizationHeader = parseAuthorizationHeader(str, authorizationHeader, arrayList);
        }
        return arrayList;
    }

    private static final int skipDelimiter(String str, int i, char c) {
        int iSkipSpaces = skipSpaces(str, i);
        if (iSkipSpaces == str.length()) {
            return -1;
        }
        if (str.charAt(iSkipSpaces) == c) {
            return skipSpaces(str, iSkipSpaces + 1);
        }
        throw new ParseException("Expected delimiter " + c + " at position " + iSkipSpaces, null, 2, null);
    }

    private static final int skipSpaces(String str, int i) {
        while (i < str.length() && str.charAt(i) == ' ') {
            i++;
        }
        return i;
    }

    private static final String unescaped(String str) {
        rm3 rm3Var = escapeRegex;
        rm3Var.getClass();
        str.getClass();
        Matcher matcher = rm3Var.f14892a.matcher(str);
        matcher.getClass();
        int i = 0;
        ph2 ph2VarM10762a = vx5.m10762a(matcher, 0, str);
        if (ph2VarM10762a == null) {
            return str.toString();
        }
        int length = str.length();
        StringBuilder sb = new StringBuilder(length);
        do {
            sb.append((CharSequence) str, i, ph2VarM10762a.m8898b().f3315a);
            sb.append(unescaped$lambda$2(ph2VarM10762a));
            i = ph2VarM10762a.m8898b().f3316b + 1;
            ph2VarM10762a = ph2VarM10762a.m8899c();
            if (i >= length) {
                break;
            }
        } while (ph2VarM10762a != null);
        if (i < length) {
            sb.append((CharSequence) str, i, length);
        }
        return sb.toString();
    }

    private static final CharSequence unescaped$lambda$2(lh2 lh2Var) {
        lh2Var.getClass();
        String strGroup = ((ph2) lh2Var).f13441a.group();
        strGroup.getClass();
        return o74.m7973F1(1, strGroup);
    }

    public static final HttpAuthHeader parseAuthorizationHeader(String str) {
        str.getClass();
        int iSkipSpaces = skipSpaces(str, 0);
        int i = iSkipSpaces;
        while (i < str.length() && isToken(str.charAt(i))) {
            i++;
        }
        String strM8005z1 = o74.m8005z1(str, w95.m10964z(iSkipSpaces, i));
        int iSkipSpaces2 = skipSpaces(str, i);
        if (o74.m7986g1(strM8005z1)) {
            return null;
        }
        if (str.length() == iSkipSpaces2) {
            return new HttpAuthHeader.Parameterized(strM8005z1, mr0.f10746a, (HeaderValueEncoding) null, 4, (si0) null);
        }
        int iMatchToken68 = matchToken68(str, iSkipSpaces2);
        String string = o74.m7974G1(o74.m8005z1(str, w95.m10964z(iSkipSpaces2, iMatchToken68))).toString();
        if (string.length() > 0 && iMatchToken68 == str.length()) {
            return new HttpAuthHeader.Single(strM8005z1, string);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (matchParameters(str, iSkipSpaces2, linkedHashMap) == -1) {
            return new HttpAuthHeader.Parameterized(strM8005z1, linkedHashMap, (HeaderValueEncoding) null, 4, (si0) null);
        }
        throw new ParseException("Function parseAuthorizationHeader can parse only one header", null, 2, null);
    }
}
