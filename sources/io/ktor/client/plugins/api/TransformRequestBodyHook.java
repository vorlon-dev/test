package io.ktor.client.plugins.api;

import io.ktor.client.HttpClient;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.HttpRequestPipeline;
import io.ktor.util.pipeline.PipelineContext;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.da1;
import p000.fa1;
import p000.kh0;
import p000.pa4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class TransformRequestBodyHook implements ClientHook<fa1> {
    public static final TransformRequestBodyHook INSTANCE = new TransformRequestBodyHook();

    /* JADX INFO: renamed from: io.ktor.client.plugins.api.TransformRequestBodyHook$install$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.client.plugins.api.TransformRequestBodyHook$install$1", m6770f = "KtorCallContexts.kt", m6771l = {87, 88}, m6772m = "invokeSuspend")
    public static final class C18421 extends pa4 implements da1 {
        final /* synthetic */ fa1 $handler;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18421(fa1 fa1Var, Continuation<? super C18421> continuation) {
            super(3, continuation);
            this.$handler = fa1Var;
        }

        @Override // p000.da1
        public final Object invoke(PipelineContext<Object, HttpRequestBuilder> pipelineContext, Object obj, Continuation<? super Unit> continuation) {
            C18421 c18421 = new C18421(this.$handler, continuation);
            c18421.L$0 = pipelineContext;
            return c18421.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x005b, code lost:
        
            if (r1.proceedWith(r12, r10) == r0) goto L17;
         */
        @Override // p000.AbstractC2620on
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                r11 = this;
                java.lang.Object r0 = p000.vz1.getCOROUTINE_SUSPENDED()
                int r1 = r11.label
                r2 = 0
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L22
                if (r1 == r4) goto L19
                if (r1 != r3) goto L13
                kotlin.AbstractC2425a.m6890b(r12)
                goto L5e
            L13:
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                p000.C0522cg.m1953m(r11)
                return r2
            L19:
                java.lang.Object r1 = r11.L$0
                io.ktor.util.pipeline.PipelineContext r1 = (io.ktor.util.pipeline.PipelineContext) r1
                kotlin.AbstractC2425a.m6890b(r12)
                r10 = r11
                goto L4f
            L22:
                kotlin.AbstractC2425a.m6890b(r12)
                java.lang.Object r12 = r11.L$0
                r1 = r12
                io.ktor.util.pipeline.PipelineContext r1 = (io.ktor.util.pipeline.PipelineContext) r1
                fa1 r5 = r11.$handler
                io.ktor.client.plugins.api.TransformRequestBodyContext r6 = new io.ktor.client.plugins.api.TransformRequestBodyContext
                r6.<init>()
                java.lang.Object r7 = r1.getContext()
                java.lang.Object r8 = r1.getSubject()
                java.lang.Object r12 = r1.getContext()
                io.ktor.client.request.HttpRequestBuilder r12 = (io.ktor.client.request.HttpRequestBuilder) r12
                io.ktor.util.reflect.TypeInfo r9 = r12.getBodyType()
                r11.L$0 = r1
                r11.label = r4
                r10 = r11
                java.lang.Object r12 = r5.invoke(r6, r7, r8, r9, r10)
                if (r12 != r0) goto L4f
                goto L5d
            L4f:
                io.ktor.http.content.OutgoingContent r12 = (io.ktor.http.content.OutgoingContent) r12
                if (r12 == 0) goto L5e
                r10.L$0 = r2
                r10.label = r3
                java.lang.Object r11 = r1.proceedWith(r12, r10)
                if (r11 != r0) goto L5e
            L5d:
                return r0
            L5e:
                kotlin.Unit r11 = kotlin.Unit.INSTANCE
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.api.TransformRequestBodyHook.C18421.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    private TransformRequestBodyHook() {
    }

    @Override // io.ktor.client.plugins.api.ClientHook
    public void install(HttpClient httpClient, fa1 fa1Var) {
        httpClient.getClass();
        fa1Var.getClass();
        httpClient.getRequestPipeline().intercept(HttpRequestPipeline.Phases.getTransform(), new C18421(fa1Var, null));
    }
}
