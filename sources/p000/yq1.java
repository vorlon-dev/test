package p000;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class yq1 implements ListenableFuture {

    /* JADX INFO: renamed from: b */
    public static final yq1 f19927b = new yq1(null);

    /* JADX INFO: renamed from: c */
    public static final f62 f19928c = new f62(yq1.class);

    /* JADX INFO: renamed from: a */
    public final Object f19929a;

    public yq1(Object obj) {
        this.f19929a = obj;
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    /* JADX INFO: renamed from: a */
    public final void mo2193a(Runnable runnable, Executor executor) {
        jd1.m6448t(executor, "Executor was null.");
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            f19928c.m3558a().log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e);
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        return false;
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        timeUnit.getClass();
        return this.f19929a;
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return true;
    }

    public final String toString() {
        return super.toString() + "[status=SUCCESS, result=[" + this.f19929a + "]]";
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.f19929a;
    }
}
