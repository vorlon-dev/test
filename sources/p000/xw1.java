package p000;

import androidx.media3.exoplayer.rtsp.RtspHeaders;
import io.ktor.client.HttpClientConfig;
import io.ktor.client.engine.okhttp.OkHttpConfig;
import io.ktor.client.plugins.DefaultRequest;
import io.ktor.client.plugins.DefaultRequestKt;
import io.ktor.client.plugins.HttpTimeoutKt;
import io.ktor.client.plugins.compression.ContentEncodingKt;
import io.ktor.client.plugins.contentnegotiation.ContentNegotiationKt;
import io.ktor.client.request.UtilsKt;
import io.ktor.client.utils.CacheControl;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class xw1 implements n91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19242a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ cx1 f19243b;

    public /* synthetic */ xw1(cx1 cx1Var, int i) {
        this.f19242a = i;
        this.f19243b = cx1Var;
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        int i = this.f19242a;
        cx1 cx1Var = this.f19243b;
        switch (i) {
            case 0:
                HttpClientConfig httpClientConfig = (HttpClientConfig) obj;
                httpClientConfig.getClass();
                httpClientConfig.setExpectSuccess(true);
                httpClientConfig.install(ContentNegotiationKt.getContentNegotiation(), new ui1(16));
                httpClientConfig.install(ContentEncodingKt.getContentEncoding(), new ui1(17));
                httpClientConfig.engine(new xw1(cx1Var, 1));
                httpClientConfig.install(HttpTimeoutKt.getHttpTimeout(), new ui1(18));
                DefaultRequestKt.defaultRequest(httpClientConfig, new xw1(cx1Var, 2));
                break;
            case 1:
                OkHttpConfig okHttpConfig = (OkHttpConfig) obj;
                okHttpConfig.getClass();
                okHttpConfig.config(new ui1(cx1Var));
                break;
            default:
                DefaultRequest.DefaultRequestBuilder defaultRequestBuilder = (DefaultRequest.DefaultRequestBuilder) obj;
                defaultRequestBuilder.getClass();
                defaultRequestBuilder.url("https://music.youtube.com/youtubei/v1/");
                UtilsKt.header(defaultRequestBuilder, RtspHeaders.ACCEPT, "application/json");
                x05 x05Var = cx1Var.f3306b;
                UtilsKt.header(defaultRequestBuilder, "Accept-Language", x05Var.f18645b + "," + x05Var.f18644a + ";q=0.9,en;q=0.8");
                UtilsKt.header(defaultRequestBuilder, RtspHeaders.CACHE_CONTROL, CacheControl.NO_CACHE);
                break;
        }
        return Unit.INSTANCE;
    }
}
