package io.ktor.client.plugins;

import io.ktor.client.HttpClientConfig;
import io.ktor.util.logging.KtorSimpleLoggerJvmKt;
import kotlin.Unit;
import p000.C2381jt;
import p000.n91;
import p000.yc2;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class DefaultRequestKt {
    private static final yc2 LOGGER = KtorSimpleLoggerJvmKt.KtorSimpleLogger("io.ktor.client.plugins.DefaultRequest");

    public static final void defaultRequest(HttpClientConfig<?> httpClientConfig, n91 n91Var) {
        httpClientConfig.getClass();
        n91Var.getClass();
        httpClientConfig.install(DefaultRequest.Plugin, new C2381jt(4, n91Var));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit defaultRequest$lambda$0(n91 n91Var, DefaultRequest.DefaultRequestBuilder defaultRequestBuilder) {
        defaultRequestBuilder.getClass();
        n91Var.invoke(defaultRequestBuilder);
        return Unit.INSTANCE;
    }
}
