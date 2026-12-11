package p000;

import io.ktor.client.engine.okhttp.OkHttpConfig;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class l23 implements n91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f9620a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Interceptor f9621b;

    public /* synthetic */ l23(Interceptor interceptor, int i) {
        this.f9620a = i;
        this.f9621b = interceptor;
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        int i = this.f9620a;
        Interceptor interceptor = this.f9621b;
        OkHttpClient.Builder builder = (OkHttpClient.Builder) obj;
        switch (i) {
            case 0:
                return OkHttpConfig.addNetworkInterceptor$lambda$3(interceptor, builder);
            default:
                return OkHttpConfig.addInterceptor$lambda$2(interceptor, builder);
        }
    }
}
