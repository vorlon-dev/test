package io.ktor.client.engine;

import io.ktor.client.engine.HttpClientEngineConfig;
import kotlin.Unit;
import p000.a34;
import p000.n91;
import p000.ui1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public interface HttpClientEngineFactory<T extends HttpClientEngineConfig> {

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class DefaultImpls {
        public static /* synthetic */ HttpClientEngine create$default(HttpClientEngineFactory httpClientEngineFactory, n91 n91Var, int i, Object obj) {
            if (obj != null) {
                a34.m138k("Super calls with default arguments not supported in this target, function: create");
                return null;
            }
            if ((i & 1) != 0) {
                n91Var = new ui1(4);
            }
            return httpClientEngineFactory.create(n91Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static Unit create$lambda$0(HttpClientEngineConfig httpClientEngineConfig) {
            httpClientEngineConfig.getClass();
            return Unit.INSTANCE;
        }
    }

    HttpClientEngine create(n91 n91Var);
}
