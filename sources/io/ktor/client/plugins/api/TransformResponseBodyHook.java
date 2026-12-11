package io.ktor.client.plugins.api;

import io.ktor.client.HttpClient;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.statement.HttpResponseContainer;
import io.ktor.client.statement.HttpResponsePipeline;
import io.ktor.util.pipeline.PipelineContext;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.da1;
import p000.fa1;
import p000.kh0;
import p000.pa4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class TransformResponseBodyHook implements ClientHook<fa1> {
    public static final TransformResponseBodyHook INSTANCE = new TransformResponseBodyHook();

    /* JADX INFO: renamed from: io.ktor.client.plugins.api.TransformResponseBodyHook$install$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.client.plugins.api.TransformResponseBodyHook$install$1", m6770f = "KtorCallContexts.kt", m6771l = {113, 120}, m6772m = "invokeSuspend")
    public static final class C18431 extends pa4 implements da1 {
        final /* synthetic */ fa1 $handler;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18431(fa1 fa1Var, Continuation<? super C18431> continuation) {
            super(3, continuation);
            this.$handler = fa1Var;
        }

        @Override // p000.da1
        public final Object invoke(PipelineContext<HttpResponseContainer, HttpClientCall> pipelineContext, HttpResponseContainer httpResponseContainer, Continuation<? super Unit> continuation) {
            C18431 c18431 = new C18431(this.$handler, continuation);
            c18431.L$0 = pipelineContext;
            return c18431.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:29:0x00a6, code lost:
        
            if (r4.proceedWith(r11, r10) == r0) goto L30;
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
                if (r1 == 0) goto L27
                if (r1 == r4) goto L1a
                if (r1 != r3) goto L14
                kotlin.AbstractC2425a.m6890b(r12)
                goto La9
            L14:
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                p000.C0522cg.m1953m(r11)
                return r2
            L1a:
                java.lang.Object r1 = r11.L$1
                io.ktor.util.reflect.TypeInfo r1 = (io.ktor.util.reflect.TypeInfo) r1
                java.lang.Object r4 = r11.L$0
                io.ktor.util.pipeline.PipelineContext r4 = (io.ktor.util.pipeline.PipelineContext) r4
                kotlin.AbstractC2425a.m6890b(r12)
                r10 = r11
                goto L65
            L27:
                kotlin.AbstractC2425a.m6890b(r12)
                java.lang.Object r12 = r11.L$0
                io.ktor.util.pipeline.PipelineContext r12 = (io.ktor.util.pipeline.PipelineContext) r12
                java.lang.Object r1 = r12.getSubject()
                io.ktor.client.statement.HttpResponseContainer r1 = (io.ktor.client.statement.HttpResponseContainer) r1
                io.ktor.util.reflect.TypeInfo r9 = r1.component1()
                java.lang.Object r8 = r1.component2()
                boolean r1 = r8 instanceof io.ktor.utils.p007io.ByteReadChannel
                if (r1 != 0) goto L43
                kotlin.Unit r11 = kotlin.Unit.INSTANCE
                return r11
            L43:
                fa1 r5 = r11.$handler
                io.ktor.client.plugins.api.TransformResponseBodyContext r6 = new io.ktor.client.plugins.api.TransformResponseBodyContext
                r6.<init>()
                java.lang.Object r1 = r12.getContext()
                io.ktor.client.call.HttpClientCall r1 = (io.ktor.client.call.HttpClientCall) r1
                io.ktor.client.statement.HttpResponse r7 = r1.getResponse()
                r11.L$0 = r12
                r11.L$1 = r9
                r11.label = r4
                r10 = r11
                java.lang.Object r11 = r5.invoke(r6, r7, r8, r9, r10)
                if (r11 != r0) goto L62
                goto La8
            L62:
                r4 = r12
                r1 = r9
                r12 = r11
            L65:
                if (r12 != 0) goto L6a
                kotlin.Unit r11 = kotlin.Unit.INSTANCE
                return r11
            L6a:
                boolean r11 = r12 instanceof io.ktor.http.content.NullBody
                if (r11 != 0) goto L97
                d42 r11 = r1.getType()
                dz r11 = (p000.C1337dz) r11
                boolean r11 = r11.m3240g(r12)
                if (r11 == 0) goto L7b
                goto L97
            L7b:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r2 = "transformResponseBody returned "
                r0.<init>(r2)
                r0.append(r12)
                java.lang.String r12 = " but expected value of type "
                r0.append(r12)
                r0.append(r1)
                java.lang.String r12 = r0.toString()
                r11.<init>(r12)
                throw r11
            L97:
                io.ktor.client.statement.HttpResponseContainer r11 = new io.ktor.client.statement.HttpResponseContainer
                r11.<init>(r1, r12)
                r10.L$0 = r2
                r10.L$1 = r2
                r10.label = r3
                java.lang.Object r11 = r4.proceedWith(r11, r10)
                if (r11 != r0) goto La9
            La8:
                return r0
            La9:
                kotlin.Unit r11 = kotlin.Unit.INSTANCE
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.api.TransformResponseBodyHook.C18431.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    private TransformResponseBodyHook() {
    }

    @Override // io.ktor.client.plugins.api.ClientHook
    public void install(HttpClient httpClient, fa1 fa1Var) {
        httpClient.getClass();
        fa1Var.getClass();
        httpClient.getResponsePipeline().intercept(HttpResponsePipeline.Phases.getTransform(), new C18431(fa1Var, null));
    }
}
