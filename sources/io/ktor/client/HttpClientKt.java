package io.ktor.client;

import io.ktor.client.engine.HttpClientEngine;
import io.ktor.client.engine.HttpClientEngineConfig;
import io.ktor.client.engine.HttpClientEngineFactory;
import io.ktor.utils.p007io.KtorDsl;
import java.io.IOException;
import kotlin.Unit;
import p000.C2771s;
import p000.da0;
import p000.f12;
import p000.n91;
import p000.ui1;
import p000.xp0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class HttpClientKt {
    @KtorDsl
    public static final <T extends HttpClientEngineConfig> HttpClient HttpClient(HttpClientEngineFactory<? extends T> httpClientEngineFactory, n91 n91Var) {
        httpClientEngineFactory.getClass();
        n91Var.getClass();
        HttpClientConfig httpClientConfig = new HttpClientConfig();
        n91Var.invoke(httpClientConfig);
        HttpClientEngine httpClientEngineCreate = httpClientEngineFactory.create(httpClientConfig.getEngineConfig$ktor_client_core());
        HttpClient httpClient = new HttpClient(httpClientEngineCreate, httpClientConfig, true);
        da0 da0Var = httpClient.getCoroutineContext().get(xp0.f19105d);
        da0Var.getClass();
        ((f12) da0Var).invokeOnCompletion(new C2771s(httpClientEngineCreate, 13));
        return httpClient;
    }

    public static /* synthetic */ HttpClient HttpClient$default(HttpClientEngineFactory httpClientEngineFactory, n91 n91Var, int i, Object obj) {
        if ((i & 2) != 0) {
            n91Var = new ui1(6);
        }
        return HttpClient(httpClientEngineFactory, n91Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HttpClient$lambda$0(HttpClientConfig httpClientConfig) {
        httpClientConfig.getClass();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HttpClient$lambda$1(HttpClientEngine httpClientEngine, Throwable th) throws IOException {
        httpClientEngine.close();
        return Unit.INSTANCE;
    }

    @KtorDsl
    public static final HttpClient HttpClient(HttpClientEngine httpClientEngine, n91 n91Var) {
        httpClientEngine.getClass();
        n91Var.getClass();
        HttpClientConfig httpClientConfig = new HttpClientConfig();
        n91Var.invoke(httpClientConfig);
        return new HttpClient(httpClientEngine, httpClientConfig, false);
    }
}
