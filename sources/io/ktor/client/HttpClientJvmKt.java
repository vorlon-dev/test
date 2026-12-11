package io.ktor.client;

import io.ktor.client.engine.HttpClientEngineFactory;
import io.ktor.utils.p007io.KtorDsl;
import java.util.Iterator;
import java.util.ServiceLoader;
import kotlin.Unit;
import p000.C0522cg;
import p000.e70;
import p000.m32;
import p000.n91;
import p000.ui1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class HttpClientJvmKt {
    private static final HttpClientEngineFactory<?> FACTORY;

    static {
        HttpClientEngineFactory<?> factory;
        Iterator it = ServiceLoader.load(HttpClientEngineContainer.class, HttpClientEngineContainer.class.getClassLoader()).iterator();
        it.getClass();
        Iterator it2 = new e70(new m32(it, 1)).iterator();
        HttpClientEngineContainer httpClientEngineContainer = (HttpClientEngineContainer) (!it2.hasNext() ? null : it2.next());
        if (httpClientEngineContainer == null || (factory = httpClientEngineContainer.getFactory()) == null) {
            C0522cg.m1953m("Failed to find HTTP client engine implementation: consider adding client engine dependency. See https://ktor.io/docs/http-client-engines.html");
        } else {
            FACTORY = factory;
        }
    }

    @KtorDsl
    public static final HttpClient HttpClient(n91 n91Var) {
        n91Var.getClass();
        return HttpClientKt.HttpClient(FACTORY, n91Var);
    }

    public static /* synthetic */ HttpClient HttpClient$default(n91 n91Var, int i, Object obj) {
        if ((i & 1) != 0) {
            n91Var = new ui1(5);
        }
        return HttpClient(n91Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HttpClient$lambda$0(HttpClientConfig httpClientConfig) {
        httpClientConfig.getClass();
        return Unit.INSTANCE;
    }

    private static /* synthetic */ void getFACTORY$annotations() {
    }
}
