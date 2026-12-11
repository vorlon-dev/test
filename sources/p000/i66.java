package p000;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class i66 extends a76 {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f7016b = 0;

    /* JADX INFO: renamed from: a */
    public final ArrayList f7017a;

    public i66(OutputStream outputStream, ArrayList arrayList) {
        super(outputStream);
        this.f7017a = arrayList;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        Iterator it = this.f7017a.iterator();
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

    @Override // p000.a76, java.io.FilterOutputStream, java.io.OutputStream
    public final void write(byte[] bArr) throws IOException {
        ((FilterOutputStream) this).out.write(bArr);
        Iterator it = this.f7017a.iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                xh2.m11303i();
            } else {
                int length = bArr.length;
                throw null;
            }
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(int i) throws IOException {
        ((FilterOutputStream) this).out.write(i);
        Iterator it = this.f7017a.iterator();
        if (it.hasNext()) {
            it.next().getClass();
            xh2.m11303i();
        }
    }

    @Override // p000.a76, java.io.FilterOutputStream, java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) throws IOException {
        ((FilterOutputStream) this).out.write(bArr, i, i2);
        Iterator it = this.f7017a.iterator();
        if (it.hasNext()) {
            it.next().getClass();
            xh2.m11303i();
        }
    }
}
