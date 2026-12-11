package p000;

import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class m25 extends k25 {

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ TaskCompletionSource f10321v;

    /* JADX INFO: renamed from: w */
    public final /* synthetic */ k25 f10322w;

    /* JADX INFO: renamed from: x */
    public final /* synthetic */ p15 f10323x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m25(p15 p15Var, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, k25 k25Var) {
        super(taskCompletionSource);
        this.f10323x = p15Var;
        this.f10321v = taskCompletionSource2;
        this.f10322w = k25Var;
    }

    @Override // p000.k25
    /* JADX INFO: renamed from: b */
    public final void mo2141b() {
        synchronized (this.f10323x.f13076f) {
            try {
                p15 p15Var = this.f10323x;
                TaskCompletionSource taskCompletionSource = this.f10321v;
                p15Var.f13075e.add(taskCompletionSource);
                taskCompletionSource.getTask().addOnCompleteListener(new kx4(p15Var, taskCompletionSource, false));
                if (this.f10323x.f13082l.getAndIncrement() > 0) {
                    this.f10323x.f13072b.m6233b("Already connected to the service.", new Object[0]);
                }
                p15.m8717b(this.f10323x, this.f10322w);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
