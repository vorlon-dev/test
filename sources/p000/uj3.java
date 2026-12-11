package p000;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import p008j$.p010io.DesugarInputStream;
import p008j$.p010io.InputStreamRetargetInterface;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class uj3 extends InputStream implements InputStreamRetargetInterface {

    /* JADX INFO: renamed from: a */
    public int f17043a;

    /* JADX INFO: renamed from: b */
    public int f17044b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ wj3 f17045c;

    public uj3(wj3 wj3Var, tj3 tj3Var) {
        this.f17045c = wj3Var;
        this.f17043a = wj3Var.m11036V(tj3Var.f16147b + 4);
        this.f17044b = tj3Var.f16148c;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        if (bArr == null) {
            C0522cg.m1954n("buffer");
            return 0;
        }
        if ((i | i2) < 0 || i2 > bArr.length - i) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int i3 = this.f17044b;
        if (i3 <= 0) {
            return -1;
        }
        if (i2 > i3) {
            i2 = i3;
        }
        int i4 = this.f17043a;
        wj3 wj3Var = this.f17045c;
        wj3Var.m11033S(i4, bArr, i, i2);
        this.f17043a = wj3Var.m11036V(this.f17043a + i2);
        this.f17044b -= i2;
        return i2;
    }

    @Override // java.io.InputStream, p008j$.p010io.InputStreamRetargetInterface
    public /* synthetic */ long transferTo(OutputStream outputStream) {
        return DesugarInputStream.transferTo(this, outputStream);
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        wj3 wj3Var = this.f17045c;
        RandomAccessFile randomAccessFile = wj3Var.f18390a;
        if (this.f17044b == 0) {
            return -1;
        }
        randomAccessFile.seek(this.f17043a);
        int i = randomAccessFile.read();
        this.f17043a = wj3Var.m11036V(this.f17043a + 1);
        this.f17044b--;
        return i;
    }
}
