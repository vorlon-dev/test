package io.ktor.websocket.internals;

import io.ktor.util.cio.ByteBufferPoolKt;
import io.ktor.utils.p007io.core.BytePacketBuilderExtensions_jvmKt;
import io.ktor.utils.p007io.core.BytePacketBuilderKt;
import io.ktor.utils.p007io.core.ByteReadPacketKt;
import io.ktor.utils.p007io.pool.ObjectPool;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.zip.Deflater;
import java.util.zip.Inflater;
import kotlin.Unit;
import p000.C2757rs;
import p000.g36;
import p000.y34;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class DeflaterUtilsKt {
    private static final byte[] PADDED_EMPTY_CHUNK = {0, 0, 0, -1, -1};
    private static final byte[] EMPTY_CHUNK = {0, 0, -1, -1};

    public static final byte[] deflateFully(Deflater deflater, byte[] bArr) {
        deflater.getClass();
        bArr.getClass();
        deflater.setInput(bArr);
        C2757rs c2757rs = new C2757rs();
        ObjectPool<ByteBuffer> ktorDefaultPool = ByteBufferPoolKt.getKtorDefaultPool();
        ByteBuffer byteBufferBorrow = ktorDefaultPool.borrow();
        try {
            ByteBuffer byteBuffer = byteBufferBorrow;
            while (!deflater.needsInput()) {
                deflateTo(c2757rs, deflater, byteBuffer, false);
            }
            while (deflateTo(c2757rs, deflater, byteBuffer, true) != 0) {
            }
            Unit unit = Unit.INSTANCE;
            ktorDefaultPool.recycle(byteBufferBorrow);
            if (BytePacketUtilsKt.endsWith(c2757rs, PADDED_EMPTY_CHUNK)) {
                return g36.m4029o(c2757rs, ((int) ByteReadPacketKt.getRemaining(c2757rs)) - EMPTY_CHUNK.length);
            }
            C2757rs c2757rs2 = new C2757rs();
            BytePacketBuilderKt.writePacket(c2757rs2, c2757rs);
            c2757rs2.mo7526F((byte) 0);
            return g36.m4030p(c2757rs2, -1);
        } catch (Throwable th) {
            ktorDefaultPool.recycle(byteBufferBorrow);
            throw th;
        }
    }

    private static final int deflateTo(y34 y34Var, Deflater deflater, ByteBuffer byteBuffer, boolean z) {
        byteBuffer.clear();
        int iDeflate = z ? deflater.deflate(byteBuffer.array(), byteBuffer.position(), byteBuffer.limit(), 2) : deflater.deflate(byteBuffer.array(), byteBuffer.position(), byteBuffer.limit());
        if (iDeflate == 0) {
            return 0;
        }
        byteBuffer.position(byteBuffer.position() + iDeflate);
        byteBuffer.flip();
        BytePacketBuilderExtensions_jvmKt.writeFully(y34Var, byteBuffer);
        return iDeflate;
    }

    public static final byte[] inflateFully(Inflater inflater, byte[] bArr) {
        inflater.getClass();
        bArr.getClass();
        byte[] bArr2 = EMPTY_CHUNK;
        bArr2.getClass();
        int length = bArr.length;
        int length2 = bArr2.length;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, length + length2);
        System.arraycopy(bArr2, 0, bArrCopyOf, length, length2);
        inflater.setInput(bArrCopyOf);
        C2757rs c2757rs = new C2757rs();
        ObjectPool<ByteBuffer> ktorDefaultPool = ByteBufferPoolKt.getKtorDefaultPool();
        ByteBuffer byteBufferBorrow = ktorDefaultPool.borrow();
        try {
            ByteBuffer byteBuffer = byteBufferBorrow;
            long length3 = ((long) bArrCopyOf.length) + inflater.getBytesRead();
            while (inflater.getBytesRead() < length3) {
                byteBuffer.clear();
                byteBuffer.position(byteBuffer.position() + inflater.inflate(byteBuffer.array(), byteBuffer.position(), byteBuffer.limit()));
                byteBuffer.flip();
                BytePacketBuilderExtensions_jvmKt.writeFully(c2757rs, byteBuffer);
            }
            Unit unit = Unit.INSTANCE;
            return g36.m4030p(c2757rs, -1);
        } finally {
            ktorDefaultPool.recycle(byteBufferBorrow);
        }
    }
}
