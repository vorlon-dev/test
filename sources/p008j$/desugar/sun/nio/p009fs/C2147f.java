package p008j$.desugar.sun.nio.p009fs;

import java.io.IOException;
import java.nio.channels.FileLock;

/* JADX INFO: renamed from: j$.desugar.sun.nio.fs.f */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2147f extends FileLock {

    /* JADX INFO: renamed from: a */
    public final FileLock f7698a;

    public C2147f(FileLock fileLock, C2146e c2146e) {
        super(c2146e, fileLock.position(), fileLock.size(), fileLock.isShared());
        this.f7698a = fileLock;
    }

    @Override // java.nio.channels.FileLock
    public final boolean isValid() {
        return this.f7698a.isValid();
    }

    @Override // java.nio.channels.FileLock
    public final void release() throws IOException {
        this.f7698a.release();
    }
}
