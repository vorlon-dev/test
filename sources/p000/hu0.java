package p000;

import android.media.MediaDataSource;
import java.io.DataInputStream;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class hu0 extends MediaDataSource {

    /* JADX INFO: renamed from: a */
    public long f6803a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ mu0 f6804b;

    public hu0(mu0 mu0Var) {
        this.f6804b = mu0Var;
    }

    @Override // android.media.MediaDataSource
    public final long getSize() {
        return -1L;
    }

    @Override // android.media.MediaDataSource
    public final int readAt(long j, byte[] bArr, int i, int i2) {
        mu0 mu0Var = this.f6804b;
        DataInputStream dataInputStream = mu0Var.f7530a;
        if (i2 == 0) {
            return 0;
        }
        if (j >= 0) {
            try {
                long j2 = this.f6803a;
                if (j2 != j) {
                    if (j2 < 0 || j < j2 + ((long) dataInputStream.available())) {
                        mu0Var.m7569i(j);
                        this.f6803a = j;
                    }
                }
                if (i2 > dataInputStream.available()) {
                    i2 = dataInputStream.available();
                }
                int i3 = mu0Var.read(bArr, i, i2);
                if (i3 >= 0) {
                    this.f6803a += (long) i3;
                    return i3;
                }
            } catch (IOException unused) {
            }
            this.f6803a = -1L;
            return -1;
        }
        return -1;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
