package io.ktor.util;

import io.ktor.utils.p007io.InternalAPI;
import java.util.Collections;
import java.util.Map;
import p000.n91;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class CacheKt {
    private static final int CACHE_INITIAL_CAPACITY = 10;
    private static final float CACHE_LOAD_FACTOR = 0.75f;

    @InternalAPI
    public static final <K, V> Map<K, V> createLRUCache(n91 n91Var, n91 n91Var2, int i) {
        n91Var.getClass();
        n91Var2.getClass();
        Map<K, V> mapSynchronizedMap = Collections.synchronizedMap(new LRUCache(n91Var, n91Var2, i));
        mapSynchronizedMap.getClass();
        return mapSynchronizedMap;
    }
}
