package io.ktor.client.call;

import androidx.media3.extractor.text.ttml.TtmlNode;
import io.ktor.client.HttpClient;
import io.ktor.client.request.DefaultHttpRequest;
import io.ktor.client.request.HttpRequest;
import io.ktor.client.request.HttpRequestData;
import io.ktor.client.request.HttpResponseData;
import io.ktor.client.statement.DefaultHttpResponse;
import io.ktor.client.statement.HttpResponse;
import io.ktor.util.AttributeKey;
import io.ktor.util.Attributes;
import io.ktor.util.reflect.TypeInfo;
import io.ktor.utils.p007io.ByteReadChannel;
import io.ktor.utils.p007io.InternalAPI;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.AbstractC2425a;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.C1337dz;
import p000.fa0;
import p000.fm3;
import p000.kh0;
import p000.mm4;
import p000.nz1;
import p000.qa0;
import p000.si0;
import p000.vz1;
import p000.z80;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class HttpClientCall implements qa0 {
    public static final Companion Companion = new Companion(0 == true ? 1 : 0);
    private static final AttributeKey<Object> CustomResponse;
    private static final /* synthetic */ AtomicIntegerFieldUpdater received$FU;
    private final boolean allowDoubleReceive;
    private final HttpClient client;
    private volatile /* synthetic */ int received;
    protected HttpRequest request;
    protected HttpResponse response;

    /* JADX INFO: renamed from: io.ktor.client.call.HttpClientCall$body$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.client.call.HttpClientCall", m6770f = "HttpClientCall.kt", m6771l = {125}, m6772m = TtmlNode.TAG_BODY)
    public static final class C18061 extends z80 {
        int label;
        /* synthetic */ Object result;

        public C18061(Continuation<? super C18061> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HttpClientCall.this.body(null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.call.HttpClientCall$bodyNullable$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.client.call.HttpClientCall", m6770f = "HttpClientCall.kt", m6771l = {96, 99}, m6772m = "bodyNullable")
    public static final class C18071 extends z80 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C18071(Continuation<? super C18071> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HttpClientCall.this.bodyNullable(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        mm4 mm4VarM3702b = null;
        C1337dz c1337dzM3701a = fm3.m3701a(Object.class);
        try {
            mm4VarM3702b = fm3.m3702b(Object.class);
        } catch (Throwable unused) {
        }
        CustomResponse = new AttributeKey<>("CustomResponse", new TypeInfo(c1337dzM3701a, mm4VarM3702b));
        received$FU = AtomicIntegerFieldUpdater.newUpdater(HttpClientCall.class, "received");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @InternalAPI
    public HttpClientCall(HttpClient httpClient, HttpRequestData httpRequestData, HttpResponseData httpResponseData) {
        this(httpClient);
        httpClient.getClass();
        httpRequestData.getClass();
        httpResponseData.getClass();
        setRequest(new DefaultHttpRequest(this, httpRequestData));
        setResponse(new DefaultHttpResponse(this, httpResponseData));
        Attributes attributes = getAttributes();
        AttributeKey<Object> attributeKey = CustomResponse;
        attributes.remove(attributeKey);
        if (httpResponseData.getBody() instanceof ByteReadChannel) {
            return;
        }
        getAttributes().put(attributeKey, httpResponseData.getBody());
    }

    public static /* synthetic */ Object getResponseContent$suspendImpl(HttpClientCall httpClientCall, Continuation<? super ByteReadChannel> continuation) {
        return httpClientCall.getResponse().getRawContent();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object body(TypeInfo typeInfo, Continuation<Object> continuation) {
        C18061 c18061;
        if (continuation instanceof C18061) {
            c18061 = (C18061) continuation;
            int i = c18061.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c18061.label = i - Integer.MIN_VALUE;
            } else {
                c18061 = new C18061(continuation);
            }
        } else {
            c18061 = new C18061(continuation);
        }
        Object objBodyNullable = c18061.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c18061.label;
        if (i2 == 0) {
            AbstractC2425a.m6890b(objBodyNullable);
            c18061.label = 1;
            objBodyNullable = bodyNullable(typeInfo, c18061);
            if (objBodyNullable == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC2425a.m6890b(objBodyNullable);
        }
        objBodyNullable.getClass();
        return objBodyNullable;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00a3, code lost:
    
        if (r8 == r1) goto L43;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object bodyNullable(io.ktor.util.reflect.TypeInfo r7, kotlin.coroutines.Continuation<java.lang.Object> r8) {
        /*
            Method dump skipped, instruction units count: 231
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.call.HttpClientCall.bodyNullable(io.ktor.util.reflect.TypeInfo, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public boolean getAllowDoubleReceive() {
        return this.allowDoubleReceive;
    }

    public final Attributes getAttributes() {
        return getRequest().getAttributes();
    }

    public final HttpClient getClient() {
        return this.client;
    }

    @Override // p000.qa0
    public fa0 getCoroutineContext() {
        return getResponse().getCoroutineContext();
    }

    public final HttpRequest getRequest() {
        HttpRequest httpRequest = this.request;
        if (httpRequest != null) {
            return httpRequest;
        }
        nz1.m7896L("request");
        throw null;
    }

    public final HttpResponse getResponse() {
        HttpResponse httpResponse = this.response;
        if (httpResponse != null) {
            return httpResponse;
        }
        nz1.m7896L("response");
        throw null;
    }

    public Object getResponseContent(Continuation<? super ByteReadChannel> continuation) {
        return getResponseContent$suspendImpl(this, continuation);
    }

    public final void setRequest(HttpRequest httpRequest) {
        httpRequest.getClass();
        this.request = httpRequest;
    }

    public final void setRequest$ktor_client_core(HttpRequest httpRequest) {
        httpRequest.getClass();
        setRequest(httpRequest);
    }

    public final void setResponse(HttpResponse httpResponse) {
        httpResponse.getClass();
        this.response = httpResponse;
    }

    public final void setResponse$ktor_client_core(HttpResponse httpResponse) {
        httpResponse.getClass();
        setResponse(httpResponse);
    }

    public String toString() {
        return "HttpClientCall[" + getRequest().getUrl() + ", " + getResponse().getStatus() + ']';
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        private Companion() {
        }
    }

    public HttpClientCall(HttpClient httpClient) {
        httpClient.getClass();
        this.client = httpClient;
        this.received = 0;
    }
}
