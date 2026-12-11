package io.ktor.client.plugins.api;

import io.ktor.client.HttpClient;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.HttpRequestPipeline;
import io.ktor.util.pipeline.PipelineContext;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.ba1;
import p000.da1;
import p000.kh0;
import p000.pa4;
import p000.vz1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class SetupRequest implements ClientHook<ba1> {
    public static final SetupRequest INSTANCE = new SetupRequest();

    /* JADX INFO: renamed from: io.ktor.client.plugins.api.SetupRequest$install$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.client.plugins.api.SetupRequest$install$1", m6770f = "CommonHooks.kt", m6771l = {24}, m6772m = "invokeSuspend")
    public static final class C18411 extends pa4 implements da1 {
        final /* synthetic */ ba1 $handler;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18411(ba1 ba1Var, Continuation<? super C18411> continuation) {
            super(3, continuation);
            this.$handler = ba1Var;
        }

        @Override // p000.da1
        public final Object invoke(PipelineContext<Object, HttpRequestBuilder> pipelineContext, Object obj, Continuation<? super Unit> continuation) {
            C18411 c18411 = new C18411(this.$handler, continuation);
            c18411.L$0 = pipelineContext;
            return c18411.invokeSuspend(Unit.INSTANCE);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                AbstractC2425a.m6890b(obj);
                PipelineContext pipelineContext = (PipelineContext) this.L$0;
                ba1 ba1Var = this.$handler;
                Object context = pipelineContext.getContext();
                this.label = 1;
                if (ba1Var.invoke(context, this) == coroutine_suspended) {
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

    private SetupRequest() {
    }

    @Override // io.ktor.client.plugins.api.ClientHook
    public void install(HttpClient httpClient, ba1 ba1Var) {
        httpClient.getClass();
        ba1Var.getClass();
        httpClient.getRequestPipeline().intercept(HttpRequestPipeline.Phases.getBefore(), new C18411(ba1Var, null));
    }
}
