package io.ktor.client.plugins.cache.storage;

import io.ktor.client.plugins.cache.HttpCacheEntry;
import io.ktor.http.Url;
import io.ktor.util.collections.ConcurrentMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import p000.ep3;
import p000.nz1;
import p000.pr0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class UnlimitedCacheStorage extends HttpCacheStorage {
    private final ConcurrentMap<Url, Set<HttpCacheEntry>> store = new ConcurrentMap<>(0, 1, null);

    @Override // io.ktor.client.plugins.cache.storage.HttpCacheStorage
    public HttpCacheEntry find(Url url, Map<String, String> map) {
        Object next;
        url.getClass();
        map.getClass();
        Iterator<T> it = this.store.computeIfAbsent(url, new ep3(25)).iterator();
        while (it.hasNext()) {
            next = it.next();
            HttpCacheEntry httpCacheEntry = (HttpCacheEntry) next;
            if (!map.isEmpty()) {
                Iterator<Map.Entry<String, String>> it2 = map.entrySet().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        Map.Entry<String, String> next2 = it2.next();
                        String key = next2.getKey();
                        if (!nz1.m7903b(httpCacheEntry.getVaryKeys().get(key), next2.getValue())) {
                        }
                    }
                }
            }
            if (map.size() == httpCacheEntry.getVaryKeys().size()) {
                return (HttpCacheEntry) next;
            }
        }
        next = null;
        return (HttpCacheEntry) next;
    }

    @Override // io.ktor.client.plugins.cache.storage.HttpCacheStorage
    public Set<HttpCacheEntry> findByUrl(Url url) {
        url.getClass();
        Set<HttpCacheEntry> set = this.store.get(url);
        return set == null ? pr0.f13592a : set;
    }

    @Override // io.ktor.client.plugins.cache.storage.HttpCacheStorage
    public void store(Url url, HttpCacheEntry httpCacheEntry) {
        url.getClass();
        httpCacheEntry.getClass();
        Set<HttpCacheEntry> setComputeIfAbsent = this.store.computeIfAbsent(url, new ep3(24));
        if (setComputeIfAbsent.add(httpCacheEntry)) {
            return;
        }
        setComputeIfAbsent.remove(httpCacheEntry);
        setComputeIfAbsent.add(httpCacheEntry);
    }
}
