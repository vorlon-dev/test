package p000;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class nx3 implements Executor, Runnable {

    /* JADX INFO: renamed from: d */
    public static final Logger f11437d = Logger.getLogger(nx3.class.getName());

    /* JADX INFO: renamed from: e */
    public static final tx3 f11438e;

    /* JADX INFO: renamed from: a */
    public final Executor f11439a;

    /* JADX INFO: renamed from: b */
    public final ConcurrentLinkedQueue f11440b = new ConcurrentLinkedQueue();

    /* JADX INFO: renamed from: c */
    public volatile int f11441c = 0;

    static {
        tx3 mx3Var;
        try {
            mx3Var = new lx3(AtomicIntegerFieldUpdater.newUpdater(nx3.class, "c"));
        } catch (Throwable th) {
            f11437d.log(Level.SEVERE, "FieldUpdaterAtomicHelper failed", th);
            mx3Var = new mx3();
        }
        f11438e = mx3Var;
    }

    public nx3(Executor executor) {
        jd1.m6448t(executor, "'executor' must not be null.");
        this.f11439a = executor;
    }

    /* JADX INFO: renamed from: a */
    public final void m7887a(Runnable runnable) {
        tx3 tx3Var = f11438e;
        if (tx3Var.mo7317A(this)) {
            try {
                this.f11439a.execute(this);
            } catch (Throwable th) {
                if (runnable != null) {
                    this.f11440b.remove(runnable);
                }
                tx3Var.mo7318B(this);
                throw th;
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        jd1.m6448t(runnable, "'r' must not be null.");
        this.f11440b.add(runnable);
        m7887a(runnable);
    }

    @Override // java.lang.Runnable
    public final void run() {
        tx3 tx3Var = f11438e;
        ConcurrentLinkedQueue concurrentLinkedQueue = this.f11440b;
        while (true) {
            try {
                Runnable runnable = (Runnable) concurrentLinkedQueue.poll();
                if (runnable == null) {
                    break;
                }
                try {
                    runnable.run();
                } catch (RuntimeException e) {
                    f11437d.log(Level.SEVERE, "Exception while executing runnable " + runnable, (Throwable) e);
                }
            } catch (Throwable th) {
                tx3Var.mo7318B(this);
                throw th;
            }
        }
        tx3Var.mo7318B(this);
        if (concurrentLinkedQueue.isEmpty()) {
            return;
        }
        m7887a(null);
    }
}
