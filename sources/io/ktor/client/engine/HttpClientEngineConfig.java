package io.ktor.client.engine;

import io.ktor.utils.p007io.KtorDsl;
import java.net.Proxy;
import p000.ha0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@KtorDsl
public class HttpClientEngineConfig {
    private ha0 dispatcher;
    private boolean pipelining;
    private Proxy proxy;
    private int threadsCount = 4;

    public final ha0 getDispatcher() {
        return this.dispatcher;
    }

    public final boolean getPipelining() {
        return this.pipelining;
    }

    public final Proxy getProxy() {
        return this.proxy;
    }

    public final int getThreadsCount() {
        return this.threadsCount;
    }

    public final void setDispatcher(ha0 ha0Var) {
        this.dispatcher = ha0Var;
    }

    public final void setPipelining(boolean z) {
        this.pipelining = z;
    }

    public final void setProxy(Proxy proxy) {
        this.proxy = proxy;
    }

    public final void setThreadsCount(int i) {
        this.threadsCount = i;
    }

    public static /* synthetic */ void getThreadsCount$annotations() {
    }
}
