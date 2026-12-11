package io.ktor.utils.p007io;

import p000.n91;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class CloseHookByteWriteChannelKt {
    public static final ByteWriteChannel onClose(ByteWriteChannel byteWriteChannel, n91 n91Var) {
        byteWriteChannel.getClass();
        n91Var.getClass();
        return new CloseHookByteWriteChannel(byteWriteChannel, n91Var);
    }
}
