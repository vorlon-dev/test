package io.ktor.client.plugins.cache;

import androidx.webkit.ProxyConfig;
import io.ktor.client.engine.UtilsKt;
import io.ktor.http.ContentType;
import io.ktor.http.HttpHeaders;
import io.ktor.http.URLProtocol;
import io.ktor.http.content.OutgoingContent;
import io.ktor.util.logging.KtorSimpleLoggerJvmKt;
import java.util.List;
import p000.h10;
import p000.mg1;
import p000.mr0;
import p000.n91;
import p000.nz1;
import p000.yc2;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class HttpCacheKt {
    private static final yc2 LOGGER = KtorSimpleLoggerJvmKt.KtorSimpleLogger("io.ktor.client.plugins.HttpCache");

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean canStore(URLProtocol uRLProtocol) {
        return nz1.m7903b(uRLProtocol.getName(), ProxyConfig.MATCH_HTTP) || nz1.m7903b(uRLProtocol.getName(), ProxyConfig.MATCH_HTTPS);
    }

    public static final yc2 getLOGGER() {
        return LOGGER;
    }

    public static final n91 mergedHeadersLookup(OutgoingContent outgoingContent, n91 n91Var, n91 n91Var2) {
        outgoingContent.getClass();
        n91Var.getClass();
        n91Var2.getClass();
        return new mg1(outgoingContent, n91Var, n91Var2, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String mergedHeadersLookup$lambda$0(OutgoingContent outgoingContent, n91 n91Var, n91 n91Var2, String str) {
        String string;
        String string2;
        str.getClass();
        HttpHeaders httpHeaders = HttpHeaders.INSTANCE;
        if (str.equals(httpHeaders.getContentLength())) {
            Long contentLength = outgoingContent.getContentLength();
            return (contentLength == null || (string2 = contentLength.toString()) == null) ? "" : string2;
        }
        if (str.equals(httpHeaders.getContentType())) {
            ContentType contentType = outgoingContent.getContentType();
            return (contentType == null || (string = contentType.toString()) == null) ? "" : string;
        }
        if (str.equals(httpHeaders.getUserAgent())) {
            String str2 = outgoingContent.getHeaders().get(httpHeaders.getUserAgent());
            if (str2 != null) {
                return str2;
            }
            String str3 = (String) n91Var.invoke(httpHeaders.getUserAgent());
            return str3 == null ? UtilsKt.getKTOR_DEFAULT_USER_AGENT() : str3;
        }
        List<String> all = outgoingContent.getHeaders().getAll(str);
        if (all == null && (all = (List) n91Var2.invoke(str)) == null) {
            all = mr0.f10746a;
        }
        return h10.m4367I0(all, ";", null, null, null, 62);
    }
}
