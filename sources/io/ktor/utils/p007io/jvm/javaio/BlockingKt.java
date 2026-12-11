package io.ktor.utils.p007io.jvm.javaio;

import io.ktor.utils.p007io.ByteReadChannel;
import io.ktor.utils.p007io.ByteReadChannelKt;
import io.ktor.utils.p007io.ByteReadChannelOperationsKt;
import io.ktor.utils.p007io.ByteWriteChannel;
import java.io.InputStream;
import java.io.OutputStream;
import p000.f12;
import p000.ym4;
import p008j$.p010io.DesugarInputStream;
import p008j$.p010io.InputStreamRetargetInterface;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class BlockingKt {
    public static final InputStream toInputStream(ByteReadChannel byteReadChannel, f12 f12Var) {
        byteReadChannel.getClass();
        return new C20971(byteReadChannel);
    }

    public static /* synthetic */ InputStream toInputStream$default(ByteReadChannel byteReadChannel, f12 f12Var, int i, Object obj) {
        if ((i & 1) != 0) {
            f12Var = null;
        }
        return toInputStream(byteReadChannel, f12Var);
    }

    public static final OutputStream toOutputStream(final ByteWriteChannel byteWriteChannel) {
        byteWriteChannel.getClass();
        return new OutputStream() { // from class: io.ktor.utils.io.jvm.javaio.BlockingKt.toOutputStream.1
            @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                ym4.m11670C(new BlockingKt$toOutputStream$1$close$1(byteWriteChannel, null));
            }

            @Override // java.io.OutputStream, java.io.Flushable
            public void flush() {
                ym4.m11670C(new BlockingKt$toOutputStream$1$flush$1(byteWriteChannel, null));
            }

            @Override // java.io.OutputStream
            public void write(byte[] bArr, int i, int i2) {
                bArr.getClass();
                ym4.m11670C(new BlockingKt$toOutputStream$1$write$2(byteWriteChannel, bArr, i, i2, null));
            }

            @Override // java.io.OutputStream
            public void write(int i) {
                ym4.m11670C(new BlockingKt$toOutputStream$1$write$1(byteWriteChannel, i, null));
            }
        };
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.jvm.javaio.BlockingKt$toInputStream$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C20971 extends InputStream implements InputStreamRetargetInterface {
        final /* synthetic */ ByteReadChannel $this_toInputStream;

        public C20971(ByteReadChannel byteReadChannel) {
            this.$this_toInputStream = byteReadChannel;
        }

        private final void blockingWait() {
            ym4.m11670C(new BlockingKt$toInputStream$1$blockingWait$1(this.$this_toInputStream, null));
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            ByteReadChannelKt.cancel(this.$this_toInputStream);
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) {
            bArr.getClass();
            if (this.$this_toInputStream.isClosedForRead()) {
                return -1;
            }
            if (this.$this_toInputStream.getReadBuffer().mo4810e()) {
                blockingWait();
            }
            int iMo4806D = this.$this_toInputStream.getReadBuffer().mo4806D(bArr, i, Math.min(ByteReadChannelOperationsKt.getAvailableForRead(this.$this_toInputStream), i2) + i);
            if (iMo4806D >= 0) {
                return iMo4806D;
            }
            return this.$this_toInputStream.isClosedForRead() ? -1 : 0;
        }

        @Override // java.io.InputStream, p008j$.p010io.InputStreamRetargetInterface
        public /* synthetic */ long transferTo(OutputStream outputStream) {
            return DesugarInputStream.transferTo(this, outputStream);
        }

        @Override // java.io.InputStream
        public int read() {
            if (this.$this_toInputStream.isClosedForRead()) {
                return -1;
            }
            if (this.$this_toInputStream.getReadBuffer().mo4810e()) {
                blockingWait();
            }
            if (this.$this_toInputStream.isClosedForRead()) {
                return -1;
            }
            return this.$this_toInputStream.getReadBuffer().readByte() & 255;
        }
    }
}
