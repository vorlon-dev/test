package io.ktor.client.plugins.cache.storage;

import com.google.protobuf.DescriptorProtos;
import io.ktor.http.Url;
import io.ktor.util.collections.ConcurrentMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.jh2;
import p000.kh0;
import p000.nz1;
import p000.vz1;
import p000.z80;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class CachingCacheStorage implements CacheStorage {
    private final CacheStorage delegate;
    private final ConcurrentMap<Url, Set<CachedResponseData>> store;

    /* JADX INFO: renamed from: io.ktor.client.plugins.cache.storage.CachingCacheStorage$find$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.client.plugins.cache.storage.CachingCacheStorage", m6770f = "FileCacheStorage.kt", m6771l = {46}, m6772m = "find")
    public static final class C18511 extends z80 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C18511(Continuation<? super C18511> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CachingCacheStorage.this.find(null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.plugins.cache.storage.CachingCacheStorage$findAll$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.client.plugins.cache.storage.CachingCacheStorage", m6770f = "FileCacheStorage.kt", m6771l = {56}, m6772m = "findAll")
    public static final class C18521 extends z80 {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C18521(Continuation<? super C18521> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CachingCacheStorage.this.findAll(null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.plugins.cache.storage.CachingCacheStorage$store$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.client.plugins.cache.storage.CachingCacheStorage", m6770f = "FileCacheStorage.kt", m6771l = {40, DescriptorProtos.FileOptions.PHP_NAMESPACE_FIELD_NUMBER}, m6772m = "store")
    public static final class C18531 extends z80 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C18531(Continuation<? super C18531> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CachingCacheStorage.this.store(null, null, this);
        }
    }

    public CachingCacheStorage(CacheStorage cacheStorage) {
        cacheStorage.getClass();
        this.delegate = cacheStorage;
        this.store = new ConcurrentMap<>(0, 1, null);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x007b  */
    /* JADX WARN: Code duplicated, block: B:27:0x0089  */
    /* JADX WARN: Code duplicated, block: B:30:0x0097  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x00b8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x00c6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:0x0075 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x0075 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:? A[LOOP:1: B:28:0x0091->B:44:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // io.ktor.client.plugins.cache.storage.CacheStorage
    public Object find(Url url, Map<String, String> map, Continuation<? super CachedResponseData> continuation) {
        C18511 c18511;
        Map<String, String> map2;
        Map map3;
        Url url2;
        CachedResponseData cachedResponseData;
        Iterator<Map.Entry<String, String>> it;
        Map.Entry<String, String> next;
        String key;
        if (continuation instanceof C18511) {
            c18511 = (C18511) continuation;
            int i = c18511.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c18511.label = i - Integer.MIN_VALUE;
            } else {
                c18511 = new C18511(continuation);
            }
        } else {
            c18511 = new C18511(continuation);
        }
        Object obj = c18511.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c18511.label;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            if (!this.store.containsKey(url)) {
                ConcurrentMap<Url, Set<CachedResponseData>> concurrentMap = this.store;
                CacheStorage cacheStorage = this.delegate;
                c18511.L$0 = url;
                c18511.L$1 = map;
                c18511.L$2 = concurrentMap;
                c18511.L$3 = url;
                c18511.label = 1;
                Object objFindAll = cacheStorage.findAll(url, c18511);
                if (objFindAll == coroutine_suspended) {
                    return coroutine_suspended;
                }
                map2 = map;
                map3 = concurrentMap;
                obj = objFindAll;
                url2 = url;
            }
            for (Object obj2 : (Set) jh2.m6504J(this.store, url)) {
                cachedResponseData = (CachedResponseData) obj2;
                if (map.isEmpty()) {
                    it = map.entrySet().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            key = next.getKey();
                            if (!nz1.m7903b(cachedResponseData.getVaryKeys().get(key), next.getValue())) {
                            }
                        }
                    }
                }
                if (map.size() == cachedResponseData.getVaryKeys().size()) {
                    return obj2;
                }
            }
            return null;
        }
        if (i2 != 1) {
            C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        url = (Url) c18511.L$3;
        map3 = (Map) c18511.L$2;
        map2 = (Map) c18511.L$1;
        url2 = (Url) c18511.L$0;
        AbstractC2425a.m6890b(obj);
        map3.put(url, obj);
        url = url2;
        map = map2;
        while (r5.hasNext()) {
            cachedResponseData = (CachedResponseData) obj2;
            if (map.isEmpty()) {
                it = map.entrySet().iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        key = next.getKey();
                        if (!nz1.m7903b(cachedResponseData.getVaryKeys().get(key), next.getValue())) {
                        }
                    }
                }
            }
            if (map.size() == cachedResponseData.getVaryKeys().size()) {
                return obj2;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // io.ktor.client.plugins.cache.storage.CacheStorage
    public Object findAll(Url url, Continuation<? super Set<CachedResponseData>> continuation) {
        C18521 c18521;
        Map map;
        Url url2;
        if (continuation instanceof C18521) {
            c18521 = (C18521) continuation;
            int i = c18521.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c18521.label = i - Integer.MIN_VALUE;
            } else {
                c18521 = new C18521(continuation);
            }
        } else {
            c18521 = new C18521(continuation);
        }
        Object obj = c18521.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c18521.label;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            if (!this.store.containsKey(url)) {
                ConcurrentMap<Url, Set<CachedResponseData>> concurrentMap = this.store;
                CacheStorage cacheStorage = this.delegate;
                c18521.L$0 = url;
                c18521.L$1 = concurrentMap;
                c18521.L$2 = url;
                c18521.label = 1;
                Object objFindAll = cacheStorage.findAll(url, c18521);
                if (objFindAll == coroutine_suspended) {
                    return coroutine_suspended;
                }
                map = concurrentMap;
                obj = objFindAll;
                url2 = url;
            }
            return jh2.m6504J(this.store, url);
        }
        if (i2 != 1) {
            C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        url = (Url) c18521.L$2;
        map = (Map) c18521.L$1;
        url2 = (Url) c18521.L$0;
        AbstractC2425a.m6890b(obj);
        map.put(url, obj);
        url = url2;
        return jh2.m6504J(this.store, url);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // io.ktor.client.plugins.cache.storage.CacheStorage
    public Object store(Url url, CachedResponseData cachedResponseData, Continuation<? super Unit> continuation) {
        C18531 c18531;
        Url url2;
        Map map;
        if (continuation instanceof C18531) {
            c18531 = (C18531) continuation;
            int i = c18531.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c18531.label = i - Integer.MIN_VALUE;
            } else {
                c18531 = new C18531(continuation);
            }
        } else {
            c18531 = new C18531(continuation);
        }
        Object objFindAll = c18531.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c18531.label;
        if (i2 == 0) {
            AbstractC2425a.m6890b(objFindAll);
            CacheStorage cacheStorage = this.delegate;
            c18531.L$0 = url;
            c18531.label = 1;
            if (cacheStorage.store(url, cachedResponseData, c18531) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            url = (Url) c18531.L$0;
            AbstractC2425a.m6890b(objFindAll);
        } else {
            if (i2 != 2) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            url2 = (Url) c18531.L$1;
            map = (Map) c18531.L$0;
            AbstractC2425a.m6890b(objFindAll);
        }
        map.put(url2, objFindAll);
        return Unit.INSTANCE;
        ConcurrentMap<Url, Set<CachedResponseData>> concurrentMap = this.store;
        CacheStorage cacheStorage2 = this.delegate;
        c18531.L$0 = concurrentMap;
        c18531.L$1 = url;
        c18531.label = 2;
        objFindAll = cacheStorage2.findAll(url, c18531);
        if (objFindAll != coroutine_suspended) {
            url2 = url;
            map = concurrentMap;
            map.put(url2, objFindAll);
            return Unit.INSTANCE;
        }
        return coroutine_suspended;
    }
}
