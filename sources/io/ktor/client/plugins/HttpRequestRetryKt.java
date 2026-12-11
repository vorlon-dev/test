package io.ktor.client.plugins;

import io.ktor.client.call.HttpClientCall;
import io.ktor.client.network.sockets.ConnectTimeoutException;
import io.ktor.client.plugins.api.ClientPlugin;
import io.ktor.client.plugins.api.ClientPluginBuilder;
import io.ktor.client.plugins.api.CreatePluginUtilsKt;
import io.ktor.client.plugins.api.Send;
import io.ktor.client.request.HttpRequest;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.utils.ExceptionUtilsJvmKt;
import io.ktor.events.EventDefinition;
import io.ktor.util.AttributeKey;
import io.ktor.util.logging.KtorSimpleLoggerJvmKt;
import io.ktor.util.reflect.TypeInfo;
import io.ktor.utils.p007io.ByteReadChannel;
import java.net.SocketTimeoutException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.C1337dz;
import p000.C2771s;
import p000.ba1;
import p000.da1;
import p000.f12;
import p000.f40;
import p000.fm3;
import p000.h12;
import p000.i40;
import p000.mm4;
import p000.n91;
import p000.t42;
import p000.ui1;
import p000.v42;
import p000.yc2;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class HttpRequestRetryKt {
    private static final ClientPlugin<HttpRequestRetryConfig> HttpRequestRetry;
    private static final EventDefinition<HttpRetryEventData> HttpRequestRetryEvent;
    private static final yc2 LOGGER;
    private static final AttributeKey<Integer> MaxRetriesPerRequestAttributeKey;
    private static final AttributeKey<ba1> ModifyRequestPerRequestAttributeKey;
    private static final AttributeKey<ba1> RetryDelayPerRequestAttributeKey;
    private static final AttributeKey<da1> ShouldRetryOnExceptionPerRequestAttributeKey;
    private static final AttributeKey<da1> ShouldRetryPerRequestAttributeKey;

    static {
        mm4 mm4VarM3702b;
        mm4 mm4VarM3704d;
        mm4 mm4VarM3704d2;
        mm4 mm4VarM3704d3;
        Class cls = Boolean.TYPE;
        Class cls2 = Integer.TYPE;
        LOGGER = KtorSimpleLoggerJvmKt.KtorSimpleLogger("io.ktor.client.plugins.HttpRequestRetry");
        HttpRequestRetryEvent = new EventDefinition<>();
        HttpRequestRetry = CreatePluginUtilsKt.createClientPlugin("RetryFeature", HttpRequestRetryKt$HttpRequestRetry$1.INSTANCE, new ui1(13));
        C1337dz c1337dzM3701a = fm3.m3701a(Integer.class);
        mm4 mm4VarM3704d4 = null;
        try {
            mm4VarM3702b = fm3.m3702b(cls2);
        } catch (Throwable unused) {
            mm4VarM3702b = null;
        }
        MaxRetriesPerRequestAttributeKey = new AttributeKey<>("MaxRetriesPerRequestAttributeKey", new TypeInfo(c1337dzM3701a, mm4VarM3702b));
        C1337dz c1337dzM3701a2 = fm3.m3701a(da1.class);
        try {
            t42 t42Var = v42.Companion;
            mm4 mm4VarM3702b2 = fm3.m3702b(HttpRetryShouldRetryContext.class);
            t42Var.getClass();
            mm4VarM3704d = fm3.m3704d(da1.class, t42.m9939a(mm4VarM3702b2), t42.m9939a(fm3.m3702b(HttpRequest.class)), t42.m9939a(fm3.m3702b(HttpResponse.class)), t42.m9939a(fm3.m3702b(cls)));
        } catch (Throwable unused2) {
            mm4VarM3704d = null;
        }
        ShouldRetryPerRequestAttributeKey = new AttributeKey<>("ShouldRetryPerRequestAttributeKey", new TypeInfo(c1337dzM3701a2, mm4VarM3704d));
        C1337dz c1337dzM3701a3 = fm3.m3701a(da1.class);
        try {
            t42 t42Var2 = v42.Companion;
            mm4 mm4VarM3702b3 = fm3.m3702b(HttpRetryShouldRetryContext.class);
            t42Var2.getClass();
            mm4VarM3704d2 = fm3.m3704d(da1.class, t42.m9939a(mm4VarM3702b3), t42.m9939a(fm3.m3702b(HttpRequestBuilder.class)), t42.m9939a(fm3.m3702b(Throwable.class)), t42.m9939a(fm3.m3702b(cls)));
        } catch (Throwable unused3) {
            mm4VarM3704d2 = null;
        }
        ShouldRetryOnExceptionPerRequestAttributeKey = new AttributeKey<>("ShouldRetryOnExceptionPerRequestAttributeKey", new TypeInfo(c1337dzM3701a3, mm4VarM3704d2));
        C1337dz c1337dzM3701a4 = fm3.m3701a(ba1.class);
        try {
            t42 t42Var3 = v42.Companion;
            mm4 mm4VarM3702b4 = fm3.m3702b(HttpRetryModifyRequestContext.class);
            t42Var3.getClass();
            mm4VarM3704d3 = fm3.m3704d(ba1.class, t42.m9939a(mm4VarM3702b4), t42.m9939a(fm3.m3702b(HttpRequestBuilder.class)), t42.m9939a(fm3.m3702b(Unit.class)));
        } catch (Throwable unused4) {
            mm4VarM3704d3 = null;
        }
        ModifyRequestPerRequestAttributeKey = new AttributeKey<>("ModifyRequestPerRequestAttributeKey", new TypeInfo(c1337dzM3701a4, mm4VarM3704d3));
        C1337dz c1337dzM3701a5 = fm3.m3701a(ba1.class);
        try {
            t42 t42Var4 = v42.Companion;
            mm4 mm4VarM3702b5 = fm3.m3702b(HttpRetryDelayContext.class);
            t42Var4.getClass();
            mm4VarM3704d4 = fm3.m3704d(ba1.class, t42.m9939a(mm4VarM3702b5), t42.m9939a(fm3.m3702b(cls2)), t42.m9939a(fm3.m3702b(Long.TYPE)));
        } catch (Throwable unused5) {
        }
        RetryDelayPerRequestAttributeKey = new AttributeKey<>("RetryDelayPerRequestAttributeKey", new TypeInfo(c1337dzM3701a5, mm4VarM3704d4));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HttpRequestRetry$lambda$1(ClientPluginBuilder clientPluginBuilder) {
        clientPluginBuilder.getClass();
        da1 shouldRetry$ktor_client_core = ((HttpRequestRetryConfig) clientPluginBuilder.getPluginConfig()).getShouldRetry$ktor_client_core();
        da1 shouldRetryOnException$ktor_client_core = ((HttpRequestRetryConfig) clientPluginBuilder.getPluginConfig()).getShouldRetryOnException$ktor_client_core();
        ba1 delayMillis$ktor_client_core = ((HttpRequestRetryConfig) clientPluginBuilder.getPluginConfig()).getDelayMillis$ktor_client_core();
        ba1 delay$ktor_client_core = ((HttpRequestRetryConfig) clientPluginBuilder.getPluginConfig()).getDelay$ktor_client_core();
        clientPluginBuilder.m5486on(Send.INSTANCE, new HttpRequestRetryKt$HttpRequestRetry$2$1(shouldRetry$ktor_client_core, shouldRetryOnException$ktor_client_core, ((HttpRequestRetryConfig) clientPluginBuilder.getPluginConfig()).getMaxRetries(), delayMillis$ktor_client_core, ((HttpRequestRetryConfig) clientPluginBuilder.getPluginConfig()).getModifyRequest(), clientPluginBuilder, delay$ktor_client_core, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HttpRequestBuilder HttpRequestRetry$lambda$1$prepareRequest(HttpRequestBuilder httpRequestBuilder) {
        HttpRequestBuilder httpRequestBuilderTakeFrom = new HttpRequestBuilder().takeFrom(httpRequestBuilder);
        httpRequestBuilder.getExecutionContext().invokeOnCompletion(new C2771s(httpRequestBuilderTakeFrom, 16));
        return httpRequestBuilderTakeFrom;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HttpRequestRetry$lambda$1$prepareRequest$lambda$0(HttpRequestBuilder httpRequestBuilder, Throwable th) {
        f12 executionContext = httpRequestBuilder.getExecutionContext();
        executionContext.getClass();
        f40 f40Var = (f40) executionContext;
        if (th == null) {
            ((h12) f40Var).m4397O();
        } else {
            ((h12) f40Var).m1801z(new i40(th, false));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean HttpRequestRetry$lambda$1$shouldRetry(int i, int i2, da1 da1Var, HttpClientCall httpClientCall) {
        return i < i2 && ((Boolean) da1Var.invoke(new HttpRetryShouldRetryContext(i + 1), httpClientCall.getRequest(), httpClientCall.getResponse())).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean HttpRequestRetry$lambda$1$shouldRetryOnException(int i, int i2, da1 da1Var, HttpRequestBuilder httpRequestBuilder, Throwable th) {
        return i < i2 && ((Boolean) da1Var.invoke(new HttpRetryShouldRetryContext(i + 1), httpRequestBuilder, th)).booleanValue();
    }

    public static final ClientPlugin<HttpRequestRetryConfig> getHttpRequestRetry() {
        return HttpRequestRetry;
    }

    public static final EventDefinition<HttpRetryEventData> getHttpRequestRetryEvent() {
        return HttpRequestRetryEvent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isTimeoutException(Throwable th) {
        Throwable thUnwrapCancellationException = ExceptionUtilsJvmKt.unwrapCancellationException(th);
        return (thUnwrapCancellationException instanceof HttpRequestTimeoutException) || (thUnwrapCancellationException instanceof ConnectTimeoutException) || (thUnwrapCancellationException instanceof SocketTimeoutException);
    }

    public static final void retry(HttpRequestBuilder httpRequestBuilder, n91 n91Var) {
        httpRequestBuilder.getClass();
        n91Var.getClass();
        HttpRequestRetryConfig httpRequestRetryConfig = new HttpRequestRetryConfig();
        n91Var.invoke(httpRequestRetryConfig);
        httpRequestBuilder.getAttributes().put(ShouldRetryPerRequestAttributeKey, httpRequestRetryConfig.getShouldRetry$ktor_client_core());
        httpRequestBuilder.getAttributes().put(ShouldRetryOnExceptionPerRequestAttributeKey, httpRequestRetryConfig.getShouldRetryOnException$ktor_client_core());
        httpRequestBuilder.getAttributes().put(RetryDelayPerRequestAttributeKey, httpRequestRetryConfig.getDelayMillis$ktor_client_core());
        httpRequestBuilder.getAttributes().put(MaxRetriesPerRequestAttributeKey, Integer.valueOf(httpRequestRetryConfig.getMaxRetries()));
        httpRequestBuilder.getAttributes().put(ModifyRequestPerRequestAttributeKey, httpRequestRetryConfig.getModifyRequest());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object throwOnInvalidResponseBody(HttpResponse httpResponse, Continuation<? super Boolean> continuation) {
        return DoubleReceivePluginKt.isSaved(httpResponse) ? ByteReadChannel.DefaultImpls.awaitContent$default(httpResponse.getRawContent(), 0, continuation, 1, null) : Boolean.FALSE;
    }

    public static /* synthetic */ void getHttpRequestRetry$annotations() {
    }
}
