package io.ktor.client.plugins.compression;

import io.ktor.client.HttpClient;
import io.ktor.client.plugins.api.ClientHook;
import io.ktor.client.statement.HttpReceivePipeline;
import io.ktor.client.statement.HttpResponse;
import io.ktor.util.pipeline.PipelineContext;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.ba1;
import p000.da1;
import p000.kh0;
import p000.pa4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ReceiveStateHook implements ClientHook<ba1> {
    public static final ReceiveStateHook INSTANCE = new ReceiveStateHook();

    /* JADX INFO: renamed from: io.ktor.client.plugins.compression.ReceiveStateHook$install$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.client.plugins.compression.ReceiveStateHook$install$1", m6770f = "ContentEncoding.kt", m6771l = {232, 233}, m6772m = "invokeSuspend")
    public static final class C18661 extends pa4 implements da1 {
        final /* synthetic */ ba1 $handler;
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18661(ba1 ba1Var, Continuation<? super C18661> continuation) {
            super(3, continuation);
            this.$handler = ba1Var;
        }

        @Override // p000.da1
        public final Object invoke(PipelineContext<HttpResponse, Unit> pipelineContext, HttpResponse httpResponse, Continuation<? super Unit> continuation) {
            C18661 c18661 = new C18661(this.$handler, continuation);
            c18661.L$0 = pipelineContext;
            c18661.L$1 = httpResponse;
            return c18661.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0046, code lost:
        
            if (r1.proceedWith(r7, r6) == r0) goto L17;
         */
        @Override // p000.AbstractC2620on
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = p000.vz1.getCOROUTINE_SUSPENDED()
                int r1 = r6.label
                r2 = 0
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L21
                if (r1 == r4) goto L19
                if (r1 != r3) goto L13
                kotlin.AbstractC2425a.m6890b(r7)
                goto L49
            L13:
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                p000.C0522cg.m1953m(r6)
                return r2
            L19:
                java.lang.Object r1 = r6.L$0
                io.ktor.util.pipeline.PipelineContext r1 = (io.ktor.util.pipeline.PipelineContext) r1
                kotlin.AbstractC2425a.m6890b(r7)
                goto L3a
            L21:
                kotlin.AbstractC2425a.m6890b(r7)
                java.lang.Object r7 = r6.L$0
                r1 = r7
                io.ktor.util.pipeline.PipelineContext r1 = (io.ktor.util.pipeline.PipelineContext) r1
                java.lang.Object r7 = r6.L$1
                io.ktor.client.statement.HttpResponse r7 = (io.ktor.client.statement.HttpResponse) r7
                ba1 r5 = r6.$handler
                r6.L$0 = r1
                r6.label = r4
                java.lang.Object r7 = r5.invoke(r7, r6)
                if (r7 != r0) goto L3a
                goto L48
            L3a:
                io.ktor.client.statement.HttpResponse r7 = (io.ktor.client.statement.HttpResponse) r7
                if (r7 == 0) goto L49
                r6.L$0 = r2
                r6.label = r3
                java.lang.Object r6 = r1.proceedWith(r7, r6)
                if (r6 != r0) goto L49
            L48:
                return r0
            L49:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.compression.ReceiveStateHook.C18661.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    private ReceiveStateHook() {
    }

    @Override // io.ktor.client.plugins.api.ClientHook
    public void install(HttpClient httpClient, ba1 ba1Var) {
        httpClient.getClass();
        ba1Var.getClass();
        httpClient.getReceivePipeline().intercept(HttpReceivePipeline.Phases.getState(), new C18661(ba1Var, null));
    }
}
