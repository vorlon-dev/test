package p000;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import p008j$.p010io.DesugarInputStream;
import p008j$.p010io.InputStreamRetargetInterface;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class fl3 extends InputStream implements g52, InputStreamRetargetInterface {

    /* JADX INFO: renamed from: a */
    public AbstractC0004a2 f5124a;

    @Override // java.io.InputStream
    public final int available() {
        return this.f5124a.mo113T();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f5124a.close();
    }

    @Override // java.io.InputStream
    public final void mark(int i) {
        this.f5124a.mo117i();
    }

    @Override // java.io.InputStream
    public final boolean markSupported() {
        return this.f5124a.mo118o();
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) {
        AbstractC0004a2 abstractC0004a2 = this.f5124a;
        if (abstractC0004a2.mo113T() == 0) {
            return -1;
        }
        int iMin = Math.min(abstractC0004a2.mo113T(), i2);
        abstractC0004a2.mo111Q(bArr, i, iMin);
        return iMin;
    }

    @Override // java.io.InputStream
    public final void reset() {
        this.f5124a.mo114U();
    }

    @Override // java.io.InputStream
    public final long skip(long j) {
        AbstractC0004a2 abstractC0004a2 = this.f5124a;
        int iMin = (int) Math.min(abstractC0004a2.mo113T(), j);
        abstractC0004a2.mo115V(iMin);
        return iMin;
    }

    @Override // java.io.InputStream, p008j$.p010io.InputStreamRetargetInterface
    public /* synthetic */ long transferTo(OutputStream outputStream) {
        return DesugarInputStream.transferTo(this, outputStream);
    }

    @Override // java.io.InputStream
    public final int read() {
        AbstractC0004a2 abstractC0004a2 = this.f5124a;
        if (abstractC0004a2.mo113T() == 0) {
            return -1;
        }
        return abstractC0004a2.mo112S();
    }
}
