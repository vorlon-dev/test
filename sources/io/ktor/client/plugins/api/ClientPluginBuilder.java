package io.ktor.client.plugins.api;

import io.ktor.client.HttpClient;
import io.ktor.util.AttributeKey;
import io.ktor.utils.p007io.KtorDsl;
import java.util.ArrayList;
import java.util.List;
import p000.C2686q2;
import p000.da1;
import p000.ea1;
import p000.fa1;
import p000.l91;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@KtorDsl
public final class ClientPluginBuilder<PluginConfig> {
    private final HttpClient client;
    private final List<HookHandler<?>> hooks;
    private final AttributeKey<ClientPluginInstance<PluginConfig>> key;
    private l91 onClose;
    private final PluginConfig pluginConfig;

    public ClientPluginBuilder(AttributeKey<ClientPluginInstance<PluginConfig>> attributeKey, HttpClient httpClient, PluginConfig pluginconfig) {
        attributeKey.getClass();
        httpClient.getClass();
        pluginconfig.getClass();
        this.key = attributeKey;
        this.client = httpClient;
        this.pluginConfig = pluginconfig;
        this.hooks = new ArrayList();
        this.onClose = new C2686q2(19);
    }

    public final HttpClient getClient() {
        return this.client;
    }

    public final List<HookHandler<?>> getHooks$ktor_client_core() {
        return this.hooks;
    }

    public final AttributeKey<ClientPluginInstance<PluginConfig>> getKey$ktor_client_core() {
        return this.key;
    }

    public final l91 getOnClose$ktor_client_core() {
        return this.onClose;
    }

    public final PluginConfig getPluginConfig() {
        return this.pluginConfig;
    }

    /* JADX INFO: renamed from: on */
    public final <HookHandler> void m5486on(ClientHook<HookHandler> clientHook, HookHandler hookhandler) {
        clientHook.getClass();
        this.hooks.add(new HookHandler<>(clientHook, hookhandler));
    }

    public final void onClose(l91 l91Var) {
        l91Var.getClass();
        this.onClose = l91Var;
    }

    public final void onRequest(ea1 ea1Var) {
        ea1Var.getClass();
        m5486on(RequestHook.INSTANCE, ea1Var);
    }

    public final void onResponse(da1 da1Var) {
        da1Var.getClass();
        m5486on(ResponseHook.INSTANCE, da1Var);
    }

    public final void setOnClose$ktor_client_core(l91 l91Var) {
        l91Var.getClass();
        this.onClose = l91Var;
    }

    public final void transformRequestBody(fa1 fa1Var) {
        fa1Var.getClass();
        m5486on(TransformRequestBodyHook.INSTANCE, fa1Var);
    }

    public final void transformResponseBody(fa1 fa1Var) {
        fa1Var.getClass();
        m5486on(TransformResponseBodyHook.INSTANCE, fa1Var);
    }
}
