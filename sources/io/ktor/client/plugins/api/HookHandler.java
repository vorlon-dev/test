package io.ktor.client.plugins.api;

import io.ktor.client.HttpClient;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class HookHandler<T> {
    private final T handler;
    private final ClientHook<T> hook;

    public HookHandler(ClientHook<T> clientHook, T t) {
        clientHook.getClass();
        this.hook = clientHook;
        this.handler = t;
    }

    public final void install(HttpClient httpClient) {
        httpClient.getClass();
        this.hook.install(httpClient, this.handler);
    }
}
