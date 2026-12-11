package io.ktor.client.plugins.compression;

import io.ktor.client.HttpClient;
import io.ktor.client.plugins.api.ClientHook;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.HttpRequestPipeline;
import io.ktor.util.pipeline.InvalidPhaseException;
import io.ktor.util.pipeline.PipelineContext;
import io.ktor.util.pipeline.PipelinePhase;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.da1;
import p000.kh0;
import p000.pa4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class AfterRenderHook implements ClientHook<da1> {
    public static final AfterRenderHook INSTANCE = new AfterRenderHook();
    private static final PipelinePhase afterRenderPhase = new PipelinePhase("AfterRender");

    /* JADX INFO: renamed from: io.ktor.client.plugins.compression.AfterRenderHook$install$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.client.plugins.compression.AfterRenderHook$install$1", m6770f = "ContentEncoding.kt", m6771l = {219, 220}, m6772m = "invokeSuspend")
    public static final class C18641 extends pa4 implements da1 {
        final /* synthetic */ da1 $handler;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18641(da1 da1Var, Continuation<? super C18641> continuation) {
            super(3, continuation);
            this.$handler = da1Var;
        }

        @Override // p000.da1
        public final Object invoke(PipelineContext<Object, HttpRequestBuilder> pipelineContext, Object obj, Continuation<? super Unit> continuation) {
            C18641 c18641 = new C18641(this.$handler, continuation);
            c18641.L$0 = pipelineContext;
            return c18641.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x004f, code lost:
        
            if (r1.proceedWith(r8, r7) == r0) goto L17;
         */
        @Override // p000.AbstractC2620on
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = p000.vz1.getCOROUTINE_SUSPENDED()
                int r1 = r7.label
                r2 = 0
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L21
                if (r1 == r4) goto L19
                if (r1 != r3) goto L13
                kotlin.AbstractC2425a.m6890b(r8)
                goto L52
            L13:
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                p000.C0522cg.m1953m(r7)
                return r2
            L19:
                java.lang.Object r1 = r7.L$0
                io.ktor.util.pipeline.PipelineContext r1 = (io.ktor.util.pipeline.PipelineContext) r1
                kotlin.AbstractC2425a.m6890b(r8)
                goto L43
            L21:
                kotlin.AbstractC2425a.m6890b(r8)
                java.lang.Object r8 = r7.L$0
                r1 = r8
                io.ktor.util.pipeline.PipelineContext r1 = (io.ktor.util.pipeline.PipelineContext) r1
                da1 r8 = r7.$handler
                java.lang.Object r5 = r1.getContext()
                java.lang.Object r6 = r1.getSubject()
                r6.getClass()
                io.ktor.http.content.OutgoingContent r6 = (io.ktor.http.content.OutgoingContent) r6
                r7.L$0 = r1
                r7.label = r4
                java.lang.Object r8 = r8.invoke(r5, r6, r7)
                if (r8 != r0) goto L43
                goto L51
            L43:
                io.ktor.http.content.OutgoingContent r8 = (io.ktor.http.content.OutgoingContent) r8
                if (r8 == 0) goto L52
                r7.L$0 = r2
                r7.label = r3
                java.lang.Object r7 = r1.proceedWith(r8, r7)
                if (r7 != r0) goto L52
            L51:
                return r0
            L52:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.compression.AfterRenderHook.C18641.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    private AfterRenderHook() {
    }

    public final PipelinePhase getAfterRenderPhase() {
        return afterRenderPhase;
    }

    @Override // io.ktor.client.plugins.api.ClientHook
    public void install(HttpClient httpClient, da1 da1Var) throws InvalidPhaseException {
        httpClient.getClass();
        da1Var.getClass();
        HttpRequestPipeline requestPipeline = httpClient.getRequestPipeline();
        PipelinePhase render = HttpRequestPipeline.Phases.getRender();
        PipelinePhase pipelinePhase = afterRenderPhase;
        requestPipeline.insertPhaseAfter(render, pipelinePhase);
        httpClient.getRequestPipeline().intercept(pipelinePhase, new C18641(da1Var, null));
    }
}
