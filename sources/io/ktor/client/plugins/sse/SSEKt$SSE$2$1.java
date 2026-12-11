package io.ktor.client.plugins.sse;

import io.ktor.client.plugins.api.ClientPluginBuilder;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.HttpRequestKt;
import io.ktor.client.request.SSEClientResponseAdapter;
import io.ktor.http.ContentType;
import io.ktor.http.HttpMessagePropertiesKt;
import io.ktor.http.content.OutgoingContent;
import io.ktor.util.logging.LoggerJvmKt;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.ap0;
import p000.da1;
import p000.kh0;
import p000.nz1;
import p000.pa4;
import p000.vz1;
import p000.yc2;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@kh0(m6769c = "io.ktor.client.plugins.sse.SSEKt$SSE$2$1", m6770f = "SSE.kt", m6771l = {}, m6772m = "invokeSuspend")
public final class SSEKt$SSE$2$1 extends pa4 implements da1 {
    final /* synthetic */ int $maxReconnectionAttempts;
    final /* synthetic */ long $reconnectionTime;
    final /* synthetic */ boolean $showCommentEvents;
    final /* synthetic */ boolean $showRetryEvents;
    final /* synthetic */ ClientPluginBuilder<SSEConfig> $this_createClientPlugin;
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SSEKt$SSE$2$1(ClientPluginBuilder<SSEConfig> clientPluginBuilder, long j, boolean z, boolean z2, int i, Continuation<? super SSEKt$SSE$2$1> continuation) {
        super(3, continuation);
        this.$this_createClientPlugin = clientPluginBuilder;
        this.$reconnectionTime = j;
        this.$showCommentEvents = z;
        this.$showRetryEvents = z2;
        this.$maxReconnectionAttempts = i;
    }

    @Override // p000.da1
    public final Object invoke(HttpRequestBuilder httpRequestBuilder, OutgoingContent outgoingContent, Continuation<? super OutgoingContent> continuation) {
        SSEKt$SSE$2$1 sSEKt$SSE$2$1 = new SSEKt$SSE$2$1(this.$this_createClientPlugin, this.$reconnectionTime, this.$showCommentEvents, this.$showRetryEvents, this.$maxReconnectionAttempts, continuation);
        sSEKt$SSE$2$1.L$0 = httpRequestBuilder;
        sSEKt$SSE$2$1.L$1 = outgoingContent;
        return sSEKt$SSE$2$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        vz1.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC2425a.m6890b(obj);
        HttpRequestBuilder httpRequestBuilder = (HttpRequestBuilder) this.L$0;
        OutgoingContent outgoingContent = (OutgoingContent) this.L$1;
        if (!nz1.m7903b(SSEKt.getAttributeValue(httpRequestBuilder, BuildersKt.getSseRequestAttr()), Boolean.TRUE)) {
            return outgoingContent;
        }
        yc2 logger = SSEKt.getLOGGER();
        if (LoggerJvmKt.isTraceEnabled(logger)) {
            logger.mo4279h("Sending SSE request to " + httpRequestBuilder.getUrl());
        }
        httpRequestBuilder.setCapability(SSECapability.INSTANCE, Unit.INSTANCE);
        ap0 ap0Var = (ap0) SSEKt.getAttributeValue(httpRequestBuilder, BuildersKt.getReconnectionTimeAttr());
        Boolean bool = (Boolean) SSEKt.getAttributeValue(httpRequestBuilder, BuildersKt.getShowCommentEventsAttr());
        Boolean bool2 = (Boolean) SSEKt.getAttributeValue(httpRequestBuilder, BuildersKt.getShowRetryEventsAttr());
        httpRequestBuilder.getAttributes().put(HttpRequestKt.getResponseAdapterAttributeKey(), new SSEClientResponseAdapter());
        httpRequestBuilder.getAttributes().put(SSEKt.getSSEClientForReconnectionAttr(), this.$this_createClientPlugin.getClient());
        ContentType contentType = outgoingContent.getContentType();
        if (contentType != null) {
            HttpMessagePropertiesKt.contentType(httpRequestBuilder, contentType);
        }
        return new SSEClientContent(ap0Var != null ? ap0Var.f1043a : this.$reconnectionTime, bool != null ? bool.booleanValue() : this.$showCommentEvents, bool2 != null ? bool2.booleanValue() : this.$showRetryEvents, this.$maxReconnectionAttempts, getContext(), httpRequestBuilder, outgoingContent, null);
    }
}
