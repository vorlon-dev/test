package p000;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class mu0 extends iu0 {
    public mu0(InputStream inputStream) {
        super(inputStream);
        if (inputStream.markSupported()) {
            this.f7530a.mark(Integer.MAX_VALUE);
        } else {
            C0522cg.m1952l("Cannot create SeekableByteOrderedDataInputStream with stream that does not support mark/reset");
            throw null;
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m7569i(long j) throws IOException {
        int i = this.f7531b;
        if (i > j) {
            this.f7531b = 0;
            this.f7530a.reset();
        } else {
            j -= (long) i;
        }
        m5750b((int) j);
    }

    public mu0(byte[] bArr) {
        super(bArr);
        this.f7530a.mark(Integer.MAX_VALUE);
    }
}
