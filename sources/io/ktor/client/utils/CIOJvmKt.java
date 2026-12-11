package io.ktor.client.utils;

import io.ktor.utils.p007io.pool.ByteBufferPool;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class CIOJvmKt {
    private static final ByteBufferPool HttpClientDefaultPool = new ByteBufferPool(0, 0, 3, null);

    public static final ByteBufferPool getHttpClientDefaultPool() {
        return HttpClientDefaultPool;
    }
}
