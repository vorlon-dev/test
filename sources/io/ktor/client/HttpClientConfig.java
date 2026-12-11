package io.ktor.client;

import io.ktor.client.engine.HttpClientEngineConfig;
import io.ktor.client.plugins.HttpClientPlugin;
import io.ktor.client.plugins.HttpClientPluginKt;
import io.ktor.util.AttributeKey;
import io.ktor.util.Attributes;
import io.ktor.util.AttributesJvmKt;
import io.ktor.util.PlatformUtils;
import io.ktor.utils.p007io.KtorDsl;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import p000.C2771s;
import p000.aj1;
import p000.cb1;
import p000.n91;
import p000.ui1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@KtorDsl
public final class HttpClientConfig<T extends HttpClientEngineConfig> {
    private boolean expectSuccess;
    private final Map<AttributeKey<?>, n91> plugins = new LinkedHashMap();
    private final Map<AttributeKey<?>, n91> pluginConfigurations = new LinkedHashMap();
    private final Map<String, n91> customInterceptors = new LinkedHashMap();
    private n91 engineConfig = new ui1(3);
    private boolean followRedirects = true;
    private boolean useDefaultTransformers = true;
    private boolean developmentMode = PlatformUtils.INSTANCE.getIS_DEVELOPMENT_MODE();

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit engine$lambda$1(n91 n91Var, n91 n91Var2, HttpClientEngineConfig httpClientEngineConfig) {
        httpClientEngineConfig.getClass();
        n91Var.invoke(httpClientEngineConfig);
        n91Var2.invoke(httpClientEngineConfig);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit engineConfig$lambda$0(HttpClientEngineConfig httpClientEngineConfig) {
        httpClientEngineConfig.getClass();
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void install$default(HttpClientConfig httpClientConfig, HttpClientPlugin httpClientPlugin, n91 n91Var, int i, Object obj) {
        if ((i & 2) != 0) {
            n91Var = new ui1(2);
        }
        httpClientConfig.install(httpClientPlugin, n91Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit install$lambda$2(Object obj) {
        obj.getClass();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit install$lambda$3(n91 n91Var, n91 n91Var2, Object obj) {
        obj.getClass();
        if (n91Var != null) {
            n91Var.invoke(obj);
        }
        n91Var2.invoke(obj);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit install$lambda$5(HttpClientPlugin httpClientPlugin, HttpClient httpClient) {
        httpClient.getClass();
        Attributes attributes = (Attributes) httpClient.getAttributes().computeIfAbsent(HttpClientPluginKt.getPLUGIN_INSTALLED_LIST(), new cb1(12));
        n91 n91Var = ((HttpClientConfig) httpClient.getConfig$ktor_client_core()).pluginConfigurations.get(httpClientPlugin.getKey());
        n91Var.getClass();
        Object objPrepare = httpClientPlugin.prepare(n91Var);
        httpClientPlugin.install(objPrepare, httpClient);
        attributes.put(httpClientPlugin.getKey(), objPrepare);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Attributes install$lambda$5$lambda$4() {
        return AttributesJvmKt.Attributes(true);
    }

    public final HttpClientConfig<T> clone() {
        HttpClientConfig<T> httpClientConfig = new HttpClientConfig<>();
        httpClientConfig.plusAssign(this);
        return httpClientConfig;
    }

    public final void engine(n91 n91Var) {
        n91Var.getClass();
        this.engineConfig = new aj1(this.engineConfig, n91Var, 1);
    }

    public final boolean getDevelopmentMode() {
        return this.developmentMode;
    }

    public final n91 getEngineConfig$ktor_client_core() {
        return this.engineConfig;
    }

    public final boolean getExpectSuccess() {
        return this.expectSuccess;
    }

    public final boolean getFollowRedirects() {
        return this.followRedirects;
    }

    public final boolean getUseDefaultTransformers() {
        return this.useDefaultTransformers;
    }

    public final <TBuilder, TPlugin> void install(HttpClientPlugin<? extends TBuilder, TPlugin> httpClientPlugin, n91 n91Var) {
        httpClientPlugin.getClass();
        n91Var.getClass();
        this.pluginConfigurations.put(httpClientPlugin.getKey(), new aj1(this.pluginConfigurations.get(httpClientPlugin.getKey()), n91Var, 0));
        if (this.plugins.containsKey(httpClientPlugin.getKey())) {
            return;
        }
        this.plugins.put(httpClientPlugin.getKey(), new C2771s(httpClientPlugin, 12));
    }

    public final void plusAssign(HttpClientConfig<? extends T> httpClientConfig) {
        httpClientConfig.getClass();
        this.followRedirects = httpClientConfig.followRedirects;
        this.useDefaultTransformers = httpClientConfig.useDefaultTransformers;
        this.expectSuccess = httpClientConfig.expectSuccess;
        this.plugins.putAll(httpClientConfig.plugins);
        this.pluginConfigurations.putAll(httpClientConfig.pluginConfigurations);
        this.customInterceptors.putAll(httpClientConfig.customInterceptors);
    }

    public final void setDevelopmentMode(boolean z) {
        this.developmentMode = z;
    }

    public final void setEngineConfig$ktor_client_core(n91 n91Var) {
        n91Var.getClass();
        this.engineConfig = n91Var;
    }

    public final void setExpectSuccess(boolean z) {
        this.expectSuccess = z;
    }

    public final void setFollowRedirects(boolean z) {
        this.followRedirects = z;
    }

    public final void setUseDefaultTransformers(boolean z) {
        this.useDefaultTransformers = z;
    }

    public static /* synthetic */ void getDevelopmentMode$annotations() {
    }

    public final void install(String str, n91 n91Var) {
        str.getClass();
        n91Var.getClass();
        this.customInterceptors.put(str, n91Var);
    }

    public final void install(HttpClient httpClient) {
        httpClient.getClass();
        Iterator<T> it = this.plugins.values().iterator();
        while (it.hasNext()) {
            ((n91) it.next()).invoke(httpClient);
        }
        Iterator<T> it2 = this.customInterceptors.values().iterator();
        while (it2.hasNext()) {
            ((n91) it2.next()).invoke(httpClient);
        }
    }
}
