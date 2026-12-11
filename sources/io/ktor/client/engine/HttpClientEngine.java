package io.ktor.client.engine;

import io.ktor.client.HttpClient;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.HttpRequestData;
import io.ktor.client.request.HttpResponseData;
import io.ktor.client.request.HttpSendPipeline;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.utils.ClientEventsKt;
import io.ktor.util.pipeline.PipelineContext;
import io.ktor.utils.p007io.InternalAPI;
import java.io.Closeable;
import java.util.Set;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.da1;
import p000.f12;
import p000.fa0;
import p000.ha0;
import p000.kh0;
import p000.nk0;
import p000.pa4;
import p000.pr0;
import p000.qa0;
import p000.vz1;
import p000.xh2;
import p000.xp0;
import p000.ym4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public interface HttpClientEngine extends qa0, Closeable {

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class DefaultImpls {
        /* JADX INFO: Access modifiers changed from: private */
        public static void checkExtensions(HttpClientEngine httpClientEngine, HttpRequestData httpRequestData) {
            for (HttpClientEngineCapability<?> httpClientEngineCapability : httpRequestData.getRequiredCapabilities$ktor_client_core()) {
                if (!httpClientEngine.getSupportedCapabilities().contains(httpClientEngineCapability)) {
                    xh2.m11309o(httpClientEngineCapability, "Engine doesn't support ");
                    return;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        public static Object executeWithinCallContext(HttpClientEngine httpClientEngine, HttpRequestData httpRequestData, Continuation<? super HttpResponseData> continuation) {
            HttpClientEngine$executeWithinCallContext$1 httpClientEngine$executeWithinCallContext$1;
            if (continuation instanceof HttpClientEngine$executeWithinCallContext$1) {
                httpClientEngine$executeWithinCallContext$1 = (HttpClientEngine$executeWithinCallContext$1) continuation;
                int i = httpClientEngine$executeWithinCallContext$1.label;
                if ((i & Integer.MIN_VALUE) != 0) {
                    httpClientEngine$executeWithinCallContext$1.label = i - Integer.MIN_VALUE;
                } else {
                    httpClientEngine$executeWithinCallContext$1 = new HttpClientEngine$executeWithinCallContext$1(continuation);
                }
            } else {
                httpClientEngine$executeWithinCallContext$1 = new HttpClientEngine$executeWithinCallContext$1(continuation);
            }
            Object objCreateCallContext = httpClientEngine$executeWithinCallContext$1.result;
            Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
            int i2 = httpClientEngine$executeWithinCallContext$1.label;
            if (i2 == 0) {
                AbstractC2425a.m6890b(objCreateCallContext);
                f12 executionContext = httpRequestData.getExecutionContext();
                httpClientEngine$executeWithinCallContext$1.L$0 = httpClientEngine;
                httpClientEngine$executeWithinCallContext$1.L$1 = httpRequestData;
                httpClientEngine$executeWithinCallContext$1.label = 1;
                objCreateCallContext = HttpClientEngineKt.createCallContext(httpClientEngine, executionContext, httpClientEngine$executeWithinCallContext$1);
                if (objCreateCallContext != coroutine_suspended) {
                }
            }
            if (i2 != 1) {
                if (i2 == 2) {
                    AbstractC2425a.m6890b(objCreateCallContext);
                    return objCreateCallContext;
                }
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            httpRequestData = (HttpRequestData) httpClientEngine$executeWithinCallContext$1.L$1;
            httpClientEngine = (HttpClientEngine) httpClientEngine$executeWithinCallContext$1.L$0;
            AbstractC2425a.m6890b(objCreateCallContext);
            fa0 fa0Var = (fa0) objCreateCallContext;
            nk0 nk0VarM11689c = ym4.m11689c(httpClientEngine, fa0Var.plus(new KtorCallContextElement(fa0Var)), new HttpClientEngine$executeWithinCallContext$2(httpClientEngine, httpRequestData, null), 2);
            httpClientEngine$executeWithinCallContext$1.L$0 = null;
            httpClientEngine$executeWithinCallContext$1.L$1 = null;
            httpClientEngine$executeWithinCallContext$1.label = 2;
            Object objAwait = nk0VarM11689c.await(httpClientEngine$executeWithinCallContext$1);
            return objAwait == coroutine_suspended ? coroutine_suspended : objAwait;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean getClosed(HttpClientEngine httpClientEngine) {
            f12 f12Var = (f12) httpClientEngine.getCoroutineContext().get(xp0.f19105d);
            return !(f12Var != null ? f12Var.isActive() : false);
        }

        public static Set<HttpClientEngineCapability<?>> getSupportedCapabilities(HttpClientEngine httpClientEngine) {
            return pr0.f13592a;
        }

        @InternalAPI
        public static void install(HttpClientEngine httpClientEngine, HttpClient httpClient) {
            httpClient.getClass();
            httpClient.getSendPipeline().intercept(HttpSendPipeline.Phases.getEngine(), new C18101(httpClient, httpClientEngine, null));
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.engine.HttpClientEngine$install$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.client.engine.HttpClientEngine$install$1", m6770f = "HttpClientEngine.kt", m6771l = {154, 166}, m6772m = "invokeSuspend")
    public static final class C18101 extends pa4 implements da1 {
        final /* synthetic */ HttpClient $client;
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;
        final /* synthetic */ HttpClientEngine this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18101(HttpClient httpClient, HttpClientEngine httpClientEngine, Continuation<? super C18101> continuation) {
            super(3, continuation);
            this.$client = httpClient;
            this.this$0 = httpClientEngine;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$2(HttpClient httpClient, HttpResponse httpResponse, Throwable th) {
            if (th != null) {
                httpClient.getMonitor().raise(ClientEventsKt.getHttpResponseCancelled(), httpResponse);
            }
            return Unit.INSTANCE;
        }

        @Override // p000.da1
        public final Object invoke(PipelineContext<Object, HttpRequestBuilder> pipelineContext, Object obj, Continuation<? super Unit> continuation) {
            C18101 c18101 = new C18101(this.$client, this.this$0, continuation);
            c18101.L$0 = pipelineContext;
            c18101.L$1 = obj;
            return c18101.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:30:0x00ec, code lost:
        
            if (r3.proceedWith(r5, r9) == r0) goto L31;
         */
        @Override // p000.AbstractC2620on
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                Method dump skipped, instruction units count: 242
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.engine.HttpClientEngine.C18101.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @InternalAPI
    Object execute(HttpRequestData httpRequestData, Continuation<? super HttpResponseData> continuation);

    HttpClientEngineConfig getConfig();

    @Override // p000.qa0
    /* synthetic */ fa0 getCoroutineContext();

    ha0 getDispatcher();

    Set<HttpClientEngineCapability<?>> getSupportedCapabilities();

    @InternalAPI
    void install(HttpClient httpClient);
}
