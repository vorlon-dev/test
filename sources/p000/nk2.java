package p000;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class nk2 extends OutputStream {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f11209a = 1;

    /* JADX INFO: renamed from: b */
    public final Object f11210b;

    public nk2(FileOutputStream fileOutputStream) {
        this.f11210b = fileOutputStream;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        switch (this.f11209a) {
            case 1:
                break;
            default:
                super.close();
                break;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        switch (this.f11209a) {
            case 1:
                ((FileOutputStream) this.f11210b).flush();
                break;
            default:
                super.flush();
                break;
        }
    }

    @Override // java.io.OutputStream
    public final void write(int i) throws IOException {
        switch (this.f11209a) {
            case 0:
                write(new byte[]{(byte) i}, 0, 1);
                break;
            default:
                ((FileOutputStream) this.f11210b).write(i);
                break;
        }
    }

    public nk2(ok2 ok2Var) {
        this.f11210b = ok2Var;
    }

    /* JADX INFO: renamed from: b */
    private final void m7762b() {
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        switch (this.f11209a) {
            case 1:
                bArr.getClass();
                ((FileOutputStream) this.f11210b).write(bArr);
                break;
            default:
                super.write(bArr);
                break;
        }
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this.f11209a;
        Object obj = this.f11210b;
        switch (i3) {
            case 0:
                ((ok2) obj).m8159g(bArr, i, i2);
                break;
            default:
                bArr.getClass();
                ((FileOutputStream) obj).write(bArr, i, i2);
                break;
        }
    }
}
