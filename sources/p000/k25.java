package p000;

import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class k25 implements Runnable {

    /* JADX INFO: renamed from: a */
    private final TaskCompletionSource f8917a;

    public k25() {
        this.f8917a = null;
    }

    /* JADX INFO: renamed from: a */
    public void mo2140a(Exception exc) {
        TaskCompletionSource taskCompletionSource = this.f8917a;
        if (taskCompletionSource != null) {
            taskCompletionSource.trySetException(exc);
        }
    }

    /* JADX INFO: renamed from: b */
    public abstract void mo2141b();

    /* JADX INFO: renamed from: c */
    public final TaskCompletionSource m6676c() {
        return this.f8917a;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            mo2141b();
        } catch (Exception e) {
            mo2140a(e);
        }
    }

    public k25(TaskCompletionSource taskCompletionSource) {
        this.f8917a = taskCompletionSource;
    }
}
