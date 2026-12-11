package p000;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class kj0 extends bu0 {

    /* JADX INFO: renamed from: c */
    public static final kj0 f9262c;

    /* JADX INFO: renamed from: b */
    public pa0 f9263b;

    static {
        int i = qc4.f14076c;
        int i2 = qc4.f14077d;
        long j = qc4.f14078e;
        String str = qc4.f14074a;
        kj0 kj0Var = new kj0();
        kj0Var.f9263b = new pa0(i, i2, j, str);
        f9262c = kj0Var;
    }

    @Override // p000.bu0
    /* JADX INFO: renamed from: Q */
    public final Executor mo1650Q() {
        return this.f9263b;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // p000.ha0
    /* JADX INFO: renamed from: o */
    public final void mo1396o(fa0 fa0Var, Runnable runnable) {
        pa0.m8809o(this.f9263b, runnable, 6);
    }

    @Override // p000.ha0
    /* JADX INFO: renamed from: p */
    public final void mo1984p(fa0 fa0Var, Runnable runnable) {
        pa0.m8809o(this.f9263b, runnable, 2);
    }

    @Override // p000.ha0
    public final String toString() {
        return "Dispatchers.Default";
    }
}
