package io.ktor.utils.p007io.jvm.nio;

import io.ktor.utils.p007io.ByteReadChannel;
import io.ktor.utils.p007io.jvm.javaio.RawSourceChannel;
import java.nio.channels.ReadableByteChannel;
import p000.cj0;
import p000.fa0;
import p000.in0;
import p000.kj0;
import p000.vk3;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ReadingKt {
    public static final vk3 asSource(ReadableByteChannel readableByteChannel) {
        readableByteChannel.getClass();
        return new ReadableByteChannelSource(readableByteChannel);
    }

    public static final ByteReadChannel toByteReadChannel(ReadableByteChannel readableByteChannel, fa0 fa0Var) {
        readableByteChannel.getClass();
        fa0Var.getClass();
        return new RawSourceChannel(asSource(readableByteChannel), fa0Var);
    }

    public static ByteReadChannel toByteReadChannel$default(ReadableByteChannel readableByteChannel, fa0 fa0Var, int i, Object obj) {
        if ((i & 1) != 0) {
            kj0 kj0Var = in0.f7320a;
            fa0Var = cj0.f2297b;
        }
        return toByteReadChannel(readableByteChannel, fa0Var);
    }
}
