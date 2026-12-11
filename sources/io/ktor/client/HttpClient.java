package io.ktor.client;

import android.content.res.TypedArray;
import android.media.MediaDrm;
import android.media.MediaMetadataRetriever;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.engine.HttpClientEngine;
import io.ktor.client.engine.HttpClientEngineCapability;
import io.ktor.client.engine.HttpClientEngineConfig;
import io.ktor.client.plugins.BodyProgressKt;
import io.ktor.client.plugins.DefaultResponseValidationKt;
import io.ktor.client.plugins.DefaultTransformKt;
import io.ktor.client.plugins.DoubleReceivePluginKt;
import io.ktor.client.plugins.HttpCallValidatorKt;
import io.ktor.client.plugins.HttpClientPluginKt;
import io.ktor.client.plugins.HttpPlainTextKt;
import io.ktor.client.plugins.HttpRedirectKt;
import io.ktor.client.plugins.HttpRequestLifecycleKt;
import io.ktor.client.plugins.HttpSend;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.HttpRequestPipeline;
import io.ktor.client.request.HttpSendPipeline;
import io.ktor.client.statement.HttpReceivePipeline;
import io.ktor.client.statement.HttpResponseContainer;
import io.ktor.client.statement.HttpResponsePipeline;
import io.ktor.client.utils.ClientEventsKt;
import io.ktor.client.utils.HttpResponseReceiveFail;
import io.ktor.events.Events;
import io.ktor.util.AttributeKey;
import io.ktor.util.Attributes;
import io.ktor.util.AttributesJvmKt;
import io.ktor.util.pipeline.PipelineContext;
import java.io.Closeable;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.C2771s;
import p000.a73;
import p000.da1;
import p000.f12;
import p000.f40;
import p000.fa0;
import p000.h12;
import p000.kh0;
import p000.n91;
import p000.pa4;
import p000.qa0;
import p000.si0;
import p000.u30;
import p000.ui1;
import p000.vz1;
import p000.xp0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class HttpClient implements qa0, Closeable {
    private static final /* synthetic */ AtomicIntegerFieldUpdater closed$FU = AtomicIntegerFieldUpdater.newUpdater(HttpClient.class, "closed");
    private final Attributes attributes;
    private final f40 clientJob;
    private volatile /* synthetic */ int closed;
    private final HttpClientConfig<HttpClientEngineConfig> config;
    private final fa0 coroutineContext;
    private final HttpClientEngine engine;
    private final HttpClientEngineConfig engineConfig;
    private boolean manageEngine;
    private final Events monitor;
    private final HttpReceivePipeline receivePipeline;
    private final HttpRequestPipeline requestPipeline;
    private final HttpResponsePipeline responsePipeline;
    private final HttpSendPipeline sendPipeline;
    private final HttpClientConfig<? extends HttpClientEngineConfig> userConfig;

    /* JADX INFO: renamed from: io.ktor.client.HttpClient$2 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.client.HttpClient$2", m6770f = "HttpClient.kt", m6771l = {1367, 1369}, m6772m = "invokeSuspend")
    public static final class C18042 extends pa4 implements da1 {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public C18042(Continuation<? super C18042> continuation) {
            super(3, continuation);
        }

        @Override // p000.da1
        public final Object invoke(PipelineContext<Object, HttpRequestBuilder> pipelineContext, Object obj, Continuation<? super Unit> continuation) {
            C18042 c18042 = HttpClient.this.new C18042(continuation);
            c18042.L$0 = pipelineContext;
            c18042.L$1 = obj;
            return c18042.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x0061, code lost:
        
            if (r4.proceedWith(r1, r9) == r0) goto L18;
         */
        @Override // p000.AbstractC2620on
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r0 = p000.vz1.getCOROUTINE_SUSPENDED()
                int r1 = r9.label
                r2 = 0
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L23
                if (r1 == r4) goto L19
                if (r1 != r3) goto L13
                kotlin.AbstractC2425a.m6890b(r10)
                goto L64
            L13:
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                p000.C0522cg.m1953m(r9)
                return r2
            L19:
                java.lang.Object r1 = r9.L$1
                java.lang.Object r4 = r9.L$0
                io.ktor.util.pipeline.PipelineContext r4 = (io.ktor.util.pipeline.PipelineContext) r4
                kotlin.AbstractC2425a.m6890b(r10)
                goto L4f
            L23:
                kotlin.AbstractC2425a.m6890b(r10)
                java.lang.Object r10 = r9.L$0
                io.ktor.util.pipeline.PipelineContext r10 = (io.ktor.util.pipeline.PipelineContext) r10
                java.lang.Object r1 = r9.L$1
                boolean r5 = r1 instanceof io.ktor.client.call.HttpClientCall
                if (r5 == 0) goto L67
                io.ktor.client.HttpClient r5 = io.ktor.client.HttpClient.this
                io.ktor.client.statement.HttpReceivePipeline r5 = r5.getReceivePipeline()
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                r7 = r1
                io.ktor.client.call.HttpClientCall r7 = (io.ktor.client.call.HttpClientCall) r7
                io.ktor.client.statement.HttpResponse r7 = r7.getResponse()
                r9.L$0 = r10
                r9.L$1 = r1
                r9.label = r4
                java.lang.Object r4 = r5.execute(r6, r7, r9)
                if (r4 != r0) goto L4c
                goto L63
            L4c:
                r8 = r4
                r4 = r10
                r10 = r8
            L4f:
                io.ktor.client.statement.HttpResponse r10 = (io.ktor.client.statement.HttpResponse) r10
                r5 = r1
                io.ktor.client.call.HttpClientCall r5 = (io.ktor.client.call.HttpClientCall) r5
                r5.setResponse$ktor_client_core(r10)
                r9.L$0 = r2
                r9.L$1 = r2
                r9.label = r3
                java.lang.Object r9 = r4.proceedWith(r1, r9)
                if (r9 != r0) goto L64
            L63:
                return r0
            L64:
                kotlin.Unit r9 = kotlin.Unit.INSTANCE
                return r9
            L67:
                java.lang.StringBuilder r9 = new java.lang.StringBuilder
                java.lang.String r10 = "Error: HttpClientCall expected, but found "
                r9.<init>(r10)
                r9.append(r1)
                java.lang.Class r10 = r1.getClass()
                dz r10 = p000.fm3.m3701a(r10)
                r0 = 40
                r9.append(r0)
                r9.append(r10)
                java.lang.String r10 = ")."
                r9.append(r10)
                java.lang.String r9 = r9.toString()
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r9 = r9.toString()
                r10.<init>(r9)
                throw r10
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.HttpClient.C18042.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.HttpClient$4 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.client.HttpClient$4", m6770f = "HttpClient.kt", m6771l = {1401}, m6772m = "invokeSuspend")
    public static final class C18054 extends pa4 implements da1 {
        private /* synthetic */ Object L$0;
        int label;

        public C18054(Continuation<? super C18054> continuation) {
            super(3, continuation);
        }

        @Override // p000.da1
        public final Object invoke(PipelineContext<HttpResponseContainer, HttpClientCall> pipelineContext, HttpResponseContainer httpResponseContainer, Continuation<? super Unit> continuation) {
            C18054 c18054 = HttpClient.this.new C18054(continuation);
            c18054.L$0 = pipelineContext;
            return c18054.invokeSuspend(Unit.INSTANCE);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) throws Throwable {
            PipelineContext pipelineContext;
            Throwable th;
            Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                AbstractC2425a.m6890b(obj);
                PipelineContext pipelineContext2 = (PipelineContext) this.L$0;
                try {
                    this.L$0 = pipelineContext2;
                    this.label = 1;
                    Object objProceed = pipelineContext2.proceed(this);
                    if (objProceed == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    pipelineContext = pipelineContext2;
                    obj = objProceed;
                } catch (Throwable th2) {
                    pipelineContext = pipelineContext2;
                    th = th2;
                    HttpClient.this.getMonitor().raise(ClientEventsKt.getHttpResponseReceiveFailed(), new HttpResponseReceiveFail(((HttpClientCall) pipelineContext.getContext()).getResponse(), th));
                    throw th;
                }
            } else {
                if (i != 1) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                pipelineContext = (PipelineContext) this.L$0;
                try {
                    AbstractC2425a.m6890b(obj);
                } catch (Throwable th3) {
                    th = th3;
                    HttpClient.this.getMonitor().raise(ClientEventsKt.getHttpResponseReceiveFailed(), new HttpResponseReceiveFail(((HttpClientCall) pipelineContext.getContext()).getResponse(), th));
                    throw th;
                }
            }
            return Unit.INSTANCE;
        }
    }

    public HttpClient(HttpClientEngine httpClientEngine, HttpClientConfig<? extends HttpClientEngineConfig> httpClientConfig) {
        httpClientEngine.getClass();
        httpClientConfig.getClass();
        this.engine = httpClientEngine;
        this.userConfig = httpClientConfig;
        boolean z = false;
        this.closed = 0;
        h12 h12Var = new h12((f12) httpClientEngine.getCoroutineContext().get(xp0.f19105d));
        this.clientJob = h12Var;
        this.coroutineContext = httpClientEngine.getCoroutineContext().plus(h12Var);
        int i = 1;
        si0 si0Var = null;
        this.requestPipeline = new HttpRequestPipeline(z, i, si0Var);
        HttpResponsePipeline httpResponsePipeline = new HttpResponsePipeline(z, i, si0Var);
        this.responsePipeline = httpResponsePipeline;
        HttpSendPipeline httpSendPipeline = new HttpSendPipeline(z, i, si0Var);
        this.sendPipeline = httpSendPipeline;
        this.receivePipeline = new HttpReceivePipeline(z, i, si0Var);
        this.attributes = AttributesJvmKt.Attributes(true);
        this.engineConfig = httpClientEngine.getConfig();
        this.monitor = new Events();
        HttpClientConfig<HttpClientEngineConfig> httpClientConfig2 = new HttpClientConfig<>();
        this.config = httpClientConfig2;
        if (this.manageEngine) {
            h12Var.invokeOnCompletion(new C2771s(this, 11));
        }
        httpClientEngine.install(this);
        httpSendPipeline.intercept(HttpSendPipeline.Phases.getReceive(), new C18042(null));
        HttpClientConfig.install$default(httpClientConfig2, HttpRequestLifecycleKt.getHttpRequestLifecycle(), null, 2, null);
        HttpClientConfig.install$default(httpClientConfig2, BodyProgressKt.getBodyProgress(), null, 2, null);
        HttpClientConfig.install$default(httpClientConfig2, DoubleReceivePluginKt.getSaveBodyPlugin(), null, 2, null);
        if (httpClientConfig.getUseDefaultTransformers()) {
            httpClientConfig2.install("DefaultTransformers", new ui1(i));
        }
        HttpClientConfig.install$default(httpClientConfig2, HttpSend.Plugin, null, 2, null);
        HttpClientConfig.install$default(httpClientConfig2, HttpCallValidatorKt.getHttpCallValidator(), null, 2, null);
        if (httpClientConfig.getFollowRedirects()) {
            HttpClientConfig.install$default(httpClientConfig2, HttpRedirectKt.getHttpRedirect(), null, 2, null);
        }
        httpClientConfig2.plusAssign(httpClientConfig);
        if (httpClientConfig.getUseDefaultTransformers()) {
            HttpClientConfig.install$default(httpClientConfig2, HttpPlainTextKt.getHttpPlainText(), null, 2, null);
        }
        DefaultResponseValidationKt.addDefaultResponseValidation(httpClientConfig2);
        httpClientConfig2.install(this);
        httpResponsePipeline.intercept(HttpResponsePipeline.Phases.getReceive(), new C18054(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(HttpClient httpClient, Throwable th) {
        if (th != null) {
            u30.m10284j(httpClient.engine, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda$2$lambda$1(HttpClient httpClient) {
        httpClient.getClass();
        DefaultTransformKt.defaultTransformers(httpClient);
        return Unit.INSTANCE;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Exception {
        boolean zIsTerminated;
        if (closed$FU.compareAndSet(this, 0, 1)) {
            Attributes attributes = (Attributes) this.attributes.get(HttpClientPluginKt.getPLUGIN_INSTALLED_LIST());
            Iterator<T> it = attributes.getAllKeys().iterator();
            while (it.hasNext()) {
                AttributeKey attributeKey = (AttributeKey) it.next();
                attributeKey.getClass();
                Object obj = attributes.get(attributeKey);
                if (obj instanceof AutoCloseable) {
                    AutoCloseable autoCloseable = (AutoCloseable) obj;
                    if (autoCloseable instanceof AutoCloseable) {
                        autoCloseable.close();
                    } else if (autoCloseable instanceof ExecutorService) {
                        ExecutorService executorService = (ExecutorService) autoCloseable;
                        if (executorService != ForkJoinPool.commonPool() && !(zIsTerminated = executorService.isTerminated())) {
                            executorService.shutdown();
                            boolean z = false;
                            while (!zIsTerminated) {
                                try {
                                    zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                                } catch (InterruptedException unused) {
                                    if (!z) {
                                        executorService.shutdownNow();
                                        z = true;
                                    }
                                }
                            }
                            if (z) {
                                Thread.currentThread().interrupt();
                            }
                        }
                    } else if (autoCloseable instanceof TypedArray) {
                        ((TypedArray) autoCloseable).recycle();
                    } else if (autoCloseable instanceof MediaMetadataRetriever) {
                        ((MediaMetadataRetriever) autoCloseable).release();
                    } else {
                        if (!(autoCloseable instanceof MediaDrm)) {
                            a73.m203n();
                            return;
                        }
                        ((MediaDrm) autoCloseable).release();
                    }
                }
            }
            ((h12) this.clientJob).m4397O();
            if (this.manageEngine) {
                this.engine.close();
            }
        }
    }

    public final HttpClient config(n91 n91Var) {
        n91Var.getClass();
        HttpClientEngine httpClientEngine = this.engine;
        HttpClientConfig httpClientConfig = new HttpClientConfig();
        httpClientConfig.plusAssign(this.userConfig);
        n91Var.invoke(httpClientConfig);
        return new HttpClient(httpClientEngine, httpClientConfig, this.manageEngine);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object execute$ktor_client_core(HttpRequestBuilder httpRequestBuilder, Continuation<? super HttpClientCall> continuation) {
        HttpClient$execute$1 httpClient$execute$1;
        if (continuation instanceof HttpClient$execute$1) {
            httpClient$execute$1 = (HttpClient$execute$1) continuation;
            int i = httpClient$execute$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                httpClient$execute$1.label = i - Integer.MIN_VALUE;
            } else {
                httpClient$execute$1 = new HttpClient$execute$1(this, continuation);
            }
        } else {
            httpClient$execute$1 = new HttpClient$execute$1(this, continuation);
        }
        Object objExecute = httpClient$execute$1.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = httpClient$execute$1.label;
        if (i2 == 0) {
            AbstractC2425a.m6890b(objExecute);
            this.monitor.raise(ClientEventsKt.getHttpRequestCreated(), httpRequestBuilder);
            HttpRequestPipeline httpRequestPipeline = this.requestPipeline;
            Object body = httpRequestBuilder.getBody();
            httpClient$execute$1.label = 1;
            objExecute = httpRequestPipeline.execute(httpRequestBuilder, body, httpClient$execute$1);
            if (objExecute == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC2425a.m6890b(objExecute);
        }
        objExecute.getClass();
        return (HttpClientCall) objExecute;
    }

    public final Attributes getAttributes() {
        return this.attributes;
    }

    public final HttpClientConfig<HttpClientEngineConfig> getConfig$ktor_client_core() {
        return this.config;
    }

    @Override // p000.qa0
    public fa0 getCoroutineContext() {
        return this.coroutineContext;
    }

    public final HttpClientEngine getEngine() {
        return this.engine;
    }

    public final HttpClientEngineConfig getEngineConfig() {
        return this.engineConfig;
    }

    public final Events getMonitor() {
        return this.monitor;
    }

    public final HttpReceivePipeline getReceivePipeline() {
        return this.receivePipeline;
    }

    public final HttpRequestPipeline getRequestPipeline() {
        return this.requestPipeline;
    }

    public final HttpResponsePipeline getResponsePipeline() {
        return this.responsePipeline;
    }

    public final HttpSendPipeline getSendPipeline() {
        return this.sendPipeline;
    }

    public final boolean isSupported(HttpClientEngineCapability<?> httpClientEngineCapability) {
        httpClientEngineCapability.getClass();
        return this.engine.getSupportedCapabilities().contains(httpClientEngineCapability);
    }

    public String toString() {
        return "HttpClient[" + this.engine + ']';
    }

    public /* synthetic */ HttpClient(HttpClientEngine httpClientEngine, HttpClientConfig httpClientConfig, int i, si0 si0Var) {
        this(httpClientEngine, (i & 2) != 0 ? new HttpClientConfig() : httpClientConfig);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HttpClient(HttpClientEngine httpClientEngine, HttpClientConfig<? extends HttpClientEngineConfig> httpClientConfig, boolean z) {
        this(httpClientEngine, httpClientConfig);
        httpClientEngine.getClass();
        httpClientConfig.getClass();
        this.manageEngine = z;
    }
}
