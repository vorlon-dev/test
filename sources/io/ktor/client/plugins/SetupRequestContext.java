package io.ktor.client.plugins;

import io.ktor.client.HttpClient;
import io.ktor.client.plugins.api.ClientHook;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.HttpRequestPipeline;
import io.ktor.util.pipeline.PipelineContext;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.C2989x6;
import p000.da1;
import p000.kh0;
import p000.n91;
import p000.pa4;
import p000.vz1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class SetupRequestContext implements ClientHook<da1> {
    public static final SetupRequestContext INSTANCE = new SetupRequestContext();

    /* JADX INFO: renamed from: io.ktor.client.plugins.SetupRequestContext$install$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.client.plugins.SetupRequestContext$install$1", m6770f = "HttpRequestLifecycle.kt", m6771l = {42}, m6772m = "invokeSuspend")
    public static final class C18351 extends pa4 implements da1 {
        final /* synthetic */ da1 $handler;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: io.ktor.client.plugins.SetupRequestContext$install$1$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
        public /* synthetic */ class AnonymousClass1 extends C2989x6 implements n91 {
            public AnonymousClass1(Object obj) {
                super(1, obj, PipelineContext.class, "proceed", "proceed(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 8);
            }

            @Override // p000.n91
            public final Object invoke(Continuation<? super Unit> continuation) {
                return C18351.invokeSuspend$proceed((PipelineContext) this.receiver, continuation);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18351(da1 da1Var, Continuation<? super C18351> continuation) {
            super(3, continuation);
            this.$handler = da1Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ Object invokeSuspend$proceed(PipelineContext pipelineContext, Continuation continuation) {
            Object objProceed = pipelineContext.proceed(continuation);
            return objProceed == vz1.getCOROUTINE_SUSPENDED() ? objProceed : Unit.INSTANCE;
        }

        @Override // p000.da1
        public final Object invoke(PipelineContext<Object, HttpRequestBuilder> pipelineContext, Object obj, Continuation<? super Unit> continuation) {
            C18351 c18351 = new C18351(this.$handler, continuation);
            c18351.L$0 = pipelineContext;
            return c18351.invokeSuspend(Unit.INSTANCE);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                AbstractC2425a.m6890b(obj);
                PipelineContext pipelineContext = (PipelineContext) this.L$0;
                da1 da1Var = this.$handler;
                Object context = pipelineContext.getContext();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(pipelineContext);
                this.label = 1;
                if (da1Var.invoke(context, anonymousClass1, this) == coroutine_suspended) {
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

    private SetupRequestContext() {
    }

    @Override // io.ktor.client.plugins.api.ClientHook
    public void install(HttpClient httpClient, da1 da1Var) {
        httpClient.getClass();
        da1Var.getClass();
        httpClient.getRequestPipeline().intercept(HttpRequestPipeline.Phases.getBefore(), new C18351(da1Var, null));
    }
}
