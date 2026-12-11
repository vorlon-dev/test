package io.ktor.client.plugins.sse;

import io.ktor.client.call.HttpClientCall;
import p000.ba1;
import p000.fa0;
import p000.x21;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ClientSSESessionWithDeserialization implements SSESessionWithDeserialization {
    private final /* synthetic */ SSESessionWithDeserialization $$delegate_0;
    private final HttpClientCall call;

    public ClientSSESessionWithDeserialization(HttpClientCall httpClientCall, SSESessionWithDeserialization sSESessionWithDeserialization) {
        httpClientCall.getClass();
        sSESessionWithDeserialization.getClass();
        this.$$delegate_0 = sSESessionWithDeserialization;
        this.call = httpClientCall;
    }

    public final HttpClientCall getCall() {
        return this.call;
    }

    @Override // io.ktor.client.plugins.sse.SSESessionWithDeserialization, p000.qa0
    public fa0 getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }

    @Override // io.ktor.client.plugins.sse.SSESessionWithDeserialization
    public ba1 getDeserializer() {
        return this.$$delegate_0.getDeserializer();
    }

    @Override // io.ktor.client.plugins.sse.SSESessionWithDeserialization
    public x21 getIncoming() {
        return this.$$delegate_0.getIncoming();
    }
}
