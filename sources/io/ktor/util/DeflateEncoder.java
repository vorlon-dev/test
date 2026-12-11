package io.ktor.util;

import io.ktor.utils.p007io.ByteReadChannel;
import io.ktor.utils.p007io.ByteWriteChannel;
import p000.fa0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class DeflateEncoder implements ContentEncoder, Encoder {
    public static final DeflateEncoder INSTANCE = new DeflateEncoder();
    private static final String name = "deflate";
    private final /* synthetic */ Encoder $$delegate_0 = EncodersJvmKt.getDeflate();

    private DeflateEncoder() {
    }

    @Override // io.ktor.util.Encoder
    public ByteReadChannel decode(ByteReadChannel byteReadChannel, fa0 fa0Var) {
        byteReadChannel.getClass();
        fa0Var.getClass();
        return this.$$delegate_0.decode(byteReadChannel, fa0Var);
    }

    @Override // io.ktor.util.Encoder
    public ByteReadChannel encode(ByteReadChannel byteReadChannel, fa0 fa0Var) {
        byteReadChannel.getClass();
        fa0Var.getClass();
        return this.$$delegate_0.encode(byteReadChannel, fa0Var);
    }

    @Override // io.ktor.util.ContentEncoder
    public String getName() {
        return name;
    }

    @Override // io.ktor.util.ContentEncoder
    public Long predictCompressedLength(long j) {
        return ContentEncoder.DefaultImpls.predictCompressedLength(this, j);
    }

    @Override // io.ktor.util.Encoder
    public ByteWriteChannel encode(ByteWriteChannel byteWriteChannel, fa0 fa0Var) {
        byteWriteChannel.getClass();
        fa0Var.getClass();
        return this.$$delegate_0.encode(byteWriteChannel, fa0Var);
    }
}
