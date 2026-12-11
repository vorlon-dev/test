package io.ktor.websocket;

import io.ktor.util.NIOKt;
import java.nio.ByteBuffer;
import p000.C0522cg;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class SimpleFrameCollector {
    private ByteBuffer buffer;
    private final ByteBuffer maskBuffer = ByteBuffer.allocate(4);
    private int remaining;

    public final boolean getHasRemaining() {
        return this.remaining > 0;
    }

    public final void handle(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        int i = this.remaining;
        ByteBuffer byteBuffer2 = this.buffer;
        byteBuffer2.getClass();
        this.remaining = i - NIOKt.moveTo(byteBuffer, byteBuffer2, this.remaining);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public final void start(int i, ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        if (this.remaining != 0) {
            C0522cg.m1953m("remaining should be 0");
            return;
        }
        this.remaining = i;
        ByteBuffer byteBuffer2 = this.buffer;
        if (byteBuffer2 != null) {
            byteBuffer2.getClass();
            if (byteBuffer2.capacity() < i) {
                this.buffer = ByteBuffer.allocate(i);
            }
        } else {
            this.buffer = ByteBuffer.allocate(i);
        }
        ByteBuffer byteBuffer3 = this.buffer;
        byteBuffer3.getClass();
        byteBuffer3.clear();
        handle(byteBuffer);
    }

    public final ByteBuffer take(Integer num) {
        ByteBuffer byteBuffer = this.buffer;
        byteBuffer.getClass();
        byteBuffer.flip();
        ByteBuffer byteBufferSlice = byteBuffer.slice();
        if (num != null) {
            this.maskBuffer.clear();
            this.maskBuffer.asIntBuffer().put(num.intValue());
            this.maskBuffer.clear();
            byteBufferSlice.getClass();
            ByteBuffer byteBuffer2 = this.maskBuffer;
            byteBuffer2.getClass();
            UtilsKt.xor(byteBufferSlice, byteBuffer2);
        }
        this.buffer = null;
        ByteBuffer byteBufferAsReadOnlyBuffer = byteBufferSlice.asReadOnlyBuffer();
        byteBufferAsReadOnlyBuffer.getClass();
        return byteBufferAsReadOnlyBuffer;
    }
}
