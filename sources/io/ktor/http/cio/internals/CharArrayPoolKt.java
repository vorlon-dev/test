package io.ktor.http.cio.internals;

import io.ktor.utils.p007io.pool.DefaultPool;
import io.ktor.utils.p007io.pool.NoPoolImpl;
import io.ktor.utils.p007io.pool.ObjectPool;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class CharArrayPoolKt {
    public static final int CHAR_ARRAY_POOL_SIZE = 4096;
    public static final int CHAR_BUFFER_ARRAY_LENGTH = 2048;
    private static final ObjectPool<char[]> CharArrayPool;

    static {
        CharArrayPool = CharArrayPoolJvmKt.isPoolingDisabled() ? new NoPoolImpl<char[]>() { // from class: io.ktor.http.cio.internals.CharArrayPoolKt$CharArrayPool$1
            @Override // io.ktor.utils.p007io.pool.ObjectPool
            public char[] borrow() {
                return new char[2048];
            }
        } : new DefaultPool<char[]>() { // from class: io.ktor.http.cio.internals.CharArrayPoolKt$CharArrayPool$2
            @Override // io.ktor.utils.p007io.pool.DefaultPool
            public char[] produceInstance() {
                return new char[2048];
            }
        };
    }

    public static final ObjectPool<char[]> getCharArrayPool() {
        return CharArrayPool;
    }
}
