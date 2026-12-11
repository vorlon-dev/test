package p000;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import p008j$.p010io.DesugarInputStream;
import p008j$.p010io.InputStreamRetargetInterface;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class kk2 extends FilterInputStream implements InputStreamRetargetInterface {

    /* JADX INFO: renamed from: a */
    public final int f9303a;

    /* JADX INFO: renamed from: b */
    public final h64 f9304b;

    /* JADX INFO: renamed from: c */
    public long f9305c;

    /* JADX INFO: renamed from: d */
    public long f9306d;

    /* JADX INFO: renamed from: e */
    public long f9307e;

    public kk2(InputStream inputStream, int i, h64 h64Var) {
        super(inputStream);
        this.f9307e = -1L;
        this.f9303a = i;
        this.f9304b = h64Var;
    }

    /* JADX INFO: renamed from: b */
    public final void m6852b() {
        long j = this.f9306d;
        long j2 = this.f9305c;
        if (j > j2) {
            long j3 = j - j2;
            for (nz1 nz1Var : this.f9304b.f6392a) {
                nz1Var.mo7426w(j3);
            }
            this.f9305c = this.f9306d;
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m6853i() {
        long j = this.f9306d;
        int i = this.f9303a;
        if (j <= i) {
            return;
        }
        throw j64.f8223k.m6334h("Decompressed gRPC message exceeds maximum size " + i).m6330a();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void mark(int i) {
        ((FilterInputStream) this).in.mark(i);
        this.f9307e = this.f9306d;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        int i = ((FilterInputStream) this).in.read();
        if (i != -1) {
            this.f9306d++;
        }
        m6853i();
        m6852b();
        return i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void reset() {
        if (!((FilterInputStream) this).in.markSupported()) {
            throw new IOException("Mark not supported");
        }
        if (this.f9307e == -1) {
            throw new IOException("Mark not set");
        }
        ((FilterInputStream) this).in.reset();
        this.f9306d = this.f9307e;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long j) throws IOException {
        long jSkip = ((FilterInputStream) this).in.skip(j);
        this.f9306d += jSkip;
        m6853i();
        m6852b();
        return jSkip;
    }

    @Override // java.io.InputStream, p008j$.p010io.InputStreamRetargetInterface
    public /* synthetic */ long transferTo(OutputStream outputStream) {
        return DesugarInputStream.transferTo(this, outputStream);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        int i3 = ((FilterInputStream) this).in.read(bArr, i, i2);
        if (i3 != -1) {
            this.f9306d += (long) i3;
        }
        m6853i();
        m6852b();
        return i3;
    }
}
