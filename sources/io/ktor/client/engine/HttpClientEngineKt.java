package io.ktor.client.engine;

import io.ktor.client.HttpClientConfig;
import io.ktor.client.request.HttpRequestData;
import io.ktor.http.HttpHeaders;
import io.ktor.http.UnsafeHeaderException;
import io.ktor.util.AttributeKey;
import io.ktor.util.reflect.TypeInfo;
import java.util.ArrayList;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.C1337dz;
import p000.aj1;
import p000.f12;
import p000.fa0;
import p000.fm3;
import p000.h12;
import p000.la0;
import p000.mm4;
import p000.n91;
import p000.v42;
import p000.xp0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class HttpClientEngineKt {
    private static final la0 CALL_COROUTINE = new la0("call-context");
    private static final AttributeKey<HttpClientConfig<?>> CLIENT_CONFIG;

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: io.ktor.client.engine.HttpClientEngineKt$config$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C18111<T> implements HttpClientEngineFactory<T> {
        final /* synthetic */ n91 $nested;
        final /* synthetic */ HttpClientEngineFactory<T> $parent;

        /* JADX WARN: Multi-variable type inference failed */
        public C18111(HttpClientEngineFactory<? extends T> httpClientEngineFactory, n91 n91Var) {
            this.$parent = httpClientEngineFactory;
            this.$nested = n91Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit create$lambda$0(n91 n91Var, n91 n91Var2, HttpClientEngineConfig httpClientEngineConfig) {
            httpClientEngineConfig.getClass();
            n91Var.invoke(httpClientEngineConfig);
            n91Var2.invoke(httpClientEngineConfig);
            return Unit.INSTANCE;
        }

        @Override // io.ktor.client.engine.HttpClientEngineFactory
        public HttpClientEngine create(n91 n91Var) {
            n91Var.getClass();
            return this.$parent.create(new aj1(this.$nested, n91Var, 2));
        }
    }

    static {
        mm4 mm4VarM3703c;
        C1337dz c1337dzM3701a = fm3.m3701a(HttpClientConfig.class);
        try {
            v42.Companion.getClass();
            mm4VarM3703c = fm3.m3703c(HttpClientConfig.class, v42.f17455c);
        } catch (Throwable unused) {
            mm4VarM3703c = null;
        }
        CLIENT_CONFIG = new AttributeKey<>("client-config", new TypeInfo(c1337dzM3701a, mm4VarM3703c));
    }

    public static final <T extends HttpClientEngineConfig> HttpClientEngineFactory<T> config(HttpClientEngineFactory<? extends T> httpClientEngineFactory, n91 n91Var) {
        httpClientEngineFactory.getClass();
        n91Var.getClass();
        return new C18111(httpClientEngineFactory, n91Var);
    }

    public static final Object createCallContext(HttpClientEngine httpClientEngine, f12 f12Var, Continuation<? super fa0> continuation) {
        h12 h12Var = new h12(f12Var);
        fa0 fa0VarPlus = httpClientEngine.getCoroutineContext().plus(h12Var).plus(CALL_COROUTINE);
        f12 f12Var2 = (f12) continuation.getContext().get(xp0.f19105d);
        if (f12Var2 == null) {
            return fa0VarPlus;
        }
        h12Var.invokeOnCompletion(new UtilsKt.C18122(f12Var2.invokeOnCompletion(true, true, new UtilsKt$attachToUserJob$cleanupHandler$1(h12Var))));
        return fa0VarPlus;
    }

    public static final la0 getCALL_COROUTINE() {
        return CALL_COROUTINE;
    }

    public static final AttributeKey<HttpClientConfig<?>> getCLIENT_CONFIG() {
        return CLIENT_CONFIG;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void validateHeaders(HttpRequestData httpRequestData) {
        Set<String> setNames = httpRequestData.getHeaders().names();
        ArrayList arrayList = new ArrayList();
        for (Object obj : setNames) {
            if (HttpHeaders.INSTANCE.getUnsafeHeadersList().contains((String) obj)) {
                arrayList.add(obj);
            }
        }
        if (!arrayList.isEmpty()) {
            throw new UnsafeHeaderException(arrayList.toString());
        }
    }
}
