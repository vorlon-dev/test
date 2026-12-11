package p000;

import java.lang.reflect.Method;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class cu0 extends bu0 implements rk0 {

    /* JADX INFO: renamed from: b */
    public final Executor f3263b;

    public cu0(Executor executor) {
        Method method;
        this.f3263b = executor;
        Method method2 = b60.f1341a;
        try {
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = executor instanceof ScheduledThreadPoolExecutor ? (ScheduledThreadPoolExecutor) executor : null;
            if (scheduledThreadPoolExecutor != null && (method = b60.f1341a) != null) {
                method.invoke(scheduledThreadPoolExecutor, Boolean.TRUE);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // p000.bu0
    /* JADX INFO: renamed from: Q */
    public final Executor mo1650Q() {
        return this.f3263b;
    }

    @Override // p000.rk0
    /* JADX INFO: renamed from: b */
    public final void mo2794b(long j, C2891uv c2891uv) {
        Executor executor = this.f3263b;
        ScheduledFuture<?> scheduledFutureSchedule = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            eo3 eo3Var = new eo3(1, this, c2891uv);
            fa0 fa0Var = c2891uv.f17265e;
            try {
                scheduledFutureSchedule = scheduledExecutorService.schedule(eo3Var, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationExceptionM11772a = AbstractC3062yw.m11772a("The task was rejected", e);
                f12 f12Var = (f12) fa0Var.get(xp0.f19105d);
                if (f12Var != null) {
                    f12Var.cancel(cancellationExceptionM11772a);
                }
            }
        }
        if (scheduledFutureSchedule != null) {
            c2891uv.m10481u(new C2630ov(scheduledFutureSchedule, 0));
        } else {
            ui0.f17033x.mo2794b(j, c2891uv);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Executor executor = this.f3263b;
        ExecutorService executorService = executor instanceof ExecutorService ? (ExecutorService) executor : null;
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof cu0) && ((cu0) obj).f3263b == this.f3263b;
    }

    public final int hashCode() {
        return System.identityHashCode(this.f3263b);
    }

    @Override // p000.rk0
    /* JADX INFO: renamed from: i */
    public final on0 mo2795i(long j, bf4 bf4Var, fa0 fa0Var) {
        Executor executor = this.f3263b;
        ScheduledFuture<?> scheduledFutureSchedule = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            try {
                scheduledFutureSchedule = scheduledExecutorService.schedule(bf4Var, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationExceptionM11772a = AbstractC3062yw.m11772a("The task was rejected", e);
                f12 f12Var = (f12) fa0Var.get(xp0.f19105d);
                if (f12Var != null) {
                    f12Var.cancel(cancellationExceptionM11772a);
                }
            }
        }
        return scheduledFutureSchedule != null ? new nn0(scheduledFutureSchedule) : ui0.f17033x.mo2795i(j, bf4Var, fa0Var);
    }

    @Override // p000.ha0
    /* JADX INFO: renamed from: o */
    public final void mo1396o(fa0 fa0Var, Runnable runnable) {
        try {
            this.f3263b.execute(runnable);
        } catch (RejectedExecutionException e) {
            CancellationException cancellationExceptionM11772a = AbstractC3062yw.m11772a("The task was rejected", e);
            f12 f12Var = (f12) fa0Var.get(xp0.f19105d);
            if (f12Var != null) {
                f12Var.cancel(cancellationExceptionM11772a);
            }
            kj0 kj0Var = in0.f7320a;
            cj0.f2297b.mo1396o(fa0Var, runnable);
        }
    }

    @Override // p000.ha0
    public final String toString() {
        return this.f3263b.toString();
    }
}
