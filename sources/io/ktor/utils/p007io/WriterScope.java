package io.ktor.utils.p007io;

import p000.fa0;
import p000.qa0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class WriterScope implements qa0 {
    private final ByteWriteChannel channel;
    private final fa0 coroutineContext;

    public WriterScope(ByteWriteChannel byteWriteChannel, fa0 fa0Var) {
        byteWriteChannel.getClass();
        fa0Var.getClass();
        this.channel = byteWriteChannel;
        this.coroutineContext = fa0Var;
    }

    public final ByteWriteChannel getChannel() {
        return this.channel;
    }

    @Override // p000.qa0
    public fa0 getCoroutineContext() {
        return this.coroutineContext;
    }
}
