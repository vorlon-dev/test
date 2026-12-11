package io.ktor.client.plugins.observer;

import io.ktor.client.call.HttpClientCall;
import io.ktor.client.statement.HttpResponse;
import io.ktor.http.Headers;
import io.ktor.http.HttpProtocolVersion;
import io.ktor.http.HttpStatusCode;
import io.ktor.util.date.GMTDate;
import io.ktor.utils.p007io.ByteReadChannel;
import p000.fa0;
import p000.il0;
import p000.l91;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class DelegatedResponse extends HttpResponse {
    private final l91 block;
    private final HttpClientCall call;
    private final fa0 coroutineContext;
    private final Headers headers;
    private final HttpResponse origin;

    public DelegatedResponse(HttpClientCall httpClientCall, l91 l91Var, HttpResponse httpResponse, Headers headers) {
        httpClientCall.getClass();
        l91Var.getClass();
        httpResponse.getClass();
        headers.getClass();
        this.call = httpClientCall;
        this.block = l91Var;
        this.origin = httpResponse;
        this.headers = headers;
        this.coroutineContext = httpResponse.getCoroutineContext();
    }

    @Override // io.ktor.client.statement.HttpResponse
    public HttpClientCall getCall() {
        return this.call;
    }

    @Override // io.ktor.client.statement.HttpResponse, p000.qa0
    public fa0 getCoroutineContext() {
        return this.coroutineContext;
    }

    @Override // io.ktor.http.HttpMessage
    public Headers getHeaders() {
        return this.headers;
    }

    @Override // io.ktor.client.statement.HttpResponse
    public ByteReadChannel getRawContent() {
        return (ByteReadChannel) this.block.invoke();
    }

    @Override // io.ktor.client.statement.HttpResponse
    public GMTDate getRequestTime() {
        return this.origin.getRequestTime();
    }

    @Override // io.ktor.client.statement.HttpResponse
    public GMTDate getResponseTime() {
        return this.origin.getResponseTime();
    }

    @Override // io.ktor.client.statement.HttpResponse
    public HttpStatusCode getStatus() {
        return this.origin.getStatus();
    }

    @Override // io.ktor.client.statement.HttpResponse
    public HttpProtocolVersion getVersion() {
        return this.origin.getVersion();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ByteReadChannel _init_$lambda$0(ByteReadChannel byteReadChannel) {
        return byteReadChannel;
    }

    public /* synthetic */ DelegatedResponse(HttpClientCall httpClientCall, l91 l91Var, HttpResponse httpResponse, Headers headers, int i, si0 si0Var) {
        this(httpClientCall, l91Var, httpResponse, (i & 8) != 0 ? httpResponse.getHeaders() : headers);
    }

    public /* synthetic */ DelegatedResponse(HttpClientCall httpClientCall, ByteReadChannel byteReadChannel, HttpResponse httpResponse, Headers headers, int i, si0 si0Var) {
        this(httpClientCall, byteReadChannel, httpResponse, (i & 8) != 0 ? httpResponse.getHeaders() : headers);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DelegatedResponse(HttpClientCall httpClientCall, ByteReadChannel byteReadChannel, HttpResponse httpResponse, Headers headers) {
        this(httpClientCall, new il0(byteReadChannel, 1), httpResponse, headers);
        httpClientCall.getClass();
        byteReadChannel.getClass();
        httpResponse.getClass();
        headers.getClass();
    }
}
