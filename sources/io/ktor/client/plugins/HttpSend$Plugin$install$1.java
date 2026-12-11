package io.ktor.client.plugins;

import io.ktor.client.HttpClient;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.util.pipeline.PipelineContext;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.da1;
import p000.kh0;
import p000.pa4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@kh0(m6769c = "io.ktor.client.plugins.HttpSend$Plugin$install$1", m6770f = "HttpSend.kt", m6771l = {98, 99}, m6772m = "invokeSuspend")
public final class HttpSend$Plugin$install$1 extends pa4 implements da1 {
    final /* synthetic */ HttpSend $plugin;
    final /* synthetic */ HttpClient $scope;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HttpSend$Plugin$install$1(HttpSend httpSend, HttpClient httpClient, Continuation<? super HttpSend$Plugin$install$1> continuation) {
        super(3, continuation);
        this.$plugin = httpSend;
        this.$scope = httpClient;
    }

    @Override // p000.da1
    public final Object invoke(PipelineContext<Object, HttpRequestBuilder> pipelineContext, Object obj, Continuation<? super Unit> continuation) {
        HttpSend$Plugin$install$1 httpSend$Plugin$install$1 = new HttpSend$Plugin$install$1(this.$plugin, this.$scope, continuation);
        httpSend$Plugin$install$1.L$0 = pipelineContext;
        httpSend$Plugin$install$1.L$1 = obj;
        return httpSend$Plugin$install$1.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0085, code lost:
    
        if (r1.proceedWith((io.ktor.client.call.HttpClientCall) r9, r8) == r0) goto L21;
     */
    @Override // p000.AbstractC2620on
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = p000.vz1.getCOROUTINE_SUSPENDED()
            int r1 = r8.label
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L22
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L14
            kotlin.AbstractC2425a.m6890b(r9)
            goto L88
        L14:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            p000.C0522cg.m1953m(r8)
            return r4
        L1a:
            java.lang.Object r1 = r8.L$0
            io.ktor.util.pipeline.PipelineContext r1 = (io.ktor.util.pipeline.PipelineContext) r1
            kotlin.AbstractC2425a.m6890b(r9)
            goto L7b
        L22:
            kotlin.AbstractC2425a.m6890b(r9)
            java.lang.Object r9 = r8.L$0
            r1 = r9
            io.ktor.util.pipeline.PipelineContext r1 = (io.ktor.util.pipeline.PipelineContext) r1
            java.lang.Object r9 = r8.L$1
            boolean r5 = r9 instanceof io.ktor.http.content.OutgoingContent
            if (r5 == 0) goto L8b
            java.lang.Object r5 = r1.getContext()
            io.ktor.client.request.HttpRequestBuilder r5 = (io.ktor.client.request.HttpRequestBuilder) r5
            r5.setBody(r9)
            r5.setBodyType(r4)
            io.ktor.client.plugins.HttpSend$DefaultSender r9 = new io.ktor.client.plugins.HttpSend$DefaultSender
            io.ktor.client.plugins.HttpSend r5 = r8.$plugin
            int r5 = io.ktor.client.plugins.HttpSend.access$getMaxSendCount$p(r5)
            io.ktor.client.HttpClient r6 = r8.$scope
            r9.<init>(r5, r6)
            io.ktor.client.plugins.HttpSend r5 = r8.$plugin
            java.util.List r5 = io.ktor.client.plugins.HttpSend.access$getInterceptors$p(r5)
            java.util.List r5 = p000.h10.m4376R0(r5)
            java.util.Iterator r5 = r5.iterator()
        L57:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L6a
            java.lang.Object r6 = r5.next()
            da1 r6 = (p000.da1) r6
            io.ktor.client.plugins.HttpSend$InterceptedSender r7 = new io.ktor.client.plugins.HttpSend$InterceptedSender
            r7.<init>(r6, r9)
            r9 = r7
            goto L57
        L6a:
            java.lang.Object r5 = r1.getContext()
            io.ktor.client.request.HttpRequestBuilder r5 = (io.ktor.client.request.HttpRequestBuilder) r5
            r8.L$0 = r1
            r8.label = r3
            java.lang.Object r9 = r9.execute(r5, r8)
            if (r9 != r0) goto L7b
            goto L87
        L7b:
            io.ktor.client.call.HttpClientCall r9 = (io.ktor.client.call.HttpClientCall) r9
            r8.L$0 = r4
            r8.label = r2
            java.lang.Object r8 = r1.proceedWith(r9, r8)
            if (r8 != r0) goto L88
        L87:
            return r0
        L88:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        L8b:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r0 = "\n|Fail to prepare request body for sending. \n|The body type is: "
            r8.<init>(r0)
            java.lang.Class r9 = r9.getClass()
            dz r9 = p000.fm3.m3701a(r9)
            r8.append(r9)
            java.lang.String r9 = ", with Content-Type: "
            r8.append(r9)
            java.lang.Object r9 = r1.getContext()
            io.ktor.http.HttpMessageBuilder r9 = (io.ktor.http.HttpMessageBuilder) r9
            io.ktor.http.ContentType r9 = io.ktor.http.HttpMessagePropertiesKt.contentType(r9)
            r8.append(r9)
            java.lang.String r9 = ".\n|\n|If you expect serialized body, please check that you have installed the corresponding plugin(like `ContentNegotiation`) and set `Content-Type` header."
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            java.lang.String r8 = p000.p74.m8761E0(r8)
            p000.xh2.m11305k(r8)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.HttpSend$Plugin$install$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
