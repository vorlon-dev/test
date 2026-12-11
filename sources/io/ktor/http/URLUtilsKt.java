package io.ktor.http;

import io.ktor.util.StringValuesKt;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p000.c93;
import p000.h10;
import p000.j10;
import p000.jd1;
import p000.n91;
import p000.nz1;
import p000.o74;
import p000.rd2;
import p000.v74;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class URLUtilsKt {
    public static final URLBuilder URLBuilder(String str) {
        str.getClass();
        return URLParserKt.takeFrom(new URLBuilder(null, null, 0, null, null, null, null, null, false, 511, null), str);
    }

    public static final Url Url(URLBuilder uRLBuilder) {
        uRLBuilder.getClass();
        return takeFrom(new URLBuilder(null, null, 0, null, null, null, null, null, false, 511, null), uRLBuilder).build();
    }

    public static final void appendUrlFullPath(Appendable appendable, String str, ParametersBuilder parametersBuilder, boolean z) throws IOException {
        List listM6413S;
        appendable.getClass();
        str.getClass();
        parametersBuilder.getClass();
        if (!o74.m7986g1(str) && !v74.m10604R0(str, "/", false)) {
            appendable.append('/');
        }
        appendable.append(str);
        if (!parametersBuilder.isEmpty() || z) {
            appendable.append("?");
        }
        Set<Map.Entry<String, List<String>>> setEntries = parametersBuilder.entries();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = setEntries.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String str2 = (String) entry.getKey();
            List list = (List) entry.getValue();
            if (list.isEmpty()) {
                listM6413S = jd1.m6413S(new c93(str2, null));
            } else {
                ArrayList arrayList2 = new ArrayList(j10.m6215t0(list, 10));
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(new c93(str2, (String) it2.next()));
                }
                listM6413S = arrayList2;
            }
            h10.m4392v0(listM6413S, arrayList);
        }
        h10.m4366H0(arrayList, appendable, "&", new rd2(27), 60);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence appendUrlFullPath$lambda$6(c93 c93Var) {
        c93Var.getClass();
        String str = (String) c93Var.f2126a;
        Object obj = c93Var.f2127b;
        if (obj == null) {
            return str;
        }
        return str + '=' + String.valueOf(obj);
    }

    public static final void appendUserAndPassword(StringBuilder sb, String str, String str2) {
        sb.getClass();
        if (str == null) {
            return;
        }
        sb.append(str);
        if (str2 != null) {
            sb.append(':');
            sb.append(str2);
        }
        sb.append("@");
    }

    public static final Url buildUrl(n91 n91Var) {
        n91Var.getClass();
        URLBuilder uRLBuilder = new URLBuilder(null, null, 0, null, null, null, null, null, false, 511, null);
        n91Var.invoke(uRLBuilder);
        return uRLBuilder.build();
    }

    public static final String getFullPath(Url url) throws IOException {
        url.getClass();
        StringBuilder sb = new StringBuilder();
        appendUrlFullPath(sb, url.getEncodedPath(), url.getEncodedQuery(), url.getTrailingQuery());
        return sb.toString();
    }

    public static final String getHostWithPort(Url url) {
        url.getClass();
        return url.getHost() + ':' + url.getPort();
    }

    public static final String getHostWithPortIfSpecified(Url url) {
        url.getClass();
        int specifiedPort = url.getSpecifiedPort();
        return (specifiedPort == 0 || specifiedPort == url.getProtocol().getDefaultPort()) ? url.getHost() : getHostWithPort(url);
    }

    public static final boolean isAbsolutePath(Url url) {
        url.getClass();
        return nz1.m7903b(h10.m4362D0(url.getRawSegments()), "");
    }

    public static final boolean isRelativePath(Url url) {
        url.getClass();
        return !isAbsolutePath(url);
    }

    public static final Url parseUrl(String str) {
        str.getClass();
        try {
            URLBuilder URLBuilder = URLBuilder(str);
            if (URLBuilder.getHost().length() <= 0) {
                URLBuilder = null;
            }
            if (URLBuilder != null) {
                return URLBuilder.build();
            }
        } catch (URLParserException unused) {
        }
        return null;
    }

    public static final URLBuilder takeFrom(URLBuilder uRLBuilder, Url url) {
        uRLBuilder.getClass();
        url.getClass();
        uRLBuilder.setProtocolOrNull(url.getProtocolOrNull());
        uRLBuilder.setHost(url.getHost());
        uRLBuilder.setPort(url.getPort());
        URLBuilderKt.setEncodedPath(uRLBuilder, url.getEncodedPath());
        uRLBuilder.setEncodedUser(url.getEncodedUser());
        uRLBuilder.setEncodedPassword(url.getEncodedPassword());
        ParametersBuilder parametersBuilderParametersBuilder$default = ParametersKt.ParametersBuilder$default(0, 1, null);
        parametersBuilderParametersBuilder$default.appendAll(QueryKt.parseQueryString$default(url.getEncodedQuery(), 0, 0, false, 6, null));
        uRLBuilder.setEncodedParameters(parametersBuilderParametersBuilder$default);
        uRLBuilder.setEncodedFragment(url.getEncodedFragment());
        uRLBuilder.setTrailingQuery(url.getTrailingQuery());
        return uRLBuilder;
    }

    public static final boolean isRelativePath(URLBuilder uRLBuilder) {
        uRLBuilder.getClass();
        return !isAbsolutePath(uRLBuilder);
    }

    public static final boolean isAbsolutePath(URLBuilder uRLBuilder) {
        uRLBuilder.getClass();
        return nz1.m7903b(h10.m4362D0(uRLBuilder.getPathSegments()), "");
    }

    public static final URLBuilder URLBuilder(Url url) {
        url.getClass();
        return takeFrom(new URLBuilder(null, null, 0, null, null, null, null, null, false, 511, null), url);
    }

    public static final URLBuilder URLBuilder(URLBuilder uRLBuilder) {
        uRLBuilder.getClass();
        return takeFrom(new URLBuilder(null, null, 0, null, null, null, null, null, false, 511, null), uRLBuilder);
    }

    public static final Url Url(String str) {
        str.getClass();
        return URLBuilder(str).build();
    }

    public static final URLBuilder takeFrom(URLBuilder uRLBuilder, URLBuilder uRLBuilder2) {
        uRLBuilder.getClass();
        uRLBuilder2.getClass();
        uRLBuilder.setProtocolOrNull(uRLBuilder2.getProtocolOrNull());
        uRLBuilder.setHost(uRLBuilder2.getHost());
        uRLBuilder.setPort(uRLBuilder2.getPort());
        uRLBuilder.setEncodedPathSegments(uRLBuilder2.getEncodedPathSegments());
        uRLBuilder.setEncodedUser(uRLBuilder2.getEncodedUser());
        uRLBuilder.setEncodedPassword(uRLBuilder2.getEncodedPassword());
        ParametersBuilder parametersBuilderParametersBuilder$default = ParametersKt.ParametersBuilder$default(0, 1, null);
        StringValuesKt.appendAll(parametersBuilderParametersBuilder$default, uRLBuilder2.getEncodedParameters());
        uRLBuilder.setEncodedParameters(parametersBuilderParametersBuilder$default);
        uRLBuilder.setEncodedFragment(uRLBuilder2.getEncodedFragment());
        uRLBuilder.setTrailingQuery(uRLBuilder2.getTrailingQuery());
        return uRLBuilder;
    }

    public static final void appendUrlFullPath(Appendable appendable, String str, String str2, boolean z) throws IOException {
        appendable.getClass();
        str.getClass();
        str2.getClass();
        if (!o74.m7986g1(str) && !v74.m10604R0(str, "/", false)) {
            appendable.append('/');
        }
        appendable.append(str);
        if (str2.length() > 0 || z) {
            appendable.append("?");
        }
        appendable.append(str2);
    }
}
