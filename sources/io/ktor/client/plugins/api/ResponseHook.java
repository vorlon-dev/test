package io.ktor.client.plugins.api;

import io.ktor.client.HttpClient;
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

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ResponseHook implements ClientHook<da1> {
    public static final ResponseHook INSTANCE = new ResponseHook();

    /* JADX INFO: renamed from: io.ktor.client.plugins.api.ResponseHook$install$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.client.plugins.api.ResponseHook$install$1", m6770f = "KtorCallContexts.kt", m6771l = {65}, m6772m = "invokeSuspend")
    public static final class C18381 extends pa4 implements da1 {
        final /* synthetic */ da1 $handler;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18381(da1 da1Var, Continuation<? super C18381> continuation) {
            super(3, continuation);
            this.$handler = da1Var;
        }

        @Override // p000.da1
        public final Object invoke(PipelineContext<HttpResponse, Unit> pipelineContext, HttpResponse httpResponse, Continuation<? super Unit> continuation) {
            C18381 c18381 = new C18381(this.$handler, continuation);
            c18381.L$0 = pipelineContext;
            return c18381.invokeSuspend(Unit.INSTANCE);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                AbstractC2425a.m6890b(obj);
                PipelineContext pipelineContext = (PipelineContext) this.L$0;
                da1 da1Var = this.$handler;
                OnResponseContext onResponseContext = new OnResponseContext();
                Object subject = pipelineContext.getSubject();
                this.label = 1;
                if (da1Var.invoke(onResponseContext, subject, this) == coroutine_suspended) {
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

    private ResponseHook() {
    }

    @Override // io.ktor.client.plugins.api.ClientHook
    public void install(HttpClient httpClient, da1 da1Var) {
        httpClient.getClass();
        da1Var.getClass();
        httpClient.getReceivePipeline().intercept(HttpReceivePipeline.Phases.getState(), new C18381(da1Var, null));
    }
}
