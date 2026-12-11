package io.ktor.client.plugins.cache.storage;

import io.ktor.client.plugins.cache.HttpCacheEntry;
import io.ktor.http.Url;
import java.util.Map;
import java.util.Set;
import p000.cb1;
import p000.l91;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class HttpCacheStorage {
    public static final Companion Companion = new Companion(null);
    private static final l91 Unlimited = new cb1(11);
    private static final HttpCacheStorage Disabled = DisabledCacheStorage.INSTANCE;

    /* JADX INFO: Access modifiers changed from: private */
    public static final UnlimitedCacheStorage Unlimited$lambda$0() {
        return new UnlimitedCacheStorage();
    }

    public abstract HttpCacheEntry find(Url url, Map<String, String> map);

    public abstract Set<HttpCacheEntry> findByUrl(Url url);

    public abstract void store(Url url, HttpCacheEntry httpCacheEntry);

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        public final HttpCacheStorage getDisabled() {
            return HttpCacheStorage.Disabled;
        }

        public final l91 getUnlimited() {
            return HttpCacheStorage.Unlimited;
        }

        private Companion() {
        }
    }
}
