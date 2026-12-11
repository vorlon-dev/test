package io.ktor.util.cio;

import io.ktor.utils.p007io.ByteReadChannel;
import io.ktor.utils.p007io.jvm.javaio.ReadingKt;
import io.ktor.utils.p007io.pool.ObjectPool;
import java.io.InputStream;
import java.nio.ByteBuffer;
import p000.f12;
import p000.fa0;
import p000.g36;
import p000.in0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class InputStreamAdaptersKt {
    public static final ByteReadChannel toByteReadChannel(InputStream inputStream, ObjectPool<ByteBuffer> objectPool, fa0 fa0Var, f12 f12Var) {
        inputStream.getClass();
        objectPool.getClass();
        fa0Var.getClass();
        f12Var.getClass();
        return ReadingKt.toByteReadChannel(inputStream, fa0Var.plus(f12Var), objectPool);
    }

    public static ByteReadChannel toByteReadChannel$default(InputStream inputStream, ObjectPool objectPool, fa0 fa0Var, f12 f12Var, int i, Object obj) {
        if ((i & 1) != 0) {
            objectPool = ByteBufferPoolKt.getKtorDefaultPool();
        }
        if ((i & 2) != 0) {
            fa0Var = in0.f7321b;
        }
        if ((i & 4) != 0) {
            f12Var = g36.m4015a();
        }
        return toByteReadChannel(inputStream, objectPool, fa0Var, f12Var);
    }
}
