package p000;

import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class e85 implements Closeable {

    /* JADX INFO: renamed from: b */
    public static final mw0 f4150b = new mw0(2);

    /* JADX INFO: renamed from: a */
    public int f4151a;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        int i = this.f4151a;
        if (i > 0) {
            this.f4151a = i - 1;
        } else {
            C0522cg.m1948h("Mismatched calls to RecursionDepth (possible error in core library)");
        }
    }
}
