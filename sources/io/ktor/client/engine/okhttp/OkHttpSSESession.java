package io.ktor.client.engine.okhttp;

import io.ktor.client.plugins.sse.SSEClientException;
import io.ktor.client.plugins.sse.SSESession;
import io.ktor.http.ContentType;
import io.ktor.http.HttpHeaders;
import io.ktor.http.HttpStatusCode;
import io.ktor.sse.ServerSentEvent;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import okhttp3.Headers;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.sse.EventSource;
import okhttp3.sse.EventSourceListener;
import p000.C1289cx;
import p000.C1334dx;
import p000.C2540mw;
import p000.C2608og;
import p000.C2771s;
import p000.C2972ws;
import p000.EnumC2805ss;
import p000.InterfaceC2437kw;
import p000.d31;
import p000.d40;
import p000.e40;
import p000.fa0;
import p000.g36;
import p000.jr0;
import p000.la0;
import p000.n32;
import p000.nz1;
import p000.pd6;
import p000.tx3;
import p000.u30;
import p000.x21;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class OkHttpSSESession extends EventSourceListener implements SSESession {
    private final InterfaceC2437kw _incoming;
    private final fa0 coroutineContext;
    private final x21 incoming;
    private final d40 originResponse;
    private final EventSource serverSentEventsSource;

    private OkHttpSSESession(EventSource.Factory factory, Request request, fa0 fa0Var) {
        this.coroutineContext = fa0Var;
        this.serverSentEventsSource = factory.mo8122a(request, this);
        this.originResponse = tx3.m10176a();
        C2972ws c2972wsM8854a = pd6.m8854a(8, null, 6);
        this._incoming = c2972wsM8854a;
        this.incoming = new d31(new C2540mw(c2972wsM8854a, jr0.f8629a, -3, EnumC2805ss.f15665a), new OkHttpSSESession$incoming$1(this, null), 0);
        g36.m4022h(getCoroutineContext()).invokeOnCompletion(new C2771s(this, 24));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(OkHttpSSESession okHttpSSESession, Throwable th) {
        okHttpSSESession.close(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void close(Throwable th) {
        this._incoming.close(th);
        this.serverSentEventsSource.cancel();
        g36.m4017c(getCoroutineContext());
    }

    private final SSEClientException mapException(Response response) {
        ContentType contentType;
        if (response == null) {
            return mapException$unexpectedError();
        }
        Headers headers = response.f12154f;
        int i = response.f12152d;
        HttpStatusCode.Companion companion = HttpStatusCode.Companion;
        if (i != companion.getOK().getValue()) {
            return new SSEClientException(null, null, "Expected status code " + companion.getOK().getValue() + " but was " + i, 3, null);
        }
        HttpHeaders httpHeaders = HttpHeaders.INSTANCE;
        String strM8203a = headers.m8203a(httpHeaders.getContentType());
        ContentType contentTypeWithoutParameters = (strM8203a == null || (contentType = ContentType.Companion.parse(strM8203a)) == null) ? null : contentType.withoutParameters();
        ContentType.Text text = ContentType.Text.INSTANCE;
        if (nz1.m7903b(contentTypeWithoutParameters, text.getEventStream())) {
            return mapException$unexpectedError();
        }
        return new SSEClientException(null, null, "Content type must be " + text.getEventStream() + " but was " + headers.m8203a(httpHeaders.getContentType()), 3, null);
    }

    private static final SSEClientException mapException$unexpectedError() {
        return new SSEClientException(null, null, "Unexpected error occurred in OkHttpSSESession", 3, null);
    }

    @Override // io.ktor.client.plugins.sse.SSESession, p000.qa0
    public fa0 getCoroutineContext() {
        return this.coroutineContext;
    }

    @Override // io.ktor.client.plugins.sse.SSESession
    public x21 getIncoming() {
        return this.incoming;
    }

    public final d40 getOriginResponse$ktor_client_okhttp() {
        return this.originResponse;
    }

    public void onClosed(EventSource eventSource) {
        eventSource.getClass();
        close(null);
    }

    public void onEvent(EventSource eventSource, String str, String str2, String str3) throws Throwable {
        eventSource.getClass();
        str3.getClass();
        Object objM10261V = u30.m10261V(this._incoming, new ServerSentEvent(str3, str2, str, null, null, 24, null));
        if (objM10261V instanceof C1289cx) {
            Throwable thM3229a = C1334dx.m3229a(objM10261V);
            if (thM3229a instanceof CancellationException) {
                throw thM3229a;
            }
        }
    }

    public void onFailure(EventSource eventSource, Throwable th, Response response) {
        eventSource.getClass();
        Integer numValueOf = response != null ? Integer.valueOf(response.f12152d) : null;
        String strM8203a = response != null ? response.f12154f.m8203a(HttpHeaders.INSTANCE.getContentType()) : null;
        if (response != null) {
            int value = HttpStatusCode.Companion.getOK().getValue();
            if (numValueOf == null || numValueOf.intValue() != value || !nz1.m7903b(strM8203a, ContentType.Text.INSTANCE.getEventStream().toString())) {
                ((e40) this.originResponse).m1801z(response);
                close(null);
                return;
            }
        }
        SSEClientException sSEClientException = th != null ? new SSEClientException(null, th, n32.m7638n(th, new StringBuilder("Exception during OkHttpSSESession: ")), 1, null) : mapException(response);
        ((e40) this.originResponse).m3297O(sSEClientException);
        close(sSEClientException);
    }

    public void onOpen(EventSource eventSource, Response response) {
        eventSource.getClass();
        response.getClass();
        ((e40) this.originResponse).m1801z(response);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OkHttpSSESession(OkHttpClient okHttpClient, Request request, fa0 fa0Var) {
        this(new C2608og(okHttpClient, 15), request, fa0Var.plus(g36.m4015a()).plus(new la0("OkHttpSSESession")));
        okHttpClient.getClass();
        request.getClass();
        fa0Var.getClass();
    }
}
