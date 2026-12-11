package io.ktor.client.plugins;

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

    /* JADX INFO: renamed from: io.ktor.client.plugins.AfterRenderHook$install$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.client.plugins.AfterRenderHook$install$1", m6770f = "BodyProgress.kt", m6771l = {65, 66}, m6772m = "invokeSuspend")
    public static final class C18231 extends pa4 implements da1 {
        final /* synthetic */ da1 $handler;
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18231(da1 da1Var, Continuation<? super C18231> continuation) {
            super(3, continuation);
            this.$handler = da1Var;
        }

        @Override // p000.da1
        public final Object invoke(PipelineContext<Object, HttpRequestBuilder> pipelineContext, Object obj, Continuation<? super Unit> continuation) {
            C18231 c18231 = new C18231(this.$handler, continuation);
            c18231.L$0 = pipelineContext;
            c18231.L$1 = obj;
            return c18231.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x0052, code lost:
        
            if (r1.proceedWith(r8, r7) == r0) goto L23;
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
                goto L55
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
                java.lang.Object r8 = r7.L$1
                boolean r5 = r8 instanceof io.ktor.http.content.OutgoingContent
                if (r5 != 0) goto L32
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            L32:
                da1 r5 = r7.$handler
                java.lang.Object r6 = r1.getContext()
                r7.L$0 = r1
                r7.label = r4
                java.lang.Object r8 = r5.invoke(r6, r8, r7)
                if (r8 != r0) goto L43
                goto L54
            L43:
                io.ktor.http.content.OutgoingContent r8 = (io.ktor.http.content.OutgoingContent) r8
                if (r8 != 0) goto L4a
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            L4a:
                r7.L$0 = r2
                r7.label = r3
                java.lang.Object r7 = r1.proceedWith(r8, r7)
                if (r7 != r0) goto L55
            L54:
                return r0
            L55:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.AfterRenderHook.C18231.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    private AfterRenderHook() {
    }

    @Override // io.ktor.client.plugins.api.ClientHook
    public void install(HttpClient httpClient, da1 da1Var) throws InvalidPhaseException {
        httpClient.getClass();
        da1Var.getClass();
        PipelinePhase pipelinePhase = new PipelinePhase("ObservableContent");
        httpClient.getRequestPipeline().insertPhaseAfter(HttpRequestPipeline.Phases.getRender(), pipelinePhase);
        httpClient.getRequestPipeline().intercept(pipelinePhase, new C18231(da1Var, null));
    }
}
