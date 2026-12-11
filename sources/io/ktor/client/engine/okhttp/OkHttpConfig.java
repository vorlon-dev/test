package io.ktor.client.engine.okhttp;

import io.ktor.client.engine.HttpClientEngineConfig;
import kotlin.Unit;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.WebSocket;
import p000.aj1;
import p000.l23;
import p000.n91;
import p000.rd2;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class OkHttpConfig extends HttpClientEngineConfig {
    private OkHttpClient preconfigured;
    private WebSocket.Factory webSocketFactory;
    private n91 config = new rd2(7);
    private int clientCacheSize = 10;

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addInterceptor$lambda$2(Interceptor interceptor, OkHttpClient.Builder builder) {
        builder.getClass();
        interceptor.getClass();
        builder.f12087c.add(interceptor);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addNetworkInterceptor$lambda$3(Interceptor interceptor, OkHttpClient.Builder builder) {
        builder.getClass();
        interceptor.getClass();
        builder.f12088d.add(interceptor);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit config$lambda$0(OkHttpClient.Builder builder) {
        builder.getClass();
        builder.f12093i = false;
        builder.f12094j = false;
        builder.f12090f = true;
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit config$lambda$1(n91 n91Var, n91 n91Var2, OkHttpClient.Builder builder) {
        builder.getClass();
        n91Var.invoke(builder);
        n91Var2.invoke(builder);
        return Unit.INSTANCE;
    }

    public final void addInterceptor(Interceptor interceptor) {
        interceptor.getClass();
        config(new l23(interceptor, 1));
    }

    public final void addNetworkInterceptor(Interceptor interceptor) {
        interceptor.getClass();
        config(new l23(interceptor, 0));
    }

    public final void config(n91 n91Var) {
        n91Var.getClass();
        this.config = new aj1(this.config, n91Var, 3);
    }

    public final int getClientCacheSize() {
        return this.clientCacheSize;
    }

    public final n91 getConfig$ktor_client_okhttp() {
        return this.config;
    }

    public final OkHttpClient getPreconfigured() {
        return this.preconfigured;
    }

    public final WebSocket.Factory getWebSocketFactory() {
        return this.webSocketFactory;
    }

    public final void setClientCacheSize(int i) {
        this.clientCacheSize = i;
    }

    public final void setConfig$ktor_client_okhttp(n91 n91Var) {
        n91Var.getClass();
        this.config = n91Var;
    }

    public final void setPreconfigured(OkHttpClient okHttpClient) {
        this.preconfigured = okHttpClient;
    }

    public final void setWebSocketFactory(WebSocket.Factory factory) {
        this.webSocketFactory = factory;
    }
}
