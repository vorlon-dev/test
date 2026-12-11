package p000;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ui0 extends mt0 implements Runnable {
    private static volatile Thread _thread;
    private static volatile int debugStatus;

    /* JADX INFO: renamed from: x */
    public static final ui0 f17033x;

    /* JADX INFO: renamed from: y */
    public static final long f17034y;

    static {
        Long l;
        ui0 ui0Var = new ui0();
        f17033x = ui0Var;
        ui0Var.m4556T(false);
        try {
            l = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l = 1000L;
        }
        f17034y = TimeUnit.MILLISECONDS.toNanos(l.longValue());
    }

    @Override // p000.mt0
    /* JADX INFO: renamed from: W */
    public final void mo7549W(Runnable runnable) {
        if (debugStatus == 4) {
            throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
        }
        super.mo7549W(runnable);
    }

    @Override // p000.mt0
    /* JADX INFO: renamed from: Z */
    public final Thread mo7552Z() {
        Thread thread;
        Thread thread2 = _thread;
        if (thread2 != null) {
            return thread2;
        }
        synchronized (this) {
            thread = _thread;
            if (thread == null) {
                thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
                _thread = thread;
                thread.setContextClassLoader(f17033x.getClass().getClassLoader());
                thread.setDaemon(true);
                thread.start();
            }
        }
        return thread;
    }

    @Override // p000.mt0
    /* JADX INFO: renamed from: b0 */
    public final void mo7554b0(long j, kt0 kt0Var) {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    /* JADX INFO: renamed from: d0 */
    public final synchronized void m10393d0() {
        int i = debugStatus;
        if (i == 2 || i == 3) {
            debugStatus = 3;
            mt0.f10784f.set(this, null);
            mt0.f10785v.set(this, null);
            notifyAll();
        }
    }

    @Override // p000.rk0
    /* JADX INFO: renamed from: i */
    public final on0 mo2795i(long j, bf4 bf4Var, fa0 fa0Var) {
        long j2 = 0;
        if (j > 0) {
            j2 = j >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j;
        }
        if (j2 >= 4611686018427387903L) {
            return hu2.f6807a;
        }
        long jNanoTime = System.nanoTime();
        jt0 jt0Var = new jt0(j2 + jNanoTime, bf4Var);
        m7555c0(jNanoTime, jt0Var);
        return jt0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        cd4.f2185a.set(this);
        try {
            synchronized (this) {
                int i = debugStatus;
                if (i == 2 || i == 3) {
                    _thread = null;
                    m10393d0();
                    if (m7553a0()) {
                        return;
                    }
                    mo7552Z();
                    return;
                }
                debugStatus = 1;
                notifyAll();
                long j = Long.MAX_VALUE;
                while (true) {
                    Thread.interrupted();
                    long jMo4557U = mo4557U();
                    if (jMo4557U == Long.MAX_VALUE) {
                        long jNanoTime = System.nanoTime();
                        if (j == Long.MAX_VALUE) {
                            j = f17034y + jNanoTime;
                        }
                        long j2 = j - jNanoTime;
                        if (j2 <= 0) {
                            _thread = null;
                            m10393d0();
                            if (m7553a0()) {
                                return;
                            }
                            mo7552Z();
                            return;
                        }
                        if (jMo4557U > j2) {
                            jMo4557U = j2;
                        }
                    } else {
                        j = Long.MAX_VALUE;
                    }
                    if (jMo4557U > 0) {
                        int i2 = debugStatus;
                        if (i2 == 2 || i2 == 3) {
                            _thread = null;
                            m10393d0();
                            if (m7553a0()) {
                                return;
                            }
                            mo7552Z();
                            return;
                        }
                        LockSupport.parkNanos(this, jMo4557U);
                    }
                }
            }
        } catch (Throwable th) {
            _thread = null;
            m10393d0();
            if (!m7553a0()) {
                mo7552Z();
            }
            throw th;
        }
    }

    @Override // p000.mt0, p000.ht0
    public final void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }

    @Override // p000.ha0
    public final String toString() {
        return "DefaultExecutor";
    }
}
