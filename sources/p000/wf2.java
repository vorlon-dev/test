package p000;

import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class wf2 implements Executor {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18287a = 1;

    /* JADX INFO: renamed from: b */
    public Executor f18288b;

    /* JADX INFO: renamed from: c */
    public final Object f18289c;

    public wf2(kd1 kd1Var) {
        jd1.m6448t(kd1Var, "executorPool");
        this.f18289c = kd1Var;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        Executor executor;
        switch (this.f18287a) {
            case 0:
                synchronized (this) {
                    try {
                        if (this.f18288b == null) {
                            Executor executor2 = (Executor) r14.m9439a((q14) ((kd1) this.f18289c).f9110b);
                            jd1.m6449u(executor2, this.f18288b, "%s.getObject()");
                            this.f18288b = executor2;
                        }
                        executor = this.f18288b;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                executor.execute(runnable);
                return;
            default:
                try {
                    this.f18288b.execute(runnable);
                    return;
                } catch (RejectedExecutionException e) {
                    ((v31) this.f18289c).m10224m(e);
                    return;
                }
        }
    }

    public wf2(Executor executor, v31 v31Var) {
        this.f18288b = executor;
        this.f18289c = v31Var;
    }
}
