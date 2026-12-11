package io.ktor.client.engine;

import io.ktor.client.HttpClient;
import io.ktor.client.engine.HttpClientEngineBase;
import io.ktor.util.CoroutinesUtilsKt;
import io.ktor.utils.p007io.InternalAPI;
import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import p000.bb4;
import p000.da0;
import p000.f40;
import p000.fa0;
import p000.h12;
import p000.ha0;
import p000.l91;
import p000.la0;
import p000.vc4;
import p000.w52;
import p000.xp0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class HttpClientEngineBase implements HttpClientEngine {
    private static final /* synthetic */ AtomicIntegerFieldUpdater closed$FU = AtomicIntegerFieldUpdater.newUpdater(HttpClientEngineBase.class, "closed");
    private volatile /* synthetic */ int closed;
    private final w52 coroutineContext$delegate;
    private final w52 dispatcher$delegate;
    private final String engineName;

    public HttpClientEngineBase(String str) {
        str.getClass();
        this.engineName = str;
        final int i = 0;
        this.closed = 0;
        this.dispatcher$delegate = new bb4(new l91(this) { // from class: bj1

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ HttpClientEngineBase f1569b;

            {
                this.f1569b = this;
            }

            @Override // p000.l91
            public final Object invoke() {
                int i2 = i;
                HttpClientEngineBase httpClientEngineBase = this.f1569b;
                switch (i2) {
                    case 0:
                        return HttpClientEngineBase.dispatcher_delegate$lambda$0(httpClientEngineBase);
                    default:
                        return HttpClientEngineBase.coroutineContext_delegate$lambda$1(httpClientEngineBase);
                }
            }
        });
        final int i2 = 1;
        this.coroutineContext$delegate = new bb4(new l91(this) { // from class: bj1

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ HttpClientEngineBase f1569b;

            {
                this.f1569b = this;
            }

            @Override // p000.l91
            public final Object invoke() {
                int i3 = i2;
                HttpClientEngineBase httpClientEngineBase = this.f1569b;
                switch (i3) {
                    case 0:
                        return HttpClientEngineBase.dispatcher_delegate$lambda$0(httpClientEngineBase);
                    default:
                        return HttpClientEngineBase.coroutineContext_delegate$lambda$1(httpClientEngineBase);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final fa0 coroutineContext_delegate$lambda$1(HttpClientEngineBase httpClientEngineBase) {
        return CoroutinesUtilsKt.SilentSupervisor$default(null, 1, null).plus(httpClientEngineBase.getDispatcher()).plus(new la0(vc4.m10665r(new StringBuilder(), httpClientEngineBase.engineName, "-context")));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ha0 dispatcher_delegate$lambda$0(HttpClientEngineBase httpClientEngineBase) {
        ha0 dispatcher = httpClientEngineBase.getConfig().getDispatcher();
        return dispatcher == null ? HttpClientEngineBase_jvmKt.ioDispatcher() : dispatcher;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (closed$FU.compareAndSet(this, 0, 1)) {
            da0 da0Var = getCoroutineContext().get(xp0.f19105d);
            f40 f40Var = da0Var instanceof f40 ? (f40) da0Var : null;
            if (f40Var == null) {
                return;
            }
            ((h12) f40Var).m4397O();
        }
    }

    @Override // io.ktor.client.engine.HttpClientEngine, p000.qa0
    public fa0 getCoroutineContext() {
        return (fa0) this.coroutineContext$delegate.getValue();
    }

    @Override // io.ktor.client.engine.HttpClientEngine
    public ha0 getDispatcher() {
        return (ha0) this.dispatcher$delegate.getValue();
    }

    @Override // io.ktor.client.engine.HttpClientEngine
    public Set<HttpClientEngineCapability<?>> getSupportedCapabilities() {
        return HttpClientEngine.DefaultImpls.getSupportedCapabilities(this);
    }

    @Override // io.ktor.client.engine.HttpClientEngine
    @InternalAPI
    public void install(HttpClient httpClient) {
        HttpClientEngine.DefaultImpls.install(this, httpClient);
    }
}
