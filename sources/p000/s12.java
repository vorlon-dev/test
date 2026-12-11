package p000;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class s12 implements ListenableFuture {

    /* JADX INFO: renamed from: a */
    public final b04 f15121a = new b04();

    public s12(h12 h12Var) {
        h12Var.invokeOnCompletion(new bk0(this, 1));
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    /* JADX INFO: renamed from: a */
    public final void mo2193a(Runnable runnable, Executor executor) {
        this.f15121a.mo2193a(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        return this.f15121a.cancel(z);
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.f15121a.get();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f15121a.f17384a instanceof C3068z;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f15121a.isDone();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        return this.f15121a.get(j, timeUnit);
    }
}
