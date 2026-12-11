package io.ktor.utils.p007io;

import p000.uk3;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ByteWriteChannelSinkKt {
    public static final uk3 asSink(ByteWriteChannel byteWriteChannel) {
        byteWriteChannel.getClass();
        return new ByteWriteChannelSink(byteWriteChannel);
    }
}
