package p000;

import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class xb6 implements Runnable, Closeable {

    /* JADX INFO: renamed from: a */
    public nc6 f18881a;

    /* JADX INFO: renamed from: b */
    public final boolean f18882b = g36.m4039z(Thread.currentThread());

    /* JADX INFO: renamed from: c */
    public boolean f18883c;

    /* JADX INFO: renamed from: d */
    public boolean f18884d;

    /* JADX INFO: renamed from: e */
    public final boolean f18885e;

    public xb6(nc6 nc6Var, boolean z) {
        this.f18885e = false;
        this.f18881a = nc6Var;
        this.f18885e = z;
    }

    /* JADX INFO: renamed from: b */
    public final void m11244b(AbstractC2856u0 abstractC2856u0) {
        if (this.f18883c) {
            C0522cg.m1953m("Span was already closed. Did you attach it to a future after calling Tracer.endSpan()?");
        } else if (this.f18884d) {
            C0522cg.m1953m("Signal is already attached to future");
        } else {
            this.f18884d = true;
            abstractC2856u0.mo2193a(this, vm0.f17763a);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        nc6 nc6Var = this.f18881a;
        try {
            this.f18881a = null;
            boolean z = this.f18884d;
            if (!z) {
                if (this.f18883c) {
                    throw new IllegalStateException("Span was already closed!");
                }
                this.f18883c = true;
                if (this.f18882b && !z) {
                    g36.m4039z(Thread.currentThread());
                }
            }
            if (nc6Var != null) {
                ((pa6) nc6Var).close();
            }
            if (this.f18885e) {
                fb6.m3592b(fb6.m3593c(), ub6.f16881v);
            }
        } catch (Throwable th) {
            if (nc6Var != null) {
                try {
                    ((pa6) nc6Var).close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        if (this.f18883c || !(z = this.f18884d)) {
            g36.m4012A().post(RunnableC2539mv.f10817d);
            return;
        }
        this.f18883c = true;
        if (!this.f18882b || z) {
            return;
        }
        g36.m4039z(Thread.currentThread());
    }
}
