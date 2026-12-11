package io.ktor.util;

import io.ktor.utils.p007io.core.ByteReadPacketKt;
import io.ktor.utils.p007io.core.InputKt;
import java.io.InputStream;
import java.io.OutputStream;
import p000.i44;
import p008j$.p010io.DesugarInputStream;
import p008j$.p010io.InputStreamRetargetInterface;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class InputJvmKt {
    public static final InputStream asStream(i44 i44Var) {
        i44Var.getClass();
        return new C20291(i44Var);
    }

    /* JADX INFO: renamed from: io.ktor.util.InputJvmKt$asStream$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C20291 extends InputStream implements InputStreamRetargetInterface {
        final /* synthetic */ i44 $this_asStream;

        public C20291(i44 i44Var) {
            this.$this_asStream = i44Var;
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws Exception {
            this.$this_asStream.close();
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) {
            bArr.getClass();
            if (InputKt.getEndOfInput(this.$this_asStream)) {
                return -1;
            }
            return InputKt.readAvailable(this.$this_asStream, bArr, i, i2);
        }

        @Override // java.io.InputStream
        public long skip(long j) {
            return ByteReadPacketKt.discard(this.$this_asStream, j);
        }

        @Override // java.io.InputStream, p008j$.p010io.InputStreamRetargetInterface
        public /* synthetic */ long transferTo(OutputStream outputStream) {
            return DesugarInputStream.transferTo(this, outputStream);
        }

        @Override // java.io.InputStream
        public int read() {
            if (InputKt.getEndOfInput(this.$this_asStream)) {
                return -1;
            }
            return this.$this_asStream.readByte();
        }
    }
}
