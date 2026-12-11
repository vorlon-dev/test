package p000;

import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class au5 extends lv5 {

    /* JADX INFO: renamed from: z */
    public static final AtomicLong f1102z = new AtomicLong(Long.MIN_VALUE);

    /* JADX INFO: renamed from: c */
    public xt5 f1103c;

    /* JADX INFO: renamed from: d */
    public xt5 f1104d;

    /* JADX INFO: renamed from: e */
    public final PriorityBlockingQueue f1105e;

    /* JADX INFO: renamed from: f */
    public final LinkedBlockingQueue f1106f;

    /* JADX INFO: renamed from: v */
    public final ut5 f1107v;

    /* JADX INFO: renamed from: w */
    public final ut5 f1108w;

    /* JADX INFO: renamed from: x */
    public final Object f1109x;

    /* JADX INFO: renamed from: y */
    public final Semaphore f1110y;

    public au5(gu5 gu5Var) {
        super(gu5Var);
        this.f1109x = new Object();
        this.f1110y = new Semaphore(2);
        this.f1105e = new PriorityBlockingQueue();
        this.f1106f = new LinkedBlockingQueue();
        this.f1107v = new ut5(this, "Thread death: Uncaught exception on worker thread");
        this.f1108w = new ut5(this, "Thread death: Uncaught exception on network thread");
    }

    @Override // p000.xj0
    /* JADX INFO: renamed from: N */
    public final void mo1242N() {
        if (Thread.currentThread() == this.f1103c) {
            return;
        }
        C0522cg.m1953m("Call expected from worker thread");
    }

    @Override // p000.lv5
    /* JADX INFO: renamed from: P */
    public final boolean mo1243P() {
        return false;
    }

    /* JADX INFO: renamed from: S */
    public final void m1244S() {
        if (Thread.currentThread() == this.f1104d) {
            return;
        }
        C0522cg.m1953m("Call expected from network thread");
    }

    /* JADX INFO: renamed from: T */
    public final void m1245T() {
        if (Thread.currentThread() != this.f1103c) {
            return;
        }
        C0522cg.m1953m("Call not expected from worker thread");
    }

    /* JADX INFO: renamed from: U */
    public final boolean m1246U() {
        return Thread.currentThread() == this.f1103c;
    }

    /* JADX INFO: renamed from: V */
    public final vt5 m1247V(Callable callable) {
        m7308Q();
        vt5 vt5Var = new vt5(this, callable, false);
        if (Thread.currentThread() != this.f1103c) {
            m1253b0(vt5Var);
            return vt5Var;
        }
        if (!this.f1105e.isEmpty()) {
            cs5 cs5Var = ((gu5) this.f19021a).f6170f;
            gu5.m4323m(cs5Var);
            cs5Var.f3251x.m12035a("Callable skipped the worker queue.");
        }
        vt5Var.run();
        return vt5Var;
    }

    /* JADX INFO: renamed from: W */
    public final vt5 m1248W(Callable callable) {
        m7308Q();
        vt5 vt5Var = new vt5(this, callable, true);
        if (Thread.currentThread() == this.f1103c) {
            vt5Var.run();
            return vt5Var;
        }
        m1253b0(vt5Var);
        return vt5Var;
    }

    /* JADX INFO: renamed from: X */
    public final void m1249X(Runnable runnable) {
        m7308Q();
        lh0.m7228k(runnable);
        m1253b0(new vt5(this, runnable, false, "Task exception on worker thread"));
    }

    /* JADX INFO: renamed from: Y */
    public final Object m1250Y(AtomicReference atomicReference, long j, String str, Runnable runnable) {
        synchronized (atomicReference) {
            au5 au5Var = ((gu5) this.f19021a).f6171v;
            gu5.m4323m(au5Var);
            au5Var.m1249X(runnable);
            try {
                atomicReference.wait(j);
            } catch (InterruptedException unused) {
                cs5 cs5Var = ((gu5) this.f19021a).f6170f;
                gu5.m4323m(cs5Var);
                zr5 zr5Var = cs5Var.f3251x;
                StringBuilder sb = new StringBuilder(str.length() + 24);
                sb.append("Interrupted waiting for ");
                sb.append(str);
                zr5Var.m12035a(sb.toString());
                return null;
            }
        }
        Object obj = atomicReference.get();
        if (obj == null) {
            cs5 cs5Var2 = ((gu5) this.f19021a).f6170f;
            gu5.m4323m(cs5Var2);
            cs5Var2.f3251x.m12035a("Timed out waiting for ".concat(str));
        }
        return obj;
    }

    /* JADX INFO: renamed from: Z */
    public final void m1251Z(Runnable runnable) {
        m7308Q();
        m1253b0(new vt5(this, runnable, true, "Task exception on worker thread"));
    }

    /* JADX INFO: renamed from: a0 */
    public final void m1252a0(Runnable runnable) {
        m7308Q();
        vt5 vt5Var = new vt5(this, runnable, false, "Task exception on network thread");
        synchronized (this.f1109x) {
            try {
                LinkedBlockingQueue linkedBlockingQueue = this.f1106f;
                linkedBlockingQueue.add(vt5Var);
                xt5 xt5Var = this.f1104d;
                if (xt5Var == null) {
                    xt5 xt5Var2 = new xt5(this, "Measurement Network", linkedBlockingQueue);
                    this.f1104d = xt5Var2;
                    xt5Var2.setUncaughtExceptionHandler(this.f1108w);
                    this.f1104d.start();
                } else {
                    Object obj = xt5Var.f19174a;
                    synchronized (obj) {
                        obj.notifyAll();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b0 */
    public final void m1253b0(vt5 vt5Var) {
        synchronized (this.f1109x) {
            try {
                PriorityBlockingQueue priorityBlockingQueue = this.f1105e;
                priorityBlockingQueue.add(vt5Var);
                xt5 xt5Var = this.f1103c;
                if (xt5Var == null) {
                    xt5 xt5Var2 = new xt5(this, "Measurement Worker", priorityBlockingQueue);
                    this.f1103c = xt5Var2;
                    xt5Var2.setUncaughtExceptionHandler(this.f1107v);
                    this.f1103c.start();
                } else {
                    Object obj = xt5Var.f19174a;
                    synchronized (obj) {
                        obj.notifyAll();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
