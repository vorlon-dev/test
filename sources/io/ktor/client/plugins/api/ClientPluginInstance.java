package io.ktor.client.plugins.api;

import io.ktor.client.HttpClient;
import io.ktor.util.AttributeKey;
import io.ktor.utils.p007io.InternalAPI;
import java.io.Closeable;
import java.util.Iterator;
import p000.C2686q2;
import p000.l91;
import p000.n91;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ClientPluginInstance<PluginConfig> implements Closeable {
    private final n91 body;
    private final PluginConfig config;
    private final AttributeKey<ClientPluginInstance<PluginConfig>> key;
    private l91 onClose;

    public ClientPluginInstance(AttributeKey<ClientPluginInstance<PluginConfig>> attributeKey, PluginConfig pluginconfig, n91 n91Var) {
        attributeKey.getClass();
        pluginconfig.getClass();
        n91Var.getClass();
        this.key = attributeKey;
        this.config = pluginconfig;
        this.body = n91Var;
        this.onClose = new C2686q2(20);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.onClose.invoke();
    }

    @InternalAPI
    public final void install(HttpClient httpClient) {
        httpClient.getClass();
        ClientPluginBuilder clientPluginBuilder = new ClientPluginBuilder(this.key, httpClient, this.config);
        this.body.invoke(clientPluginBuilder);
        this.onClose = clientPluginBuilder.getOnClose$ktor_client_core();
        Iterator<T> it = clientPluginBuilder.getHooks$ktor_client_core().iterator();
        while (it.hasNext()) {
            ((HookHandler) it.next()).install(httpClient);
        }
    }
}
