package p000;

import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class mz1 extends AtomicReference implements Runnable {

    /* JADX INFO: renamed from: a */
    public static final RunnableC2539mv f10891a;

    /* JADX INFO: renamed from: b */
    public static final RunnableC2539mv f10892b;

    static {
        int i = 2;
        f10891a = new RunnableC2539mv(i);
        f10892b = new RunnableC2539mv(i);
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo7598a(Throwable th);

    /* JADX INFO: renamed from: b */
    public abstract void mo7599b(Object obj);

    /* JADX INFO: renamed from: c */
    public final void m7600c() {
        RunnableC2539mv runnableC2539mv = f10892b;
        RunnableC2539mv runnableC2539mv2 = f10891a;
        Runnable runnable = (Runnable) get();
        if (runnable instanceof Thread) {
            lz1 lz1Var = new lz1(this);
            lz1.m7354a(lz1Var, Thread.currentThread());
            if (compareAndSet(runnable, lz1Var)) {
                try {
                    ((Thread) runnable).interrupt();
                } finally {
                    if (((Runnable) getAndSet(runnableC2539mv2)) == runnableC2539mv) {
                        LockSupport.unpark((Thread) runnable);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public abstract boolean mo7601d();

    /* JADX INFO: renamed from: e */
    public abstract Object mo7602e();

    /* JADX INFO: renamed from: f */
    public abstract String mo7603f();

    /* JADX INFO: renamed from: g */
    public final void m7604g(Thread thread) {
        Runnable runnable = (Runnable) get();
        lz1 lz1Var = null;
        boolean z = false;
        int i = 0;
        while (true) {
            boolean z2 = runnable instanceof lz1;
            RunnableC2539mv runnableC2539mv = f10892b;
            if (!z2 && runnable != runnableC2539mv) {
                break;
            }
            if (z2) {
                lz1Var = (lz1) runnable;
            }
            i++;
            if (i <= 1000) {
                Thread.yield();
            } else if (runnable == runnableC2539mv || compareAndSet(runnable, runnableC2539mv)) {
                z = Thread.interrupted() || z;
                LockSupport.park(lz1Var);
            }
            runnable = (Runnable) get();
        }
        if (z) {
            thread.interrupt();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        Thread threadCurrentThread = Thread.currentThread();
        Object objMo7602e = null;
        if (compareAndSet(null, threadCurrentThread)) {
            boolean zMo7601d = mo7601d();
            RunnableC2539mv runnableC2539mv = f10891a;
            if (!zMo7601d) {
                try {
                    objMo7602e = mo7602e();
                } catch (Throwable th) {
                    try {
                        if (th instanceof InterruptedException) {
                            Thread.currentThread().interrupt();
                        }
                        if (!compareAndSet(threadCurrentThread, runnableC2539mv)) {
                            m7604g(threadCurrentThread);
                        }
                        if (zMo7601d) {
                            return;
                        }
                        mo7598a(th);
                        return;
                    } catch (Throwable th2) {
                        if (!compareAndSet(threadCurrentThread, runnableC2539mv)) {
                            m7604g(threadCurrentThread);
                        }
                        if (!zMo7601d) {
                            mo7599b(null);
                        }
                        throw th2;
                    }
                }
            }
            if (!compareAndSet(threadCurrentThread, runnableC2539mv)) {
                m7604g(threadCurrentThread);
            }
            if (zMo7601d) {
                return;
            }
            mo7599b(objMo7602e);
        }
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public final String toString() {
        String str;
        Runnable runnable = (Runnable) get();
        if (runnable == f10891a) {
            str = "running=[DONE]";
        } else if (runnable instanceof lz1) {
            str = "running=[INTERRUPTED]";
        } else if (runnable instanceof Thread) {
            str = "running=[RUNNING ON " + ((Thread) runnable).getName() + "]";
        } else {
            str = "running=[NOT STARTED YET]";
        }
        StringBuilder sbM7641q = n32.m7641q(str, ", ");
        sbM7641q.append(mo7603f());
        return sbM7641q.toString();
    }
}
