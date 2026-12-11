package io.ktor.client.plugins.sse;

import io.ktor.client.HttpClient;
import io.ktor.client.plugins.api.ClientPlugin;
import io.ktor.client.plugins.api.ClientPluginBuilder;
import io.ktor.client.plugins.api.CreatePluginUtilsKt;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpResponseKt;
import io.ktor.client.statement.HttpResponsePipeline;
import io.ktor.http.ContentType;
import io.ktor.http.HttpMessagePropertiesKt;
import io.ktor.http.HttpStatusCode;
import io.ktor.util.AttributeKey;
import io.ktor.util.logging.KtorSimpleLoggerJvmKt;
import io.ktor.util.logging.LoggerJvmKt;
import io.ktor.util.reflect.TypeInfo;
import kotlin.Unit;
import p000.C1337dz;
import p000.fm3;
import p000.mm4;
import p000.nz1;
import p000.rd2;
import p000.yc2;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class SSEKt {
    private static final yc2 LOGGER = KtorSimpleLoggerJvmKt.KtorSimpleLogger("io.ktor.client.plugins.sse.SSE");
    private static final ClientPlugin<SSEConfig> SSE = CreatePluginUtilsKt.createClientPlugin("SSE", SSEKt$SSE$1.INSTANCE, new rd2(13));
    private static final AttributeKey<HttpClient> SSEClientForReconnectionAttr;
    private static final AttributeKey<Boolean> SSEReconnectionRequestAttr;

    static {
        mm4 mm4VarM3702b;
        C1337dz c1337dzM3701a = fm3.m3701a(HttpClient.class);
        mm4 mm4VarM3702b2 = null;
        try {
            mm4VarM3702b = fm3.m3702b(HttpClient.class);
        } catch (Throwable unused) {
            mm4VarM3702b = null;
        }
        SSEClientForReconnectionAttr = new AttributeKey<>("SSEClientForReconnection", new TypeInfo(c1337dzM3701a, mm4VarM3702b));
        C1337dz c1337dzM3701a2 = fm3.m3701a(Boolean.class);
        try {
            mm4VarM3702b2 = fm3.m3702b(Boolean.TYPE);
        } catch (Throwable unused2) {
        }
        SSEReconnectionRequestAttr = new AttributeKey<>("SSEReconnectionRequestAttr", new TypeInfo(c1337dzM3701a2, mm4VarM3702b2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SSE$lambda$0(ClientPluginBuilder clientPluginBuilder) {
        clientPluginBuilder.getClass();
        clientPluginBuilder.m5486on(AfterRender.INSTANCE, new SSEKt$SSE$2$1(clientPluginBuilder, ((SSEConfig) clientPluginBuilder.getPluginConfig()).m12210getReconnectionTimeUwyO8pc(), ((SSEConfig) clientPluginBuilder.getPluginConfig()).getShowCommentEvents$ktor_client_core(), ((SSEConfig) clientPluginBuilder.getPluginConfig()).getShowRetryEvents$ktor_client_core(), ((SSEConfig) clientPluginBuilder.getPluginConfig()).getMaxReconnectionAttempts(), null));
        clientPluginBuilder.getClient().getResponsePipeline().intercept(HttpResponsePipeline.Phases.getTransform(), new SSEKt$SSE$2$2(null));
        return Unit.INSTANCE;
    }

    public static final void checkResponse(HttpResponse httpResponse) {
        httpResponse.getClass();
        HttpStatusCode status = httpResponse.getStatus();
        ContentType contentType = HttpMessagePropertiesKt.contentType(httpResponse);
        HttpStatusCode.Companion companion = HttpStatusCode.Companion;
        if (nz1.m7903b(status, companion.getNoContent())) {
            yc2 yc2Var = LOGGER;
            if (LoggerJvmKt.isTraceEnabled(yc2Var)) {
                yc2Var.mo4279h("Receive status code NoContent for SSE request to " + HttpResponseKt.getRequest(httpResponse).getUrl());
                return;
            }
            return;
        }
        if (!nz1.m7903b(status, companion.getOK())) {
            throw new SSEClientException(httpResponse, null, "Expected status code " + companion.getOK().getValue() + " but was " + status.getValue(), 2, null);
        }
        ContentType contentTypeWithoutParameters = contentType != null ? contentType.withoutParameters() : null;
        ContentType.Text text = ContentType.Text.INSTANCE;
        if (nz1.m7903b(contentTypeWithoutParameters, text.getEventStream())) {
            return;
        }
        throw new SSEClientException(httpResponse, null, "Expected Content-Type " + text.getEventStream() + " but was " + contentType, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> T getAttributeValue(HttpRequestBuilder httpRequestBuilder, AttributeKey<T> attributeKey) {
        return (T) httpRequestBuilder.getAttributes().getOrNull(attributeKey);
    }

    public static final yc2 getLOGGER() {
        return LOGGER;
    }

    public static final ClientPlugin<SSEConfig> getSSE() {
        return SSE;
    }

    public static final AttributeKey<HttpClient> getSSEClientForReconnectionAttr() {
        return SSEClientForReconnectionAttr;
    }

    public static final AttributeKey<Boolean> getSSEReconnectionRequestAttr() {
        return SSEReconnectionRequestAttr;
    }

    public static /* synthetic */ void getSSE$annotations() {
    }
}
