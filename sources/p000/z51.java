package p000;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class z51 extends w31 {

    /* JADX INFO: renamed from: x */
    public final ListenableFuture f20320x;

    public z51(ListenableFuture listenableFuture) {
        this.f20320x = listenableFuture;
    }

    @Override // p000.AbstractC2856u0, com.google.common.util.concurrent.ListenableFuture
    /* JADX INFO: renamed from: a */
    public final void mo2193a(Runnable runnable, Executor executor) {
        this.f20320x.mo2193a(runnable, executor);
    }

    @Override // p000.AbstractC2856u0, java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        return this.f20320x.cancel(z);
    }

    @Override // p000.AbstractC2856u0, java.util.concurrent.Future
    public final Object get() {
        return this.f20320x.get();
    }

    @Override // p000.AbstractC2856u0, java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f20320x.isCancelled();
    }

    @Override // p000.AbstractC2856u0, java.util.concurrent.Future
    public final boolean isDone() {
        return this.f20320x.isDone();
    }

    @Override // p000.AbstractC2856u0
    public final String toString() {
        return this.f20320x.toString();
    }

    @Override // p000.AbstractC2856u0, java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        return this.f20320x.get(j, timeUnit);
    }
}
