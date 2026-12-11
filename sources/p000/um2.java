package p000;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class um2 extends rm2 implements ScheduledExecutorService {

    /* JADX INFO: renamed from: b */
    public final ScheduledExecutorService f17078b;

    public um2(ScheduledExecutorService scheduledExecutorService) {
        super(scheduledExecutorService);
        this.f17078b = scheduledExecutorService;
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        ql4 ql4Var = new ql4(Executors.callable(runnable, null));
        return new sm2(ql4Var, this.f17078b.schedule(ql4Var, j, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        tm2 tm2Var = new tm2(runnable);
        return new sm2(tm2Var, this.f17078b.scheduleAtFixedRate(tm2Var, j, j2, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        tm2 tm2Var = new tm2(runnable);
        return new sm2(tm2Var, this.f17078b.scheduleWithFixedDelay(tm2Var, j, j2, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture schedule(Callable callable, long j, TimeUnit timeUnit) {
        ql4 ql4Var = new ql4(callable);
        return new sm2(ql4Var, this.f17078b.schedule(ql4Var, j, timeUnit));
    }
}
