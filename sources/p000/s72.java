package p000;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class s72 extends ha0 implements rk0 {

    /* JADX INFO: renamed from: w */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f15229w = AtomicIntegerFieldUpdater.newUpdater(s72.class, "runningWorkers$volatile");

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ rk0 f15230b;

    /* JADX INFO: renamed from: c */
    public final ha0 f15231c;

    /* JADX INFO: renamed from: d */
    public final int f15232d;

    /* JADX INFO: renamed from: e */
    public final String f15233e;

    /* JADX INFO: renamed from: f */
    public final db2 f15234f;
    private volatile /* synthetic */ int runningWorkers$volatile;

    /* JADX INFO: renamed from: v */
    public final Object f15235v;

    /* JADX WARN: Multi-variable type inference failed */
    public s72(ha0 ha0Var, int i, String str) {
        rk0 rk0Var = ha0Var instanceof rk0 ? (rk0) ha0Var : null;
        this.f15230b = rk0Var == null ? vi0.f17710a : rk0Var;
        this.f15231c = ha0Var;
        this.f15232d = i;
        this.f15233e = str;
        this.f15234f = new db2();
        this.f15235v = new Object();
    }

    /* JADX INFO: renamed from: Q */
    public final Runnable m9751Q() {
        while (true) {
            Runnable runnable = (Runnable) this.f15234f.m2959d();
            if (runnable != null) {
                return runnable;
            }
            synchronized (this.f15235v) {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f15229w;
                atomicIntegerFieldUpdater.decrementAndGet(this);
                if (this.f15234f.m2958c() == 0) {
                    return null;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
            }
        }
    }

    /* JADX INFO: renamed from: S */
    public final boolean m9752S() {
        synchronized (this.f15235v) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f15229w;
            if (atomicIntegerFieldUpdater.get(this) >= this.f15232d) {
                return false;
            }
            atomicIntegerFieldUpdater.incrementAndGet(this);
            return true;
        }
    }

    @Override // p000.rk0
    /* JADX INFO: renamed from: b */
    public final void mo2794b(long j, C2891uv c2891uv) {
        this.f15230b.mo2794b(j, c2891uv);
    }

    @Override // p000.rk0
    /* JADX INFO: renamed from: i */
    public final on0 mo2795i(long j, bf4 bf4Var, fa0 fa0Var) {
        return this.f15230b.mo2795i(j, bf4Var, fa0Var);
    }

    @Override // p000.ha0
    /* JADX INFO: renamed from: o */
    public final void mo1396o(fa0 fa0Var, Runnable runnable) {
        Runnable runnableM9751Q;
        this.f15234f.m2956a(runnable);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f15229w;
        if (atomicIntegerFieldUpdater.get(this) >= this.f15232d || !m9752S() || (runnableM9751Q = m9751Q()) == null) {
            return;
        }
        try {
            oq4.m8573M(this.f15231c, this, new t45(25, this, runnableM9751Q));
        } catch (Throwable th) {
            atomicIntegerFieldUpdater.decrementAndGet(this);
            throw th;
        }
    }

    @Override // p000.ha0
    /* JADX INFO: renamed from: p */
    public final void mo1984p(fa0 fa0Var, Runnable runnable) {
        Runnable runnableM9751Q;
        this.f15234f.m2956a(runnable);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f15229w;
        if (atomicIntegerFieldUpdater.get(this) >= this.f15232d || !m9752S() || (runnableM9751Q = m9751Q()) == null) {
            return;
        }
        try {
            this.f15231c.mo1984p(this, new t45(25, this, runnableM9751Q));
        } catch (Throwable th) {
            atomicIntegerFieldUpdater.decrementAndGet(this);
            throw th;
        }
    }

    @Override // p000.ha0
    public final String toString() {
        String str = this.f15233e;
        if (str != null) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.f15231c);
        sb.append(".limitedParallelism(");
        return ba0.m1378q(sb, this.f15232d, ')');
    }
}
