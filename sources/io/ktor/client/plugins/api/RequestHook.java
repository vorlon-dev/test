package io.ktor.client.plugins.api;

import com.google.firebase.firestore.index.FirestoreIndexValueWriter;
import io.ktor.client.HttpClient;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.HttpRequestPipeline;
import io.ktor.util.pipeline.PipelineContext;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.da1;
import p000.ea1;
import p000.kh0;
import p000.pa4;
import p000.vz1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class RequestHook implements ClientHook<ea1> {
    public static final RequestHook INSTANCE = new RequestHook();

    /* JADX INFO: renamed from: io.ktor.client.plugins.api.RequestHook$install$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.client.plugins.api.RequestHook$install$1", m6770f = "KtorCallContexts.kt", m6771l = {FirestoreIndexValueWriter.INDEX_TYPE_VECTOR}, m6772m = "invokeSuspend")
    public static final class C18371 extends pa4 implements da1 {
        final /* synthetic */ ea1 $handler;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18371(ea1 ea1Var, Continuation<? super C18371> continuation) {
            super(3, continuation);
            this.$handler = ea1Var;
        }

        @Override // p000.da1
        public final Object invoke(PipelineContext<Object, HttpRequestBuilder> pipelineContext, Object obj, Continuation<? super Unit> continuation) {
            C18371 c18371 = new C18371(this.$handler, continuation);
            c18371.L$0 = pipelineContext;
            return c18371.invokeSuspend(Unit.INSTANCE);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                AbstractC2425a.m6890b(obj);
                PipelineContext pipelineContext = (PipelineContext) this.L$0;
                ea1 ea1Var = this.$handler;
                OnRequestContext onRequestContext = new OnRequestContext();
                Object context = pipelineContext.getContext();
                Object subject = pipelineContext.getSubject();
                this.label = 1;
                if (ea1Var.invoke(onRequestContext, context, subject, this) == coroutine_suspended) {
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

    private RequestHook() {
    }

    @Override // io.ktor.client.plugins.api.ClientHook
    public void install(HttpClient httpClient, ea1 ea1Var) {
        httpClient.getClass();
        ea1Var.getClass();
        httpClient.getRequestPipeline().intercept(HttpRequestPipeline.Phases.getState(), new C18371(ea1Var, null));
    }
}
