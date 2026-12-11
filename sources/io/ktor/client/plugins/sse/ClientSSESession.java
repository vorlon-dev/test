package io.ktor.client.plugins.sse;

import io.ktor.client.call.HttpClientCall;
import p000.fa0;
import p000.x21;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ClientSSESession implements SSESession {
    private final /* synthetic */ SSESession $$delegate_0;
    private final HttpClientCall call;

    public ClientSSESession(HttpClientCall httpClientCall, SSESession sSESession) {
        httpClientCall.getClass();
        sSESession.getClass();
        this.$$delegate_0 = sSESession;
        this.call = httpClientCall;
    }

    public final HttpClientCall getCall() {
        return this.call;
    }

    @Override // io.ktor.client.plugins.sse.SSESession, p000.qa0
    public fa0 getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }

    @Override // io.ktor.client.plugins.sse.SSESession
    public x21 getIncoming() {
        return this.$$delegate_0.getIncoming();
    }
}
