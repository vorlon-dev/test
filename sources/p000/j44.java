package p000;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import p008j$.p010io.DesugarInputStream;
import p008j$.p010io.InputStreamRetargetInterface;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class j44 extends InputStream implements InputStreamRetargetInterface {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ l91 f8154a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ i44 f8155b;

    public j44(l91 l91Var, i44 i44Var) {
        this.f8154a = l91Var;
        this.f8155b = i44Var;
    }

    @Override // java.io.InputStream
    public final int available() throws IOException {
        if (!((Boolean) this.f8154a.invoke()).booleanValue()) {
            return (int) Math.min(this.f8155b.mo4808a().f14975c, 2147483647L);
        }
        gu0.m4318i("Underlying source is closed.");
        return 0;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Exception {
        this.f8155b.close();
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        bArr.getClass();
        if (((Boolean) this.f8154a.invoke()).booleanValue()) {
            gu0.m4318i("Underlying source is closed.");
            return 0;
        }
        nz1.m7908g(bArr.length, i, i2);
        return this.f8155b.mo4806D(bArr, i, i2 + i);
    }

    public final String toString() {
        return this.f8155b + ".asInputStream()";
    }

    @Override // java.io.InputStream, p008j$.p010io.InputStreamRetargetInterface
    public /* synthetic */ long transferTo(OutputStream outputStream) {
        return DesugarInputStream.transferTo(this, outputStream);
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        if (!((Boolean) this.f8154a.invoke()).booleanValue()) {
            i44 i44Var = this.f8155b;
            if (i44Var.mo4810e()) {
                return -1;
            }
            return i44Var.readByte() & 255;
        }
        gu0.m4318i("Underlying source is closed.");
        return 0;
    }
}
