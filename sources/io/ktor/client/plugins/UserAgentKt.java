package io.ktor.client.plugins;

import io.ktor.client.HttpClientConfig;
import io.ktor.client.plugins.api.ClientPlugin;
import io.ktor.client.plugins.api.ClientPluginBuilder;
import io.ktor.client.plugins.api.CreatePluginUtilsKt;
import io.ktor.util.logging.KtorSimpleLoggerJvmKt;
import kotlin.Unit;
import p000.lp4;
import p000.rd2;
import p000.yc2;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class UserAgentKt {
    private static final yc2 LOGGER = KtorSimpleLoggerJvmKt.KtorSimpleLogger("io.ktor.client.plugins.UserAgent");
    private static final ClientPlugin<UserAgentConfig> UserAgent = CreatePluginUtilsKt.createClientPlugin("UserAgent", UserAgentKt$UserAgent$2.INSTANCE, new rd2(29));

    public static final void BrowserUserAgent(HttpClientConfig<?> httpClientConfig) {
        httpClientConfig.getClass();
        httpClientConfig.install(UserAgent, new lp4(0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BrowserUserAgent$lambda$2(UserAgentConfig userAgentConfig) {
        userAgentConfig.getClass();
        userAgentConfig.setAgent("Mozilla/5.0 (X11; Linux x86_64) AppleWebKit/537.36 (KHTML, like Gecko) Ubuntu Chromium/70.0.3538.77 Chrome/70.0.3538.77 Safari/537.36");
        return Unit.INSTANCE;
    }

    public static final void CurlUserAgent(HttpClientConfig<?> httpClientConfig) {
        httpClientConfig.getClass();
        httpClientConfig.install(UserAgent, new rd2(28));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CurlUserAgent$lambda$3(UserAgentConfig userAgentConfig) {
        userAgentConfig.getClass();
        userAgentConfig.setAgent("curl/7.61.0");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UserAgent$lambda$1(ClientPluginBuilder clientPluginBuilder) {
        clientPluginBuilder.getClass();
        clientPluginBuilder.onRequest(new UserAgentKt$UserAgent$3$1(((UserAgentConfig) clientPluginBuilder.getPluginConfig()).getAgent(), null));
        return Unit.INSTANCE;
    }

    public static final ClientPlugin<UserAgentConfig> getUserAgent() {
        return UserAgent;
    }
}
