package io.ktor.client.plugins.observer;

import androidx.media3.extractor.p003ts.TsExtractor;
import io.ktor.client.plugins.api.ClientPluginBuilder;
import io.ktor.client.statement.HttpResponse;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.ba1;
import p000.da1;
import p000.kh0;
import p000.n91;
import p000.pa4;
import p000.qa0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@kh0(m6769c = "io.ktor.client.plugins.observer.ResponseObserverKt$ResponseObserver$2$1", m6770f = "ResponseObserver.kt", m6771l = {TsExtractor.TS_SYNC_BYTE, 80}, m6772m = "invokeSuspend")
public final class ResponseObserverKt$ResponseObserver$2$1 extends pa4 implements da1 {
    final /* synthetic */ n91 $filter;
    final /* synthetic */ ba1 $responseHandler;
    final /* synthetic */ ClientPluginBuilder<ResponseObserverConfig> $this_createClientPlugin;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    Object L$3;
    int label;

    /* JADX INFO: renamed from: io.ktor.client.plugins.observer.ResponseObserverKt$ResponseObserver$2$1$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.client.plugins.observer.ResponseObserverKt$ResponseObserver$2$1$1", m6770f = "ResponseObserver.kt", m6771l = {72, 76}, m6772m = "invokeSuspend")
    public static final class C18801 extends pa4 implements ba1 {
        final /* synthetic */ ba1 $responseHandler;
        final /* synthetic */ HttpResponse $sideResponse;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18801(HttpResponse httpResponse, ba1 ba1Var, Continuation<? super C18801> continuation) {
            super(2, continuation);
            this.$sideResponse = httpResponse;
            this.$responseHandler = ba1Var;
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C18801 c18801 = new C18801(this.$sideResponse, this.$responseHandler, continuation);
            c18801.L$0 = obj;
            return c18801;
        }

        @Override // p000.ba1
        public final Object invoke(qa0 qa0Var, Continuation<? super Unit> continuation) {
            return ((C18801) create(qa0Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:25:0x0061, code lost:
        
            if (r11 == r1) goto L26;
         */
        @Override // p000.AbstractC2620on
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                r10 = this;
                java.lang.Object r1 = p000.vz1.getCOROUTINE_SUSPENDED()
                int r0 = r10.label
                r2 = 0
                r3 = 2
                r4 = 1
                if (r0 == 0) goto L24
                if (r0 == r4) goto L19
                if (r0 != r3) goto L13
                kotlin.AbstractC2425a.m6890b(r11)     // Catch: java.lang.Throwable -> L73
                goto L64
            L13:
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                p000.C0522cg.m1953m(r10)
                return r2
            L19:
                java.lang.Object r0 = r10.L$0
                qa0 r0 = (p000.qa0) r0
                kotlin.AbstractC2425a.m6890b(r11)     // Catch: java.lang.Throwable -> L21
                goto L3a
            L21:
                r0 = move-exception
                r11 = r0
                goto L40
            L24:
                kotlin.AbstractC2425a.m6890b(r11)
                java.lang.Object r11 = r10.L$0
                qa0 r11 = (p000.qa0) r11
                ba1 r0 = r10.$responseHandler
                io.ktor.client.statement.HttpResponse r5 = r10.$sideResponse
                r10.L$0 = r11     // Catch: java.lang.Throwable -> L21
                r10.label = r4     // Catch: java.lang.Throwable -> L21
                java.lang.Object r11 = r0.invoke(r5, r10)     // Catch: java.lang.Throwable -> L21
                if (r11 != r1) goto L3a
                goto L63
            L3a:
                kotlin.Unit r11 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L21
                kotlin.Result.m12273constructorimpl(r11)     // Catch: java.lang.Throwable -> L21
                goto L48
            L40:
                kotlin.Result$Failure r0 = new kotlin.Result$Failure
                r0.<init>(r11)
                kotlin.Result.m12273constructorimpl(r0)
            L48:
                io.ktor.client.statement.HttpResponse r11 = r10.$sideResponse
                io.ktor.utils.io.ByteReadChannel r4 = r11.getRawContent()
                boolean r11 = r4.isClosedForRead()
                if (r11 != 0) goto L7d
                r10.L$0 = r2     // Catch: java.lang.Throwable -> L73
                r10.label = r3     // Catch: java.lang.Throwable -> L73
                r5 = 0
                r8 = 1
                r9 = 0
                r7 = r10
                java.lang.Object r11 = io.ktor.utils.p007io.ByteReadChannelOperationsKt.discard$default(r4, r5, r7, r8, r9)     // Catch: java.lang.Throwable -> L73
                if (r11 != r1) goto L64
            L63:
                return r1
            L64:
                java.lang.Number r11 = (java.lang.Number) r11     // Catch: java.lang.Throwable -> L73
                long r10 = r11.longValue()     // Catch: java.lang.Throwable -> L73
                java.lang.Long r0 = new java.lang.Long     // Catch: java.lang.Throwable -> L73
                r0.<init>(r10)     // Catch: java.lang.Throwable -> L73
                kotlin.Result.m12273constructorimpl(r0)     // Catch: java.lang.Throwable -> L73
                goto L7d
            L73:
                r0 = move-exception
                r10 = r0
                kotlin.Result$Failure r11 = new kotlin.Result$Failure
                r11.<init>(r10)
                kotlin.Result.m12273constructorimpl(r11)
            L7d:
                kotlin.Unit r10 = kotlin.Unit.INSTANCE
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.observer.ResponseObserverKt$ResponseObserver$2$1.C18801.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ResponseObserverKt$ResponseObserver$2$1(n91 n91Var, ClientPluginBuilder<ResponseObserverConfig> clientPluginBuilder, ba1 ba1Var, Continuation<? super ResponseObserverKt$ResponseObserver$2$1> continuation) {
        super(3, continuation);
        this.$filter = n91Var;
        this.$this_createClientPlugin = clientPluginBuilder;
        this.$responseHandler = ba1Var;
    }

    @Override // p000.da1
    public final Object invoke(AfterReceiveHook.Context context, HttpResponse httpResponse, Continuation<? super Unit> continuation) {
        ResponseObserverKt$ResponseObserver$2$1 responseObserverKt$ResponseObserver$2$1 = new ResponseObserverKt$ResponseObserver$2$1(this.$filter, this.$this_createClientPlugin, this.$responseHandler, continuation);
        responseObserverKt$ResponseObserver$2$1.L$0 = context;
        responseObserverKt$ResponseObserver$2$1.L$1 = httpResponse;
        return responseObserverKt$ResponseObserver$2$1.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x00b0, code lost:
    
        if (r6.proceedWith(r5, r10) == r0) goto L22;
     */
    @Override // p000.AbstractC2620on
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r0 = p000.vz1.getCOROUTINE_SUSPENDED()
            int r1 = r10.label
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L2e
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L14
            kotlin.AbstractC2425a.m6890b(r11)
            goto Lb3
        L14:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            p000.C0522cg.m1953m(r10)
            return r4
        L1a:
            java.lang.Object r1 = r10.L$3
            qa0 r1 = (p000.qa0) r1
            java.lang.Object r3 = r10.L$2
            io.ktor.client.statement.HttpResponse r3 = (io.ktor.client.statement.HttpResponse) r3
            java.lang.Object r5 = r10.L$1
            io.ktor.client.statement.HttpResponse r5 = (io.ktor.client.statement.HttpResponse) r5
            java.lang.Object r6 = r10.L$0
            io.ktor.client.plugins.observer.AfterReceiveHook$Context r6 = (io.ktor.client.plugins.observer.AfterReceiveHook.Context) r6
            kotlin.AbstractC2425a.m6890b(r11)
            goto L96
        L2e:
            kotlin.AbstractC2425a.m6890b(r11)
            java.lang.Object r11 = r10.L$0
            r6 = r11
            io.ktor.client.plugins.observer.AfterReceiveHook$Context r6 = (io.ktor.client.plugins.observer.AfterReceiveHook.Context) r6
            java.lang.Object r11 = r10.L$1
            io.ktor.client.statement.HttpResponse r11 = (io.ktor.client.statement.HttpResponse) r11
            n91 r1 = r10.$filter
            if (r1 == 0) goto L51
            io.ktor.client.call.HttpClientCall r5 = r11.getCall()
            java.lang.Object r1 = r1.invoke(r5)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 != 0) goto L51
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        L51:
            io.ktor.utils.io.ByteReadChannel r1 = r11.getRawContent()
            c93 r1 = io.ktor.util.ByteChannelsKt.split(r1, r11)
            java.lang.Object r5 = r1.f2126a
            io.ktor.utils.io.ByteReadChannel r5 = (io.ktor.utils.p007io.ByteReadChannel) r5
            java.lang.Object r1 = r1.f2127b
            io.ktor.utils.io.ByteReadChannel r1 = (io.ktor.utils.p007io.ByteReadChannel) r1
            io.ktor.client.call.HttpClientCall r7 = r11.getCall()
            io.ktor.client.call.HttpClientCall r1 = io.ktor.client.plugins.observer.DelegatedCallKt.wrapWithContent(r7, r1)
            io.ktor.client.statement.HttpResponse r1 = r1.getResponse()
            io.ktor.client.call.HttpClientCall r11 = r11.getCall()
            io.ktor.client.call.HttpClientCall r11 = io.ktor.client.plugins.observer.DelegatedCallKt.wrapWithContent(r11, r5)
            io.ktor.client.statement.HttpResponse r11 = r11.getResponse()
            io.ktor.client.plugins.api.ClientPluginBuilder<io.ktor.client.plugins.observer.ResponseObserverConfig> r5 = r10.$this_createClientPlugin
            io.ktor.client.HttpClient r5 = r5.getClient()
            r10.L$0 = r6
            r10.L$1 = r1
            r10.L$2 = r11
            r10.L$3 = r5
            r10.label = r3
            java.lang.Object r3 = io.ktor.client.plugins.observer.ResponseObserverContextJvmKt.getResponseObserverContext(r10)
            if (r3 != r0) goto L90
            goto Lb2
        L90:
            r9 = r3
            r3 = r11
            r11 = r9
            r9 = r5
            r5 = r1
            r1 = r9
        L96:
            fa0 r11 = (p000.fa0) r11
            io.ktor.client.plugins.observer.ResponseObserverKt$ResponseObserver$2$1$1 r7 = new io.ktor.client.plugins.observer.ResponseObserverKt$ResponseObserver$2$1$1
            ba1 r8 = r10.$responseHandler
            r7.<init>(r3, r8, r4)
            p000.ym4.m11704s(r1, r11, r7, r2)
            r10.L$0 = r4
            r10.L$1 = r4
            r10.L$2 = r4
            r10.L$3 = r4
            r10.label = r2
            java.lang.Object r10 = r6.proceedWith(r5, r10)
            if (r10 != r0) goto Lb3
        Lb2:
            return r0
        Lb3:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.observer.ResponseObserverKt$ResponseObserver$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
