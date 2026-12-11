package io.ktor.utils.p007io;

import p000.fa0;
import p000.qa0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ReaderScope implements qa0 {
    private final ByteReadChannel channel;
    private final fa0 coroutineContext;

    public ReaderScope(ByteReadChannel byteReadChannel, fa0 fa0Var) {
        byteReadChannel.getClass();
        fa0Var.getClass();
        this.channel = byteReadChannel;
        this.coroutineContext = fa0Var;
    }

    public final ByteReadChannel getChannel() {
        return this.channel;
    }

    @Override // p000.qa0
    public fa0 getCoroutineContext() {
        return this.coroutineContext;
    }
}
