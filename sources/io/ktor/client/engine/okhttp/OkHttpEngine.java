package io.ktor.client.engine.okhttp;

import androidx.media3.container.MdtaMetadataEntry;
import com.google.firebase.firestore.index.FirestoreIndexValueWriter;
import com.ryanheise.audioservice.AudioService;
import io.ktor.client.engine.HttpClientEngineBase;
import io.ktor.client.engine.HttpClientEngineCapability;
import io.ktor.client.engine.UtilsKt;
import io.ktor.client.plugins.HttpTimeoutCapability;
import io.ktor.client.plugins.HttpTimeoutConfig;
import io.ktor.client.plugins.sse.SSECapability;
import io.ktor.client.plugins.websocket.WebSocketCapability;
import io.ktor.client.request.HttpRequestData;
import io.ktor.client.request.HttpRequestKt;
import io.ktor.client.request.HttpResponseData;
import io.ktor.http.HttpStatusCode;
import io.ktor.util.CacheKt;
import io.ktor.util.CoroutinesUtilsKt;
import io.ktor.util.date.DateJvmKt;
import io.ktor.util.date.GMTDate;
import io.ktor.utils.p007io.ByteReadChannel;
import java.net.Proxy;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ThreadPoolExecutor;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import okhttp3.Dispatcher;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.WebSocket;
import p000.C0522cg;
import p000.C2771s;
import p000.InterfaceC0444at;
import p000.ba1;
import p000.bb4;
import p000.d40;
import p000.da0;
import p000.dn2;
import p000.e40;
import p000.f12;
import p000.f40;
import p000.fa0;
import p000.h12;
import p000.i15;
import p000.kh0;
import p000.nd1;
import p000.nz1;
import p000.pa4;
import p000.qa0;
import p000.rd2;
import p000.sa0;
import p000.si0;
import p000.vz1;
import p000.w52;
import p000.xp0;
import p000.ym4;
import p000.z80;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class OkHttpEngine extends HttpClientEngineBase {
    private static final Companion Companion = new Companion(null);
    private static final w52 okHttpClientPrototype$delegate = new bb4(new dn2(19));
    private final Map<HttpTimeoutConfig, OkHttpClient> clientCache;
    private final OkHttpConfig config;
    private final fa0 coroutineContext;
    private final fa0 requestsJob;
    private final Set<HttpClientEngineCapability<?>> supportedCapabilities;

    /* JADX INFO: renamed from: io.ktor.client.engine.okhttp.OkHttpEngine$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.client.engine.okhttp.OkHttpEngine$1", m6770f = "OkHttpEngine.kt", m6771l = {49}, m6772m = "invokeSuspend")
    public static final class C18141 extends pa4 implements ba1 {
        int label;

        public C18141(Continuation<? super C18141> continuation) {
            super(2, continuation);
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OkHttpEngine.this.new C18141(continuation);
        }

        @Override // p000.ba1
        public final Object invoke(qa0 qa0Var, Continuation<? super Unit> continuation) {
            return ((C18141) create(qa0Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v9, types: [java.util.Iterator] */
        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    AbstractC2425a.m6890b(obj);
                    da0 da0Var = OkHttpEngine.this.requestsJob.get(xp0.f19105d);
                    da0Var.getClass();
                    this.label = 1;
                    if (((f12) da0Var).join(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    AbstractC2425a.m6890b(obj);
                }
                this = OkHttpEngine.this.clientCache.entrySet().iterator();
                while (this.hasNext()) {
                    OkHttpClient okHttpClient = (OkHttpClient) ((Map.Entry) this.next()).getValue();
                    okHttpClient.f12053E.m8183a();
                    ((ThreadPoolExecutor) okHttpClient.f12054a.m8196a()).shutdown();
                }
                return Unit.INSTANCE;
            } catch (Throwable th) {
                Iterator it = OkHttpEngine.this.clientCache.entrySet().iterator();
                while (it.hasNext()) {
                    OkHttpClient okHttpClient2 = (OkHttpClient) ((Map.Entry) it.next()).getValue();
                    okHttpClient2.f12053E.m8183a();
                    ((ThreadPoolExecutor) okHttpClient2.f12054a.m8196a()).shutdown();
                }
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.engine.okhttp.OkHttpEngine$execute$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.client.engine.okhttp.OkHttpEngine", m6770f = "OkHttpEngine.kt", m6771l = {FirestoreIndexValueWriter.INDEX_TYPE_REFERENCE_SEGMENT, MdtaMetadataEntry.TYPE_INDICATOR_INT32, 68, 69}, m6772m = "execute")
    public static final class C18151 extends z80 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C18151(Continuation<? super C18151> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OkHttpEngine.this.execute(null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.engine.okhttp.OkHttpEngine$executeHttpRequest$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.client.engine.okhttp.OkHttpEngine", m6770f = "OkHttpEngine.kt", m6771l = {118}, m6772m = "executeHttpRequest")
    public static final class C18161 extends z80 {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C18161(Continuation<? super C18161> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OkHttpEngine.this.executeHttpRequest(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.engine.okhttp.OkHttpEngine$executeServerSendEventsRequest$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.client.engine.okhttp.OkHttpEngine", m6770f = "OkHttpEngine.kt", m6771l = {107}, m6772m = "executeServerSendEventsRequest")
    public static final class C18171 extends z80 {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C18171(Continuation<? super C18171> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OkHttpEngine.this.executeServerSendEventsRequest(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.engine.okhttp.OkHttpEngine$executeWebSocketRequest$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.client.engine.okhttp.OkHttpEngine", m6770f = "OkHttpEngine.kt", m6771l = {AudioService.KEYCODE_BYPASS_PLAY}, m6772m = "executeWebSocketRequest")
    public static final class C18181 extends z80 {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C18181(Continuation<? super C18181> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OkHttpEngine.this.executeWebSocketRequest(null, null, null, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OkHttpEngine(OkHttpConfig okHttpConfig) {
        super("ktor-okhttp");
        okHttpConfig.getClass();
        this.config = okHttpConfig;
        this.supportedCapabilities = i15.m4789u(HttpTimeoutCapability.INSTANCE, WebSocketCapability.INSTANCE, SSECapability.INSTANCE);
        this.clientCache = CacheKt.createLRUCache(new OkHttpEngine$clientCache$1(this), new rd2(8), getConfig().getClientCacheSize());
        da0 da0Var = super.getCoroutineContext().get(xp0.f19105d);
        da0Var.getClass();
        fa0 fa0VarSilentSupervisor = CoroutinesUtilsKt.SilentSupervisor((f12) da0Var);
        this.requestsJob = fa0VarSilentSupervisor;
        this.coroutineContext = super.getCoroutineContext().plus(fa0VarSilentSupervisor);
        ym4.m11703r(nd1.f11104a, super.getCoroutineContext(), sa0.f15292c, new C18141(null));
    }

    private final HttpResponseData buildResponseData(Response response, GMTDate gMTDate, Object obj, fa0 fa0Var) {
        return new HttpResponseData(new HttpStatusCode(response.f12152d, response.f12151c), gMTDate, OkUtilsKt.fromOkHttp(response.f12154f), OkUtilsKt.fromOkHttp(response.f12150b), obj, fa0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit clientCache$lambda$0(OkHttpClient okHttpClient) {
        okHttpClient.getClass();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OkHttpClient createOkHttpClient(HttpTimeoutConfig httpTimeoutConfig) {
        OkHttpClient preconfigured = getConfig().getPreconfigured();
        if (preconfigured == null) {
            preconfigured = Companion.getOkHttpClientPrototype();
        }
        OkHttpClient.Builder builderM8230b = preconfigured.m8230b();
        builderM8230b.f12085a = new Dispatcher();
        getConfig().getConfig$ktor_client_okhttp().invoke(builderM8230b);
        Proxy proxy = getConfig().getProxy();
        if (proxy != null) {
            if (!nz1.m7903b(proxy, builderM8230b.f12098n)) {
                builderM8230b.f12083D = null;
            }
            builderM8230b.f12098n = proxy;
        }
        if (httpTimeoutConfig != null) {
            OkHttpEngineKt.setupTimeoutAttributes(builderM8230b, httpTimeoutConfig);
        }
        return new OkHttpClient(builderM8230b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object executeHttpRequest(OkHttpClient okHttpClient, Request request, fa0 fa0Var, HttpRequestData httpRequestData, Continuation<? super HttpResponseData> continuation) {
        C18161 c18161;
        GMTDate gMTDate;
        ByteReadChannel empty;
        InterfaceC0444at interfaceC0444atMo8170o;
        if (continuation instanceof C18161) {
            c18161 = (C18161) continuation;
            int i = c18161.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c18161.label = i - Integer.MIN_VALUE;
            } else {
                c18161 = new C18161(continuation);
            }
        } else {
            c18161 = new C18161(continuation);
        }
        Object obj = c18161.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c18161.label;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            GMTDate gMTDateGMTDate$default = DateJvmKt.GMTDate$default(null, 1, null);
            c18161.L$0 = fa0Var;
            c18161.L$1 = httpRequestData;
            c18161.L$2 = gMTDateGMTDate$default;
            c18161.label = 1;
            Object objExecute = OkUtilsKt.execute(okHttpClient, request, httpRequestData, fa0Var, c18161);
            if (objExecute == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = objExecute;
            gMTDate = gMTDateGMTDate$default;
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            gMTDate = (GMTDate) c18161.L$2;
            httpRequestData = (HttpRequestData) c18161.L$1;
            fa0Var = (fa0) c18161.L$0;
            AbstractC2425a.m6890b(obj);
        }
        Response response = (Response) obj;
        ResponseBody responseBody = response.f12155v;
        da0 da0Var = fa0Var.get(xp0.f19105d);
        da0Var.getClass();
        ((f12) da0Var).invokeOnCompletion(new C2771s(responseBody, 23));
        if (responseBody == null || (interfaceC0444atMo8170o = responseBody.mo8170o()) == null || (empty = OkHttpEngineKt.toChannel(interfaceC0444atMo8170o, fa0Var, httpRequestData)) == null) {
            empty = ByteReadChannel.Companion.getEmpty();
        }
        return buildResponseData(response, gMTDate, empty, fa0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit executeHttpRequest$lambda$2(ResponseBody responseBody, Throwable th) {
        if (responseBody != null) {
            responseBody.close();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object executeServerSendEventsRequest(OkHttpClient okHttpClient, Request request, fa0 fa0Var, Continuation<? super HttpResponseData> continuation) throws Throwable {
        C18171 c18171;
        GMTDate gMTDate;
        Object obj;
        if (continuation instanceof C18171) {
            c18171 = (C18171) continuation;
            int i = c18171.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c18171.label = i - Integer.MIN_VALUE;
            } else {
                c18171 = new C18171(continuation);
            }
        } else {
            c18171 = new C18171(continuation);
        }
        Object obj2 = c18171.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c18171.label;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj2);
            GMTDate gMTDateGMTDate$default = DateJvmKt.GMTDate$default(null, 1, null);
            OkHttpSSESession okHttpSSESession = new OkHttpSSESession(okHttpClient, request, fa0Var);
            d40 originResponse$ktor_client_okhttp = okHttpSSESession.getOriginResponse$ktor_client_okhttp();
            c18171.L$0 = fa0Var;
            c18171.L$1 = gMTDateGMTDate$default;
            c18171.L$2 = okHttpSSESession;
            c18171.label = 1;
            Object objAwait = ((e40) originResponse$ktor_client_okhttp).await(c18171);
            if (objAwait == coroutine_suspended) {
                return coroutine_suspended;
            }
            gMTDate = gMTDateGMTDate$default;
            obj2 = objAwait;
            obj = okHttpSSESession;
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            obj = (OkHttpSSESession) c18171.L$2;
            gMTDate = (GMTDate) c18171.L$1;
            fa0Var = (fa0) c18171.L$0;
            AbstractC2425a.m6890b(obj2);
        }
        return buildResponseData((Response) obj2, gMTDate, obj, fa0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object executeWebSocketRequest(OkHttpClient okHttpClient, Request request, fa0 fa0Var, Continuation<? super HttpResponseData> continuation) throws Throwable {
        C18181 c18181;
        GMTDate gMTDate;
        Object obj;
        if (continuation instanceof C18181) {
            c18181 = (C18181) continuation;
            int i = c18181.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c18181.label = i - Integer.MIN_VALUE;
            } else {
                c18181 = new C18181(continuation);
            }
        } else {
            c18181 = new C18181(continuation);
        }
        Object obj2 = c18181.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c18181.label;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj2);
            GMTDate gMTDateGMTDate$default = DateJvmKt.GMTDate$default(null, 1, null);
            WebSocket.Factory webSocketFactory = getConfig().getWebSocketFactory();
            if (webSocketFactory == null) {
                webSocketFactory = okHttpClient;
            }
            OkHttpWebsocketSession okHttpWebsocketSession = new OkHttpWebsocketSession(okHttpClient, webSocketFactory, request, fa0Var);
            okHttpWebsocketSession.start();
            d40 originResponse$ktor_client_okhttp = okHttpWebsocketSession.getOriginResponse$ktor_client_okhttp();
            c18181.L$0 = fa0Var;
            c18181.L$1 = gMTDateGMTDate$default;
            c18181.L$2 = okHttpWebsocketSession;
            c18181.label = 1;
            Object objAwait = ((e40) originResponse$ktor_client_okhttp).await(c18181);
            if (objAwait == coroutine_suspended) {
                return coroutine_suspended;
            }
            gMTDate = gMTDateGMTDate$default;
            obj2 = objAwait;
            obj = okHttpWebsocketSession;
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            obj = (OkHttpWebsocketSession) c18181.L$2;
            gMTDate = (GMTDate) c18181.L$1;
            fa0Var = (fa0) c18181.L$0;
            AbstractC2425a.m6890b(obj2);
        }
        return buildResponseData((Response) obj2, gMTDate, obj, fa0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OkHttpClient okHttpClientPrototype_delegate$lambda$5() {
        return new OkHttpClient(new OkHttpClient.Builder());
    }

    @Override // io.ktor.client.engine.HttpClientEngineBase, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        super.close();
        da0 da0Var = this.requestsJob.get(xp0.f19105d);
        da0Var.getClass();
        ((h12) ((f40) da0Var)).m4397O();
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // io.ktor.client.engine.HttpClientEngine
    public Object execute(HttpRequestData httpRequestData, Continuation<? super HttpResponseData> continuation) throws Throwable {
        C18151 c18151;
        if (continuation instanceof C18151) {
            c18151 = (C18151) continuation;
            int i = c18151.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c18151.label = i - Integer.MIN_VALUE;
            } else {
                c18151 = new C18151(continuation);
            }
        } else {
            c18151 = new C18151(continuation);
        }
        C18151 c18152 = c18151;
        Object objCallContext = c18152.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c18152.label;
        if (i2 == 0) {
            AbstractC2425a.m6890b(objCallContext);
            c18152.L$0 = httpRequestData;
            c18152.label = 1;
            objCallContext = UtilsKt.callContext(c18152);
            if (objCallContext != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                AbstractC2425a.m6890b(objCallContext);
                return objCallContext;
            }
            if (i2 == 3) {
                AbstractC2425a.m6890b(objCallContext);
                return objCallContext;
            }
            if (i2 == 4) {
                AbstractC2425a.m6890b(objCallContext);
                return objCallContext;
            }
            C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        httpRequestData = (HttpRequestData) c18152.L$0;
        AbstractC2425a.m6890b(objCallContext);
        HttpRequestData httpRequestData2 = httpRequestData;
        fa0 fa0Var = (fa0) objCallContext;
        Request requestConvertToOkHttpRequest = OkHttpEngineKt.convertToOkHttpRequest(httpRequestData2, fa0Var);
        OkHttpClient okHttpClient = this.clientCache.get(httpRequestData2.getCapabilityOrNull(HttpTimeoutCapability.INSTANCE));
        if (okHttpClient == null) {
            C0522cg.m1953m("OkHttpClient can't be constructed because HttpTimeout plugin is not installed");
            return null;
        }
        if (HttpRequestKt.isUpgradeRequest(httpRequestData2)) {
            c18152.L$0 = null;
            c18152.label = 2;
            Object objExecuteWebSocketRequest = executeWebSocketRequest(okHttpClient, requestConvertToOkHttpRequest, fa0Var, c18152);
            if (objExecuteWebSocketRequest != coroutine_suspended) {
                return objExecuteWebSocketRequest;
            }
        } else if (HttpRequestKt.isSseRequest(httpRequestData2)) {
            c18152.L$0 = null;
            c18152.label = 3;
            Object objExecuteServerSendEventsRequest = executeServerSendEventsRequest(okHttpClient, requestConvertToOkHttpRequest, fa0Var, c18152);
            if (objExecuteServerSendEventsRequest != coroutine_suspended) {
                return objExecuteServerSendEventsRequest;
            }
        } else {
            c18152.L$0 = null;
            c18152.label = 4;
            Object objExecuteHttpRequest = executeHttpRequest(okHttpClient, requestConvertToOkHttpRequest, fa0Var, httpRequestData2, c18152);
            if (objExecuteHttpRequest != coroutine_suspended) {
                return objExecuteHttpRequest;
            }
        }
        return coroutine_suspended;
    }

    @Override // io.ktor.client.engine.HttpClientEngineBase, io.ktor.client.engine.HttpClientEngine, p000.qa0
    public fa0 getCoroutineContext() {
        return this.coroutineContext;
    }

    @Override // io.ktor.client.engine.HttpClientEngineBase, io.ktor.client.engine.HttpClientEngine
    public Set<HttpClientEngineCapability<?>> getSupportedCapabilities() {
        return this.supportedCapabilities;
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        public final OkHttpClient getOkHttpClientPrototype() {
            return (OkHttpClient) OkHttpEngine.okHttpClientPrototype$delegate.getValue();
        }

        private Companion() {
        }
    }

    @Override // io.ktor.client.engine.HttpClientEngine
    public OkHttpConfig getConfig() {
        return this.config;
    }
}
