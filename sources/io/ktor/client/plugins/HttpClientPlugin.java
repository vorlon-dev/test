package io.ktor.client.plugins;

import io.ktor.client.HttpClient;
import io.ktor.util.AttributeKey;
import kotlin.Unit;
import p000.a34;
import p000.n91;
import p000.ui1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public interface HttpClientPlugin<TConfig, TPlugin> {

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class DefaultImpls {
        public static /* synthetic */ Object prepare$default(HttpClientPlugin httpClientPlugin, n91 n91Var, int i, Object obj) {
            if (obj != null) {
                a34.m138k("Super calls with default arguments not supported in this target, function: prepare");
                return null;
            }
            if ((i & 1) != 0) {
                n91Var = new ui1(7);
            }
            return httpClientPlugin.prepare(n91Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static Unit prepare$lambda$0(Object obj) {
            obj.getClass();
            return Unit.INSTANCE;
        }
    }

    AttributeKey<TPlugin> getKey();

    void install(TPlugin tplugin, HttpClient httpClient);

    TPlugin prepare(n91 n91Var);
}
