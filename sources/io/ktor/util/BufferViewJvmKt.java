package io.ktor.util;

import io.ktor.utils.p007io.InternalAPI;
import io.ktor.utils.p007io.core.internal.ChunkBufferJvmKt;
import io.ktor.utils.p007io.core.internal.ChunkBufferKt;
import java.nio.ByteBuffer;
import java.nio.channels.ReadableByteChannel;
import java.nio.channels.WritableByteChannel;
import kotlin.Unit;
import p000.C2757rs;
import p000.C2845ts;
import p000.C2884us;
import p000.zl3;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class BufferViewJvmKt {
    public static final int read(ReadableByteChannel readableByteChannel, C2757rs c2757rs) {
        readableByteChannel.getClass();
        c2757rs.getClass();
        int i = 0;
        if (ChunkBufferKt.getWriteRemaining(c2757rs) == 0) {
            return 0;
        }
        zl3 zl3Var = new zl3();
        ChunkBufferJvmKt.writeDirect(c2757rs, 1, new C2884us(zl3Var, readableByteChannel, i));
        return zl3Var.f20617a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit read$lambda$0(zl3 zl3Var, ReadableByteChannel readableByteChannel, ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        zl3Var.f20617a = readableByteChannel.read(byteBuffer);
        return Unit.INSTANCE;
    }

    @InternalAPI
    public static final int write(WritableByteChannel writableByteChannel, C2757rs c2757rs) {
        writableByteChannel.getClass();
        c2757rs.getClass();
        zl3 zl3Var = new zl3();
        ChunkBufferJvmKt.readDirect(c2757rs, new C2845ts(0, zl3Var, writableByteChannel));
        return zl3Var.f20617a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit write$lambda$1(zl3 zl3Var, WritableByteChannel writableByteChannel, ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        zl3Var.f20617a = writableByteChannel.write(byteBuffer);
        return Unit.INSTANCE;
    }
}
