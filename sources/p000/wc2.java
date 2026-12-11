package p000;

import android.util.Log;
import java.io.Writer;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class wc2 extends Writer {

    /* JADX INFO: renamed from: b */
    public final StringBuilder f18225b = new StringBuilder(128);

    /* JADX INFO: renamed from: a */
    public final String f18224a = "FragmentManager";

    /* JADX INFO: renamed from: b */
    public final void m10978b() {
        StringBuilder sb = this.f18225b;
        if (sb.length() > 0) {
            Log.d(this.f18224a, sb.toString());
            sb.delete(0, sb.length());
        }
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        m10978b();
    }

    @Override // java.io.Writer, java.io.Flushable
    public final void flush() {
        m10978b();
    }

    @Override // java.io.Writer
    public final void write(char[] cArr, int i, int i2) {
        for (int i3 = 0; i3 < i2; i3++) {
            char c = cArr[i + i3];
            if (c == '\n') {
                m10978b();
            } else {
                this.f18225b.append(c);
            }
        }
    }
}
