package io.ktor.utils.p007io.pool;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import p000.C0522cg;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class DirectByteBufferPool extends DefaultPool<ByteBuffer> {
    private final int bufferSize;

    public /* synthetic */ DirectByteBufferPool(int i, int i2, int i3, si0 si0Var) {
        this((i3 & 1) != 0 ? 2000 : i, (i3 & 2) != 0 ? 4096 : i2);
    }

    @Override // io.ktor.utils.p007io.pool.DefaultPool
    public ByteBuffer clearInstance(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        byteBuffer.clear();
        byteBuffer.order(ByteOrder.BIG_ENDIAN);
        return byteBuffer;
    }

    public final int getBufferSize() {
        return this.bufferSize;
    }

    @Override // io.ktor.utils.p007io.pool.DefaultPool
    public ByteBuffer produceInstance() {
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(this.bufferSize);
        byteBufferAllocateDirect.getClass();
        return byteBufferAllocateDirect;
    }

    @Override // io.ktor.utils.p007io.pool.DefaultPool
    public void validateInstance(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        if (byteBuffer.capacity() != this.bufferSize) {
            C0522cg.m1953m("Check failed.");
        } else {
            if (byteBuffer.isDirect()) {
                return;
            }
            C0522cg.m1953m("Check failed.");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public DirectByteBufferPool() {
        int i = 0;
        this(i, i, 3, null);
    }

    public DirectByteBufferPool(int i, int i2) {
        super(i);
        this.bufferSize = i2;
    }
}
