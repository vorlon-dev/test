package p000;

import com.google.common.util.concurrent.ListenableFuture;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: lv */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2488lv implements ListenableFuture {

    /* JADX INFO: renamed from: a */
    public final WeakReference f10198a;

    /* JADX INFO: renamed from: b */
    public final C2436kv f10199b = new C2436kv(this);

    public C2488lv(C2387jv c2387jv) {
        this.f10198a = new WeakReference(c2387jv);
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    /* JADX INFO: renamed from: a */
    public final void mo2193a(Runnable runnable, Executor executor) {
        this.f10199b.mo2193a(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        C2387jv c2387jv = (C2387jv) this.f10198a.get();
        boolean zCancel = this.f10199b.cancel(z);
        if (zCancel && c2387jv != null) {
            c2387jv.f8737a = null;
            c2387jv.f8738b = null;
            c2387jv.f8739c.m4406j(null);
        }
        return zCancel;
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.f10199b.get();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f10199b.f6294a instanceof C0456b2;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f10199b.isDone();
    }

    public final String toString() {
        return this.f10199b.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        return this.f10199b.get(j, timeUnit);
    }
}
