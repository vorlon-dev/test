package io.ktor.client.plugins.observer;

import io.ktor.client.HttpClient;
import io.ktor.client.plugins.api.ClientHook;
import io.ktor.client.statement.HttpReceivePipeline;
import io.ktor.client.statement.HttpResponse;
import io.ktor.util.pipeline.PipelineContext;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.da1;
import p000.kh0;
import p000.pa4;
import p000.vz1;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class AfterReceiveHook implements ClientHook<da1> {
    public static final AfterReceiveHook INSTANCE = new AfterReceiveHook();

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Context {
        private final PipelineContext<HttpResponse, Unit> context;

        public Context(PipelineContext<HttpResponse, Unit> pipelineContext) {
            pipelineContext.getClass();
            this.context = pipelineContext;
        }

        public final Object proceedWith(HttpResponse httpResponse, Continuation<? super HttpResponse> continuation) {
            return this.context.proceedWith(httpResponse, continuation);
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.plugins.observer.AfterReceiveHook$install$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.client.plugins.observer.AfterReceiveHook$install$1", m6770f = "ResponseObserver.kt", m6771l = {92}, m6772m = "invokeSuspend")
    public static final class C18781 extends pa4 implements da1 {
        final /* synthetic */ da1 $handler;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18781(da1 da1Var, Continuation<? super C18781> continuation) {
            super(3, continuation);
            this.$handler = da1Var;
        }

        @Override // p000.da1
        public final Object invoke(PipelineContext<HttpResponse, Unit> pipelineContext, HttpResponse httpResponse, Continuation<? super Unit> continuation) {
            C18781 c18781 = new C18781(this.$handler, continuation);
            c18781.L$0 = pipelineContext;
            return c18781.invokeSuspend(Unit.INSTANCE);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                AbstractC2425a.m6890b(obj);
                PipelineContext pipelineContext = (PipelineContext) this.L$0;
                da1 da1Var = this.$handler;
                Context context = new Context(pipelineContext);
                Object subject = pipelineContext.getSubject();
                this.label = 1;
                if (da1Var.invoke(context, subject, this) == coroutine_suspended) {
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

    private AfterReceiveHook() {
    }

    @Override // io.ktor.client.plugins.api.ClientHook
    public void install(HttpClient httpClient, da1 da1Var) {
        httpClient.getClass();
        da1Var.getClass();
        httpClient.getReceivePipeline().intercept(HttpReceivePipeline.Phases.getAfter(), new C18781(da1Var, null));
    }
}
