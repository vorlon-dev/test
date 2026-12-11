package p000;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class cj0 extends bu0 implements Executor {

    /* JADX INFO: renamed from: b */
    public static final cj0 f2297b = new cj0();

    /* JADX INFO: renamed from: c */
    public static final ha0 f2298c;

    static {
        lo4 lo4Var = lo4.f10114b;
        int i = rb4.f14688a;
        if (64 >= i) {
            i = 64;
        }
        f2298c = lo4Var.mo1983L(nz1.m7894J(i, 12, "kotlinx.coroutines.io.parallelism"), null);
    }

    @Override // p000.ha0
    /* JADX INFO: renamed from: L */
    public final ha0 mo1983L(int i, String str) {
        return lo4.f10114b.mo1983L(i, null);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        mo1396o(jr0.f8629a, runnable);
    }

    @Override // p000.ha0
    /* JADX INFO: renamed from: o */
    public final void mo1396o(fa0 fa0Var, Runnable runnable) {
        f2298c.mo1396o(fa0Var, runnable);
    }

    @Override // p000.ha0
    /* JADX INFO: renamed from: p */
    public final void mo1984p(fa0 fa0Var, Runnable runnable) {
        f2298c.mo1984p(fa0Var, runnable);
    }

    @Override // p000.ha0
    public final String toString() {
        return "Dispatchers.IO";
    }

    @Override // p000.bu0
    /* JADX INFO: renamed from: Q */
    public final Executor mo1650Q() {
        return this;
    }
}
