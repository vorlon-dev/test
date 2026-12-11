package p000;

import io.ktor.client.HttpClient;
import io.ktor.client.HttpClientConfig;
import io.ktor.client.HttpClientJvmKt;
import io.ktor.client.HttpClientKt;
import io.ktor.client.engine.HttpClientEngineConfig;
import io.ktor.client.engine.HttpClientEngineFactory;
import io.ktor.client.plugins.HttpCallValidatorKt;
import io.ktor.client.plugins.HttpClientPlugin;
import io.ktor.client.plugins.HttpPlainTextKt;
import io.ktor.client.plugins.HttpRedirectKt;
import io.ktor.client.plugins.HttpRequestLifecycleKt;
import io.ktor.client.plugins.HttpRequestRetryKt;
import io.ktor.client.plugins.HttpTimeoutConfig;
import io.ktor.client.plugins.HttpTimeoutKt;
import io.ktor.client.plugins.api.ClientPluginBuilder;
import io.ktor.client.plugins.compression.ContentEncodingConfig;
import io.ktor.client.plugins.contentnegotiation.ContentNegotiationConfig;
import io.ktor.client.request.HttpRequestKt;
import io.ktor.http.HttpUrlEncodedKt;
import io.ktor.http.URLBuilder;
import io.ktor.serialization.kotlinx.json.JsonSupportKt;
import java.io.File;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlinx.serialization.json.AbstractC2427b;
import okhttp3.Cache;
import okhttp3.ConnectionPool;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.internal._UtilJvmKt;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.connection.ConnectionListener;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ui1 implements n91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f17035a;

    public /* synthetic */ ui1(cx1 cx1Var) {
        this.f17035a = 20;
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        int i = 19;
        boolean z = false;
        switch (this.f17035a) {
            case 0:
                return HttpCallValidatorKt.HttpCallValidator$lambda$2((ClientPluginBuilder) obj);
            case 1:
                return HttpClient.lambda$2$lambda$1((HttpClient) obj);
            case 2:
                return HttpClientConfig.install$lambda$2(obj);
            case 3:
                return HttpClientConfig.engineConfig$lambda$0((HttpClientEngineConfig) obj);
            case 4:
                return HttpClientEngineFactory.DefaultImpls.create$lambda$0((HttpClientEngineConfig) obj);
            case 5:
                return HttpClientJvmKt.HttpClient$lambda$0((HttpClientConfig) obj);
            case 6:
                return HttpClientKt.HttpClient$lambda$0((HttpClientConfig) obj);
            case 7:
                return HttpClientPlugin.DefaultImpls.prepare$lambda$0(obj);
            case 8:
                return HttpPlainTextKt.HttpPlainText$lambda$6((ClientPluginBuilder) obj);
            case 9:
                return HttpRedirectKt.HttpRedirect$lambda$2((ClientPluginBuilder) obj);
            case 10:
                return HttpRequestKt.invoke$lambda$2((URLBuilder) obj);
            case 11:
                return HttpRequestKt.url$lambda$1((URLBuilder) obj);
            case 12:
                return HttpRequestLifecycleKt.HttpRequestLifecycle$lambda$0((ClientPluginBuilder) obj);
            case 13:
                return HttpRequestRetryKt.HttpRequestRetry$lambda$1((ClientPluginBuilder) obj);
            case 14:
                return HttpTimeoutKt.HttpTimeout$lambda$1((ClientPluginBuilder) obj);
            case 15:
                return HttpUrlEncodedKt.formUrlEncodeTo$lambda$5((c93) obj);
            case 16:
                ContentNegotiationConfig contentNegotiationConfig = (ContentNegotiationConfig) obj;
                contentNegotiationConfig.getClass();
                JsonSupportKt.json$default(contentNegotiationConfig, AbstractC2606oe.m8072a(new ui1(i)), null, 2, null);
                return Unit.INSTANCE;
            case 17:
                ContentEncodingConfig contentEncodingConfig = (ContentEncodingConfig) obj;
                contentEncodingConfig.getClass();
                contentEncodingConfig.gzip(Float.valueOf(0.9f));
                contentEncodingConfig.deflate(Float.valueOf(0.8f));
                return Unit.INSTANCE;
            case 18:
                HttpTimeoutConfig httpTimeoutConfig = (HttpTimeoutConfig) obj;
                httpTimeoutConfig.getClass();
                httpTimeoutConfig.setRequestTimeoutMillis(60000L);
                httpTimeoutConfig.setConnectTimeoutMillis(30000L);
                httpTimeoutConfig.setSocketTimeoutMillis(60000L);
                return Unit.INSTANCE;
            case 19:
                i22 i22Var = (i22) obj;
                i22Var.getClass();
                i22Var.f6932c = true;
                i22Var.f6931b = false;
                i22Var.f6930a = true;
                return Unit.INSTANCE;
            case 20:
                OkHttpClient.Builder builder = (OkHttpClient.Builder) obj;
                builder.getClass();
                TimeUnit.MINUTES.getClass();
                TaskRunner taskRunner = TaskRunner.f12275A;
                ConnectionListener.Companion.getClass();
                builder.f12086b = new ConnectionPool(0, 0, 0, 0, 8160, taskRunner, null, false, false);
                TimeUnit timeUnit = TimeUnit.SECONDS;
                timeUnit.getClass();
                builder.f12109y = _UtilJvmKt.m8274b(30L, timeUnit);
                builder.f12110z = _UtilJvmKt.m8274b(60L, timeUnit);
                builder.f12080A = _UtilJvmKt.m8274b(60L, timeUnit);
                builder.m8231a(i10.m4763p0(Protocol.HTTP_2, Protocol.HTTP_1_1));
                builder.f12090f = true;
                builder.f12096l = new Cache(new File(System.getProperty("java.io.tmpdir"), "http_cache"));
                return Unit.INSTANCE;
            case 21:
                return Boolean.valueOf(((Character) obj).charValue() == '-');
            case 22:
                return Boolean.valueOf(((Character) obj).charValue() == '-');
            case 23:
                char cCharValue = ((Character) obj).charValue();
                return Boolean.valueOf(cCharValue == 'T' || cCharValue == 't');
            case 24:
                return Boolean.valueOf(((Character) obj).charValue() == ':');
            case 25:
                return Boolean.valueOf(((Character) obj).charValue() == ':');
            case 26:
                char cCharValue2 = ((Character) obj).charValue();
                if ('0' <= cCharValue2 && cCharValue2 < ':') {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 27:
                C1408ez c1408ez = (C1408ez) obj;
                c1408ez.getClass();
                C1408ez.m3484a(c1408ez, "JsonPrimitive", new w22(new cb1(18)));
                C1408ez.m3484a(c1408ez, "JsonNull", new w22(new cb1(i)));
                C1408ez.m3484a(c1408ez, "JsonLiteral", new w22(new cb1(20)));
                C1408ez.m3484a(c1408ez, "JsonObject", new w22(new cb1(21)));
                C1408ez.m3484a(c1408ez, "JsonArray", new w22(new cb1(22)));
                return Unit.INSTANCE;
            case 28:
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                String str = (String) entry.getKey();
                AbstractC2427b abstractC2427b = (AbstractC2427b) entry.getValue();
                StringBuilder sb = new StringBuilder();
                d74.m2920a(str, sb);
                sb.append(':');
                sb.append(abstractC2427b);
                return sb.toString();
            default:
                return JsonSupportKt.DefaultJson$lambda$0((i22) obj);
        }
    }

    public /* synthetic */ ui1(int i) {
        this.f17035a = i;
    }
}
