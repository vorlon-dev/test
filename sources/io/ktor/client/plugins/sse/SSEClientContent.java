package io.ktor.client.plugins.sse;

import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.utils.CacheControl;
import io.ktor.http.ContentType;
import io.ktor.http.HeaderValueWithParametersKt;
import io.ktor.http.Headers;
import io.ktor.http.HeadersBuilder;
import io.ktor.http.HttpHeaders;
import io.ktor.http.content.OutgoingContent;
import io.ktor.utils.p007io.InternalAPI;
import p000.fa0;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@InternalAPI
public final class SSEClientContent extends OutgoingContent.ContentWrapper {
    private final fa0 callContext;
    private final Headers headers;
    private final HttpRequestBuilder initialRequest;
    private final int maxReconnectionAttempts;
    private final long reconnectionTime;
    private final boolean showCommentEvents;
    private final boolean showRetryEvents;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SSEClientContent(long j, boolean z, boolean z2, int i, fa0 fa0Var, HttpRequestBuilder httpRequestBuilder, OutgoingContent outgoingContent) {
        super(outgoingContent);
        fa0Var.getClass();
        httpRequestBuilder.getClass();
        outgoingContent.getClass();
        this.reconnectionTime = j;
        this.showCommentEvents = z;
        this.showRetryEvents = z2;
        this.maxReconnectionAttempts = i;
        this.callContext = fa0Var;
        this.initialRequest = httpRequestBuilder;
        HeadersBuilder headersBuilder = new HeadersBuilder(0, 1, null);
        headersBuilder.appendAll(outgoingContent.getHeaders());
        HttpHeaders httpHeaders = HttpHeaders.INSTANCE;
        HeaderValueWithParametersKt.append(headersBuilder, httpHeaders.getAccept(), ContentType.Text.INSTANCE.getEventStream());
        headersBuilder.append(httpHeaders.getCacheControl(), CacheControl.NO_STORE);
        this.headers = headersBuilder.build();
    }

    @Override // io.ktor.http.content.OutgoingContent.ContentWrapper
    public SSEClientContent copy(OutgoingContent outgoingContent) {
        outgoingContent.getClass();
        return new SSEClientContent(this.reconnectionTime, this.showCommentEvents, this.showRetryEvents, this.maxReconnectionAttempts, this.callContext, this.initialRequest, outgoingContent, null);
    }

    public final fa0 getCallContext() {
        return this.callContext;
    }

    @Override // io.ktor.http.content.OutgoingContent.ContentWrapper, io.ktor.http.content.OutgoingContent
    public Headers getHeaders() {
        return this.headers;
    }

    public final HttpRequestBuilder getInitialRequest() {
        return this.initialRequest;
    }

    public final int getMaxReconnectionAttempts() {
        return this.maxReconnectionAttempts;
    }

    /* JADX INFO: renamed from: getReconnectionTime-UwyO8pc, reason: not valid java name */
    public final long m12209getReconnectionTimeUwyO8pc() {
        return this.reconnectionTime;
    }

    public final boolean getShowCommentEvents() {
        return this.showCommentEvents;
    }

    public final boolean getShowRetryEvents() {
        return this.showRetryEvents;
    }

    public String toString() {
        return "SSEClientContent";
    }

    public /* synthetic */ SSEClientContent(long j, boolean z, boolean z2, int i, fa0 fa0Var, HttpRequestBuilder httpRequestBuilder, OutgoingContent outgoingContent, si0 si0Var) {
        this(j, z, z2, i, fa0Var, httpRequestBuilder, outgoingContent);
    }
}
