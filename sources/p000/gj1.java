package p000;

import io.ktor.client.plugins.HttpRequestRetryConfig;
import io.ktor.client.plugins.HttpRetryShouldRetryContext;
import io.ktor.client.request.HttpRequest;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.statement.HttpResponse;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class gj1 implements da1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5947a;

    public /* synthetic */ gj1(int i) {
        this.f5947a = i;
    }

    @Override // p000.da1
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zNoRetry$lambda$1;
        HttpRetryShouldRetryContext httpRetryShouldRetryContext = (HttpRetryShouldRetryContext) obj;
        switch (this.f5947a) {
            case 0:
                zNoRetry$lambda$1 = HttpRequestRetryConfig.noRetry$lambda$1(httpRetryShouldRetryContext, (HttpRequest) obj2, (HttpResponse) obj3);
                break;
            case 1:
                zNoRetry$lambda$1 = HttpRequestRetryConfig.noRetry$lambda$2(httpRetryShouldRetryContext, (HttpRequestBuilder) obj2, (Throwable) obj3);
                break;
            default:
                zNoRetry$lambda$1 = HttpRequestRetryConfig.retryOnServerErrors$lambda$5(httpRetryShouldRetryContext, (HttpRequest) obj2, (HttpResponse) obj3);
                break;
        }
        return Boolean.valueOf(zNoRetry$lambda$1);
    }
}
