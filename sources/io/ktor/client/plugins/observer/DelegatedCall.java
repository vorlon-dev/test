package io.ktor.client.plugins.observer;

import io.ktor.client.HttpClient;
import io.ktor.client.call.HttpClientCall;
import io.ktor.http.Headers;
import io.ktor.utils.p007io.ByteReadChannel;
import p000.il0;
import p000.l91;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class DelegatedCall extends HttpClientCall {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DelegatedCall(HttpClient httpClient, l91 l91Var, HttpClientCall httpClientCall, Headers headers) {
        super(httpClient);
        httpClient.getClass();
        l91Var.getClass();
        httpClientCall.getClass();
        headers.getClass();
        setRequest(new DelegatedRequest(this, httpClientCall.getRequest()));
        setResponse(new DelegatedResponse(this, l91Var, httpClientCall.getResponse(), headers));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ByteReadChannel _init_$lambda$0(ByteReadChannel byteReadChannel) {
        return byteReadChannel;
    }

    public /* synthetic */ DelegatedCall(HttpClient httpClient, l91 l91Var, HttpClientCall httpClientCall, Headers headers, int i, si0 si0Var) {
        this(httpClient, l91Var, httpClientCall, (i & 8) != 0 ? httpClientCall.getResponse().getHeaders() : headers);
    }

    public /* synthetic */ DelegatedCall(HttpClient httpClient, ByteReadChannel byteReadChannel, HttpClientCall httpClientCall, Headers headers, int i, si0 si0Var) {
        this(httpClient, byteReadChannel, httpClientCall, (i & 8) != 0 ? httpClientCall.getResponse().getHeaders() : headers);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DelegatedCall(HttpClient httpClient, ByteReadChannel byteReadChannel, HttpClientCall httpClientCall, Headers headers) {
        this(httpClient, new il0(byteReadChannel, 0), httpClientCall, headers);
        httpClient.getClass();
        byteReadChannel.getClass();
        httpClientCall.getClass();
        headers.getClass();
    }
}
