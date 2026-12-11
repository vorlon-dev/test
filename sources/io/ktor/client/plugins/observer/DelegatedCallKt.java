package io.ktor.client.plugins.observer;

import io.ktor.client.call.HttpClientCall;
import io.ktor.http.Headers;
import io.ktor.utils.p007io.ByteReadChannel;
import p000.l91;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class DelegatedCallKt {
    public static final HttpClientCall wrap(HttpClientCall httpClientCall, ByteReadChannel byteReadChannel, Headers headers) {
        httpClientCall.getClass();
        byteReadChannel.getClass();
        headers.getClass();
        return new DelegatedCall(httpClientCall.getClient(), byteReadChannel, httpClientCall, headers);
    }

    public static final HttpClientCall wrapWithContent(HttpClientCall httpClientCall, ByteReadChannel byteReadChannel) {
        httpClientCall.getClass();
        byteReadChannel.getClass();
        return new DelegatedCall(httpClientCall.getClient(), byteReadChannel, httpClientCall, (Headers) null, 8, (si0) null);
    }

    public static final HttpClientCall wrapWithContent(HttpClientCall httpClientCall, l91 l91Var) {
        httpClientCall.getClass();
        l91Var.getClass();
        return new DelegatedCall(httpClientCall.getClient(), l91Var, httpClientCall, (Headers) null, 8, (si0) null);
    }
}
