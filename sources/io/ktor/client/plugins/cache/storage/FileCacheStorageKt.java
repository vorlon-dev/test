package io.ktor.client.plugins.cache.storage;

import java.io.File;
import p000.cj0;
import p000.ha0;
import p000.in0;
import p000.kj0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class FileCacheStorageKt {
    public static final CacheStorage FileStorage(File file, ha0 ha0Var) {
        file.getClass();
        ha0Var.getClass();
        return new CachingCacheStorage(new FileCacheStorage(file, ha0Var));
    }

    public static CacheStorage FileStorage$default(File file, ha0 ha0Var, int i, Object obj) {
        if ((i & 2) != 0) {
            kj0 kj0Var = in0.f7320a;
            ha0Var = cj0.f2297b;
        }
        return FileStorage(file, ha0Var);
    }
}
