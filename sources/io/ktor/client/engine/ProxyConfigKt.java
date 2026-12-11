package io.ktor.client.engine;

import io.ktor.http.URLUtilsKt;
import java.net.Proxy;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ProxyConfigKt {
    public static final Proxy http(ProxyBuilder proxyBuilder, String str) {
        proxyBuilder.getClass();
        str.getClass();
        return proxyBuilder.http(URLUtilsKt.Url(str));
    }
}
