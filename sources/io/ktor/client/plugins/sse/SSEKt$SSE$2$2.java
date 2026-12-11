package io.ktor.client.plugins.sse;

import io.ktor.client.call.HttpClientCall;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpResponseContainer;
import io.ktor.client.statement.HttpResponseKt;
import io.ktor.sse.ServerSentEvent;
import io.ktor.sse.TypedServerSentEvent;
import io.ktor.util.logging.LoggerJvmKt;
import io.ktor.util.pipeline.PipelineContext;
import io.ktor.util.reflect.TypeInfo;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.ba1;
import p000.da1;
import p000.fa0;
import p000.fm3;
import p000.kh0;
import p000.nz1;
import p000.pa4;
import p000.vz1;
import p000.x21;
import p000.y21;
import p000.yc2;
import p000.z80;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@kh0(m6769c = "io.ktor.client.plugins.sse.SSEKt$SSE$2$2", m6770f = "SSE.kt", m6771l = {149}, m6772m = "invokeSuspend")
public final class SSEKt$SSE$2$2 extends pa4 implements da1 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    public SSEKt$SSE$2$2(Continuation<? super SSEKt$SSE$2$2> continuation) {
        super(3, continuation);
    }

    @Override // p000.da1
    public final Object invoke(PipelineContext<HttpResponseContainer, HttpClientCall> pipelineContext, HttpResponseContainer httpResponseContainer, Continuation<? super Unit> continuation) {
        SSEKt$SSE$2$2 sSEKt$SSE$2$2 = new SSEKt$SSE$2$2(continuation);
        sSEKt$SSE$2$2.L$0 = pipelineContext;
        sSEKt$SSE$2$2.L$1 = httpResponseContainer;
        return sSEKt$SSE$2$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            AbstractC2425a.m6890b(obj);
            PipelineContext pipelineContext = (PipelineContext) this.L$0;
            HttpResponseContainer httpResponseContainer = (HttpResponseContainer) this.L$1;
            TypeInfo typeInfoComponent1 = httpResponseContainer.component1();
            final Object objComponent2 = httpResponseContainer.component2();
            HttpResponse response = ((HttpClientCall) pipelineContext.getContext()).getResponse();
            if (!nz1.m7903b(HttpResponseKt.getRequest(response).getAttributes().getOrNull(BuildersKt.getSseRequestAttr()), Boolean.TRUE)) {
                yc2 logger = SSEKt.getLOGGER();
                if (LoggerJvmKt.isTraceEnabled(logger)) {
                    logger.mo4279h("Skipping non SSE response from " + HttpResponseKt.getRequest(response).getUrl());
                }
                return Unit.INSTANCE;
            }
            SSEKt.checkResponse(response);
            if (!(objComponent2 instanceof SSESession)) {
                throw new SSEClientException(response, null, "Expected " + fm3.m3701a(SSESession.class).m3239f() + " content but was " + objComponent2, 2, null);
            }
            yc2 logger2 = SSEKt.getLOGGER();
            if (LoggerJvmKt.isTraceEnabled(logger2)) {
                logger2.mo4279h("Receive SSE session from " + HttpResponseKt.getRequest(response).getUrl() + ": " + objComponent2);
            }
            final ba1 ba1Var = (ba1) HttpResponseKt.getRequest(response).getAttributes().getOrNull(BuildersKt.getDeserializerAttr());
            HttpResponseContainer httpResponseContainer2 = new HttpResponseContainer(typeInfoComponent1, ba1Var != null ? new ClientSSESessionWithDeserialization((HttpClientCall) pipelineContext.getContext(), new SSESessionWithDeserialization(objComponent2, ba1Var) { // from class: io.ktor.client.plugins.sse.SSEKt$SSE$2$2$clientSSESession$1$1
                private final fa0 coroutineContext;
                private final ba1 deserializer;
                private final x21 incoming;

                {
                    SSESession sSESession = (SSESession) objComponent2;
                    final x21 incoming = sSESession.getIncoming();
                    this.incoming = new x21() { // from class: io.ktor.client.plugins.sse.SSEKt$SSE$2$2$clientSSESession$1$1$special$$inlined$map$1

                        /* JADX INFO: renamed from: io.ktor.client.plugins.sse.SSEKt$SSE$2$2$clientSSESession$1$1$special$$inlined$map$1$2 */
                        /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
                        public static final class C18872<T> implements y21 {
                            final /* synthetic */ y21 $this_unsafeFlow;

                            /* JADX INFO: renamed from: io.ktor.client.plugins.sse.SSEKt$SSE$2$2$clientSSESession$1$1$special$$inlined$map$1$2$1, reason: invalid class name */
                            @kh0(m6769c = "io.ktor.client.plugins.sse.SSEKt$SSE$2$2$clientSSESession$1$1$special$$inlined$map$1$2", m6770f = "SSE.kt", m6771l = {50}, m6772m = "emit")
                            public static final class AnonymousClass1 extends z80 {
                                Object L$0;
                                int label;
                                /* synthetic */ Object result;

                                public AnonymousClass1(Continuation continuation) {
                                    super(continuation);
                                }

                                @Override // p000.AbstractC2620on
                                public final Object invokeSuspend(Object obj) {
                                    this.result = obj;
                                    this.label |= Integer.MIN_VALUE;
                                    return C18872.this.emit(null, this);
                                }
                            }

                            public C18872(y21 y21Var) {
                                this.$this_unsafeFlow = y21Var;
                            }

                            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                            @Override // p000.y21
                            public final Object emit(Object obj, Continuation continuation) {
                                AnonymousClass1 anonymousClass1;
                                if (continuation instanceof AnonymousClass1) {
                                    anonymousClass1 = (AnonymousClass1) continuation;
                                    int i = anonymousClass1.label;
                                    if ((i & Integer.MIN_VALUE) != 0) {
                                        anonymousClass1.label = i - Integer.MIN_VALUE;
                                    } else {
                                        anonymousClass1 = new AnonymousClass1(continuation);
                                    }
                                } else {
                                    anonymousClass1 = new AnonymousClass1(continuation);
                                }
                                Object obj2 = anonymousClass1.result;
                                Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
                                int i2 = anonymousClass1.label;
                                if (i2 == 0) {
                                    AbstractC2425a.m6890b(obj2);
                                    y21 y21Var = this.$this_unsafeFlow;
                                    ServerSentEvent serverSentEvent = (ServerSentEvent) obj;
                                    TypedServerSentEvent typedServerSentEvent = new TypedServerSentEvent(serverSentEvent.getData(), serverSentEvent.getEvent(), serverSentEvent.getId(), serverSentEvent.getRetry(), serverSentEvent.getComments());
                                    anonymousClass1.label = 1;
                                    if (y21Var.emit(typedServerSentEvent, anonymousClass1) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                } else {
                                    if (i2 != 1) {
                                        C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                                        return null;
                                    }
                                    AbstractC2425a.m6890b(obj2);
                                }
                                return Unit.INSTANCE;
                            }
                        }

                        @Override // p000.x21
                        public Object collect(y21 y21Var, Continuation continuation) {
                            Object objCollect = incoming.collect(new C18872(y21Var), continuation);
                            return objCollect == vz1.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                        }
                    };
                    this.deserializer = ba1Var;
                    this.coroutineContext = sSESession.getCoroutineContext();
                }

                @Override // io.ktor.client.plugins.sse.SSESessionWithDeserialization, p000.qa0
                public fa0 getCoroutineContext() {
                    return this.coroutineContext;
                }

                @Override // io.ktor.client.plugins.sse.SSESessionWithDeserialization
                public ba1 getDeserializer() {
                    return this.deserializer;
                }

                @Override // io.ktor.client.plugins.sse.SSESessionWithDeserialization
                public x21 getIncoming() {
                    return this.incoming;
                }
            }) : new ClientSSESession((HttpClientCall) pipelineContext.getContext(), (SSESession) objComponent2));
            this.L$0 = null;
            this.label = 1;
            if (pipelineContext.proceedWith(httpResponseContainer2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC2425a.m6890b(obj);
        }
        return Unit.INSTANCE;
    }
}
