package p000;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Delayed;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class sm2 extends e61 implements ScheduledFuture, ListenableFuture, Future {

    /* JADX INFO: renamed from: a */
    public final AbstractC2856u0 f15582a;

    /* JADX INFO: renamed from: b */
    public final ScheduledFuture f15583b;

    public sm2(AbstractC2856u0 abstractC2856u0, ScheduledFuture scheduledFuture) {
        this.f15582a = abstractC2856u0;
        this.f15583b = scheduledFuture;
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    /* JADX INFO: renamed from: a */
    public final void mo2193a(Runnable runnable, Executor executor) {
        this.f15582a.mo2193a(runnable, executor);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m9874b(boolean z) {
        return this.f15582a.cancel(z);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        boolean zM9874b = m9874b(z);
        if (zM9874b) {
            this.f15583b.cancel(z);
        }
        return zM9874b;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Delayed delayed) {
        return this.f15583b.compareTo(delayed);
    }

    @Override // p000.e61
    public final Object delegate() {
        return this.f15582a;
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.f15582a.get();
    }

    @Override // java.util.concurrent.Delayed
    public final long getDelay(TimeUnit timeUnit) {
        return this.f15583b.getDelay(timeUnit);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f15582a.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f15582a.isDone();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        return this.f15582a.get(j, timeUnit);
    }
}
