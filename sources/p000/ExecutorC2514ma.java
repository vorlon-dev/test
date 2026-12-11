package p000;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: ma */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ExecutorC2514ma implements Executor {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f10426a;

    /* JADX INFO: renamed from: b */
    public final ArrayDeque f10427b;

    /* JADX INFO: renamed from: c */
    public Runnable f10428c;

    /* JADX INFO: renamed from: d */
    public final Object f10429d;

    /* JADX INFO: renamed from: e */
    public final Executor f10430e;

    public ExecutorC2514ma(Executor executor) {
        this.f10426a = 1;
        this.f10430e = executor;
        this.f10427b = new ArrayDeque();
        this.f10429d = new Object();
    }

    /* JADX INFO: renamed from: a */
    public final void m7434a() {
        switch (this.f10426a) {
            case 0:
                synchronized (this.f10429d) {
                    try {
                        Runnable runnable = (Runnable) this.f10427b.poll();
                        this.f10428c = runnable;
                        if (runnable != null) {
                            ((wm0) this.f10430e).execute(runnable);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return;
            default:
                Runnable runnable2 = (Runnable) this.f10427b.poll();
                this.f10428c = runnable2;
                if (runnable2 != null) {
                    this.f10430e.execute(runnable2);
                    return;
                }
                return;
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f10426a) {
            case 0:
                synchronized (this.f10429d) {
                    try {
                        this.f10427b.add(new RunnableC2780s6(5, this, runnable));
                        if (this.f10428c == null) {
                            m7434a();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return;
            default:
                synchronized (this.f10429d) {
                    try {
                        this.f10427b.add(new eo3(8, this, runnable));
                        if (this.f10428c == null) {
                            m7434a();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return;
        }
    }

    public ExecutorC2514ma(wm0 wm0Var) {
        this.f10426a = 0;
        this.f10429d = new Object();
        this.f10427b = new ArrayDeque();
        this.f10430e = wm0Var;
    }
}
