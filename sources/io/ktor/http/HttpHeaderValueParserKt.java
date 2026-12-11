package io.ktor.http;

import androidx.webkit.ProxyConfig;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import p000.c93;
import p000.cb1;
import p000.h10;
import p000.i62;
import p000.j10;
import p000.mr0;
import p000.nz1;
import p000.o74;
import p000.tx3;
import p000.w52;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class HttpHeaderValueParserKt {
    private static final boolean nextIsDelimiterOrEnd(String str, int i) {
        int i2 = i + 1;
        while (i2 < str.length() && str.charAt(i2) == ' ') {
            i2++;
        }
        return i2 == str.length() || str.charAt(i2) == ';' || str.charAt(i2) == ',';
    }

    public static final List<HeaderValue> parseAndSortContentTypeHeader(String str) {
        List<HeaderValue> headerValue = parseHeaderValue(str);
        final Comparator comparator = new Comparator() { // from class: io.ktor.http.HttpHeaderValueParserKt$parseAndSortContentTypeHeader$$inlined$compareByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return Double.valueOf(((HeaderValue) t2).getQuality()).compareTo(Double.valueOf(((HeaderValue) t).getQuality()));
            }
        };
        final Comparator comparator2 = new Comparator() { // from class: io.ktor.http.HttpHeaderValueParserKt$parseAndSortContentTypeHeader$$inlined$thenBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) throws BadContentTypeFormatException {
                int iCompare = comparator.compare(t, t2);
                if (iCompare != 0) {
                    return iCompare;
                }
                ContentType.Companion companion = ContentType.Companion;
                ContentType contentType = companion.parse(((HeaderValue) t).getValue());
                int i = nz1.m7903b(contentType.getContentType(), ProxyConfig.MATCH_ALL_SCHEMES) ? 2 : 0;
                if (nz1.m7903b(contentType.getContentSubtype(), ProxyConfig.MATCH_ALL_SCHEMES)) {
                    i++;
                }
                Integer numValueOf = Integer.valueOf(i);
                ContentType contentType2 = companion.parse(((HeaderValue) t2).getValue());
                int i2 = nz1.m7903b(contentType2.getContentType(), ProxyConfig.MATCH_ALL_SCHEMES) ? 2 : 0;
                if (nz1.m7903b(contentType2.getContentSubtype(), ProxyConfig.MATCH_ALL_SCHEMES)) {
                    i2++;
                }
                return numValueOf.compareTo(Integer.valueOf(i2));
            }
        };
        return h10.m4381W0(headerValue, new Comparator() { // from class: io.ktor.http.HttpHeaderValueParserKt$parseAndSortContentTypeHeader$$inlined$thenByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int iCompare = comparator2.compare(t, t2);
                return iCompare != 0 ? iCompare : Integer.valueOf(((HeaderValue) t2).getParams().size()).compareTo(Integer.valueOf(((HeaderValue) t).getParams().size()));
            }
        });
    }

    public static final List<HeaderValue> parseAndSortHeader(String str) {
        return h10.m4381W0(parseHeaderValue(str), new Comparator() { // from class: io.ktor.http.HttpHeaderValueParserKt$parseAndSortHeader$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return Double.valueOf(((HeaderValue) t2).getQuality()).compareTo(Double.valueOf(((HeaderValue) t).getQuality()));
            }
        });
    }

    public static final List<HeaderValue> parseHeaderValue(String str, boolean z) {
        if (str == null) {
            return mr0.f10746a;
        }
        w52 w52VarM10190r = tx3.m10190r(i62.f6986b, new cb1(13));
        int headerValueItem = 0;
        while (headerValueItem <= str.length() - 1) {
            headerValueItem = parseHeaderValueItem(str, headerValueItem, w52VarM10190r, z);
        }
        return valueOrEmpty(w52VarM10190r);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ArrayList parseHeaderValue$lambda$4() {
        return new ArrayList();
    }

    private static final int parseHeaderValueItem(String str, int i, w52 w52Var, boolean z) {
        w52 w52VarM10190r = tx3.m10190r(i62.f6986b, new cb1(14));
        Integer numValueOf = z ? Integer.valueOf(i) : null;
        int headerValueParameter = i;
        while (headerValueParameter <= o74.m7980a1(str)) {
            char cCharAt = str.charAt(headerValueParameter);
            if (cCharAt == ',') {
                ((ArrayList) w52Var.getValue()).add(new HeaderValue(subtrim(str, i, numValueOf != null ? numValueOf.intValue() : headerValueParameter), valueOrEmpty(w52VarM10190r)));
                return headerValueParameter + 1;
            }
            if (cCharAt != ';') {
                headerValueParameter = z ? parseHeaderValueParameter(str, headerValueParameter, w52VarM10190r) : headerValueParameter + 1;
            } else {
                if (numValueOf == null) {
                    numValueOf = Integer.valueOf(headerValueParameter);
                }
                headerValueParameter = parseHeaderValueParameter(str, headerValueParameter + 1, w52VarM10190r);
            }
        }
        ((ArrayList) w52Var.getValue()).add(new HeaderValue(subtrim(str, i, numValueOf != null ? numValueOf.intValue() : headerValueParameter), valueOrEmpty(w52VarM10190r)));
        return headerValueParameter;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ArrayList parseHeaderValueItem$lambda$6() {
        return new ArrayList();
    }

    private static final int parseHeaderValueParameter(String str, int i, w52 w52Var) {
        int i2 = i;
        while (i2 <= o74.m7980a1(str)) {
            char cCharAt = str.charAt(i2);
            if (cCharAt == ',' || cCharAt == ';') {
                parseHeaderValueParameter$addParam(w52Var, str, i, i2, "");
                return i2;
            }
            if (cCharAt == '=') {
                c93 headerValueParameterValue = parseHeaderValueParameterValue(str, i2 + 1);
                int iIntValue = ((Number) headerValueParameterValue.f2126a).intValue();
                parseHeaderValueParameter$addParam(w52Var, str, i, i2, (String) headerValueParameterValue.f2127b);
                return iIntValue;
            }
            i2++;
        }
        parseHeaderValueParameter$addParam(w52Var, str, i, i2, "");
        return i2;
    }

    private static final void parseHeaderValueParameter$addParam(w52 w52Var, String str, int i, int i2, String str2) {
        String strSubtrim = subtrim(str, i, i2);
        if (strSubtrim.length() == 0) {
            return;
        }
        ((ArrayList) w52Var.getValue()).add(new HeaderValueParam(strSubtrim, str2));
    }

    private static final c93 parseHeaderValueParameterValue(String str, int i) {
        if (str.length() == i) {
            return new c93(Integer.valueOf(i), "");
        }
        if (str.charAt(i) == '\"') {
            return parseHeaderValueParameterValueQuoted(str, i + 1);
        }
        int i2 = i;
        while (i2 <= str.length() - 1) {
            char cCharAt = str.charAt(i2);
            if (cCharAt == ',' || cCharAt == ';') {
                return new c93(Integer.valueOf(i2), subtrim(str, i, i2));
            }
            i2++;
        }
        return new c93(Integer.valueOf(i2), subtrim(str, i, i2));
    }

    private static final c93 parseHeaderValueParameterValueQuoted(String str, int i) {
        StringBuilder sb = new StringBuilder();
        while (i <= o74.m7980a1(str)) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '\"' && nextIsDelimiterOrEnd(str, i)) {
                return new c93(Integer.valueOf(i + 1), sb.toString());
            }
            if (cCharAt != '\\' || i >= str.length() - 3) {
                sb.append(cCharAt);
                i++;
            } else {
                sb.append(str.charAt(i + 1));
                i += 2;
            }
        }
        return new c93(Integer.valueOf(i), "\"".concat(sb.toString()));
    }

    private static final String subtrim(String str, int i, int i2) {
        return o74.m7974G1(str.substring(i, i2)).toString();
    }

    public static final List<HeaderValueParam> toHeaderParamsList(Iterable<c93> iterable) {
        iterable.getClass();
        ArrayList arrayList = new ArrayList(j10.m6215t0(iterable, 10));
        for (c93 c93Var : iterable) {
            arrayList.add(new HeaderValueParam((String) c93Var.f2126a, (String) c93Var.f2127b));
        }
        return arrayList;
    }

    private static final <T> List<T> valueOrEmpty(w52 w52Var) {
        return w52Var.isInitialized() ? (List) w52Var.getValue() : mr0.f10746a;
    }

    public static final List<HeaderValue> parseHeaderValue(String str) {
        return parseHeaderValue(str, false);
    }
}
