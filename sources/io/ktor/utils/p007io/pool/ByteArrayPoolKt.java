package io.ktor.utils.p007io.pool;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ByteArrayPoolKt {
    private static final ObjectPool<byte[]> ByteArrayPool = new DefaultPool<byte[]>() { // from class: io.ktor.utils.io.pool.ByteArrayPoolKt$ByteArrayPool$1
        @Override // io.ktor.utils.p007io.pool.DefaultPool
        public byte[] produceInstance() {
            return new byte[4096];
        }
    };
    private static final int DEFAULT_POOL_ARRAY_SIZE = 4096;
    private static final int DEFAULT_POOL_CAPACITY = 128;

    public static final ObjectPool<byte[]> getByteArrayPool() {
        return ByteArrayPool;
    }
}
