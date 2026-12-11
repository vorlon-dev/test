package p000;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class g66 extends z66 {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f5662b = 0;

    /* JADX INFO: renamed from: a */
    public final ArrayList f5663a;

    public g66(InputStream inputStream, ArrayList arrayList) {
        super(inputStream);
        this.f5663a = arrayList;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        Iterator it = this.f5663a.iterator();
        while (it.hasNext()) {
            if (it.next() != null) {
                xh2.m11303i();
                return;
            }
            try {
                throw null;
            } catch (Throwable unused) {
            }
        }
        super.close();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        int i = ((FilterInputStream) this).in.read();
        if (i != -1) {
            Iterator it = this.f5663a.iterator();
            if (it.hasNext()) {
                it.next().getClass();
                xh2.m11303i();
                return 0;
            }
        }
        return i;
    }

    @Override // p000.z66, java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr) throws IOException {
        int i = ((FilterInputStream) this).in.read(bArr);
        if (i != -1) {
            Iterator it = this.f5663a.iterator();
            if (it.hasNext()) {
                it.next().getClass();
                xh2.m11303i();
                return 0;
            }
        }
        return i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        int i3 = ((FilterInputStream) this).in.read(bArr, i, i2);
        if (i3 != -1) {
            Iterator it = this.f5663a.iterator();
            if (it.hasNext()) {
                it.next().getClass();
                xh2.m11303i();
                return 0;
            }
        }
        return i3;
    }
}
