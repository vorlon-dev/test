package p008j$.nio.file;

import java.io.IOException;
import java.nio.file.DirectoryStream;
import java.util.Iterator;
import java.util.function.Consumer;

/* JADX INFO: renamed from: j$.nio.file.r */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2214r implements DirectoryStream {

    /* JADX INFO: renamed from: a */
    public final DirectoryStream f7783a;

    public C2214r(DirectoryStream directoryStream) {
        this.f7783a = directoryStream;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f7783a.close();
    }

    @Override // java.lang.Iterable
    public final void forEach(Consumer consumer) {
        this.f7783a.forEach(new C2213q(consumer, 0));
    }

    @Override // java.nio.file.DirectoryStream, java.lang.Iterable
    public final Iterator iterator() {
        return new C2219t(this.f7783a.iterator());
    }
}
