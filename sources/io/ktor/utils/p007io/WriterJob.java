package io.ktor.utils.p007io;

import p000.f12;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class WriterJob implements ChannelJob {
    private final ByteReadChannel channel;
    private final f12 job;

    public WriterJob(ByteReadChannel byteReadChannel, f12 f12Var) {
        byteReadChannel.getClass();
        f12Var.getClass();
        this.channel = byteReadChannel;
        this.job = f12Var;
    }

    public final ByteReadChannel getChannel() {
        return this.channel;
    }

    @Override // io.ktor.utils.p007io.ChannelJob
    public f12 getJob() {
        return this.job;
    }
}
