package io.ktor.http;

import androidx.webkit.ProxyConfig;
import io.ktor.sse.ServerSentEventKt;
import java.net.URI;
import java.net.URL;
import java.util.List;
import p000.h10;
import p000.nz1;
import p000.o74;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class URLUtilsJvmKt {
    public static final Url Url(URI uri) {
        uri.getClass();
        return takeFrom(new URLBuilder(null, null, 0, null, null, null, null, null, false, 511, null), uri).build();
    }

    public static final URLBuilder takeFrom(URLBuilder uRLBuilder, URI uri) {
        uRLBuilder.getClass();
        uri.getClass();
        String scheme = uri.getScheme();
        if (scheme != null) {
            uRLBuilder.setProtocol(URLProtocol.Companion.createOrDefault(scheme));
            uRLBuilder.setPort(uRLBuilder.getProtocol().getDefaultPort());
        }
        if (uri.getPort() > 0) {
            uRLBuilder.setPort(uri.getPort());
        } else {
            String scheme2 = uri.getScheme();
            if (nz1.m7903b(scheme2, ProxyConfig.MATCH_HTTP)) {
                uRLBuilder.setPort(80);
            } else if (nz1.m7903b(scheme2, ProxyConfig.MATCH_HTTPS)) {
                uRLBuilder.setPort(443);
            }
        }
        if (uri.getRawUserInfo() != null) {
            String rawUserInfo = uri.getRawUserInfo();
            rawUserInfo.getClass();
            if (rawUserInfo.length() > 0) {
                String rawUserInfo2 = uri.getRawUserInfo();
                rawUserInfo2.getClass();
                List listM8001v1 = o74.m8001v1(rawUserInfo2, new String[]{ServerSentEventKt.COLON}, 0, 6);
                uRLBuilder.setEncodedUser((String) h10.m4361C0(listM8001v1));
                uRLBuilder.setEncodedPassword((String) h10.m4364F0(1, listM8001v1));
            }
        }
        String host = uri.getHost();
        if (host != null) {
            uRLBuilder.setHost(host);
        }
        String rawPath = uri.getRawPath();
        rawPath.getClass();
        URLBuilderKt.setEncodedPath(uRLBuilder, rawPath);
        String rawQuery = uri.getRawQuery();
        if (rawQuery != null) {
            ParametersBuilder parametersBuilderParametersBuilder$default = ParametersKt.ParametersBuilder$default(0, 1, null);
            parametersBuilderParametersBuilder$default.appendAll(QueryKt.parseQueryString$default(rawQuery, 0, 0, false, 6, null));
            uRLBuilder.setEncodedParameters(parametersBuilderParametersBuilder$default);
        }
        String query = uri.getQuery();
        if (query != null && query.length() == 0) {
            uRLBuilder.setTrailingQuery(true);
        }
        String rawFragment = uri.getRawFragment();
        if (rawFragment != null) {
            uRLBuilder.setEncodedFragment(rawFragment);
        }
        return uRLBuilder;
    }

    public static final URI toURI(Url url) {
        url.getClass();
        return new URI(url.toString());
    }

    public static final URLBuilder takeFrom(URLBuilder uRLBuilder, URL url) {
        uRLBuilder.getClass();
        url.getClass();
        String host = url.getHost();
        host.getClass();
        if (o74.m7976W0(host, '_')) {
            String string = url.toString();
            string.getClass();
            return URLParserKt.takeFrom(uRLBuilder, string);
        }
        URI uri = url.toURI();
        uri.getClass();
        return takeFrom(uRLBuilder, uri);
    }
}
