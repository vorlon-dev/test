package p000;

import io.ktor.client.HttpClientConfig;
import io.ktor.client.engine.HttpClientEngineConfig;
import io.ktor.client.engine.HttpClientEngineKt;
import io.ktor.client.engine.okhttp.OkHttpConfig;
import io.ktor.websocket.Frame;
import io.ktor.websocket.WebSocketDeflateExtension;
import java.util.List;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class aj1 implements n91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f385a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ n91 f386b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ n91 f387c;

    public /* synthetic */ aj1(n91 n91Var, n91 n91Var2, int i) {
        this.f385a = i;
        this.f386b = n91Var;
        this.f387c = n91Var2;
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        int i = this.f385a;
        n91 n91Var = this.f387c;
        n91 n91Var2 = this.f386b;
        switch (i) {
            case 0:
                return HttpClientConfig.install$lambda$3(n91Var2, n91Var, obj);
            case 1:
                return HttpClientConfig.engine$lambda$1(n91Var2, n91Var, (HttpClientEngineConfig) obj);
            case 2:
                return HttpClientEngineKt.C18111.create$lambda$0(n91Var2, n91Var, (HttpClientEngineConfig) obj);
            case 3:
                return OkHttpConfig.config$lambda$1(n91Var2, n91Var, (OkHttpClient.Builder) obj);
            case 4:
                return Boolean.valueOf(WebSocketDeflateExtension.Config.compressIf$lambda$3(n91Var2, n91Var, (Frame) obj));
            default:
                return WebSocketDeflateExtension.Config.configureProtocols$lambda$2(n91Var2, n91Var, (List) obj);
        }
    }
}
