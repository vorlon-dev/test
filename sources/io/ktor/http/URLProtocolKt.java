package io.ktor.http;

import androidx.webkit.ProxyConfig;
import p000.nz1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class URLProtocolKt {
    public static final boolean isSecure(URLProtocol uRLProtocol) {
        uRLProtocol.getClass();
        return nz1.m7903b(uRLProtocol.getName(), ProxyConfig.MATCH_HTTPS) || nz1.m7903b(uRLProtocol.getName(), "wss");
    }

    public static final boolean isWebsocket(URLProtocol uRLProtocol) {
        uRLProtocol.getClass();
        return nz1.m7903b(uRLProtocol.getName(), "ws") || nz1.m7903b(uRLProtocol.getName(), "wss");
    }
}
