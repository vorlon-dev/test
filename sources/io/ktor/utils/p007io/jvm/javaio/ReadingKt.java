package io.ktor.utils.p007io.jvm.javaio;

import io.ktor.utils.p007io.ByteReadChannel;
import io.ktor.utils.p007io.pool.ByteArrayPoolKt;
import io.ktor.utils.p007io.pool.ObjectPool;
import java.io.InputStream;
import java.nio.ByteBuffer;
import p000.cj0;
import p000.fa0;
import p000.in0;
import p000.ix1;
import p000.kj0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ReadingKt {
    public static final ByteReadChannel toByteReadChannel(InputStream inputStream, fa0 fa0Var, ObjectPool<ByteBuffer> objectPool) {
        inputStream.getClass();
        fa0Var.getClass();
        objectPool.getClass();
        return new RawSourceChannel(new ix1(inputStream), fa0Var);
    }

    public static ByteReadChannel toByteReadChannel$default(InputStream inputStream, fa0 fa0Var, ObjectPool objectPool, int i, Object obj) {
        if ((i & 1) != 0) {
            kj0 kj0Var = in0.f7320a;
            fa0Var = cj0.f2297b;
        }
        return toByteReadChannel(inputStream, fa0Var, objectPool);
    }

    public static final ByteReadChannel toByteReadChannelWithArrayPool(InputStream inputStream, fa0 fa0Var, ObjectPool<byte[]> objectPool) {
        inputStream.getClass();
        fa0Var.getClass();
        objectPool.getClass();
        return new RawSourceChannel(new ix1(inputStream), fa0Var);
    }

    public static ByteReadChannel toByteReadChannelWithArrayPool$default(InputStream inputStream, fa0 fa0Var, ObjectPool objectPool, int i, Object obj) {
        if ((i & 1) != 0) {
            kj0 kj0Var = in0.f7320a;
            fa0Var = cj0.f2297b;
        }
        if ((i & 2) != 0) {
            objectPool = ByteArrayPoolKt.getByteArrayPool();
        }
        return toByteReadChannelWithArrayPool(inputStream, fa0Var, objectPool);
    }
}
