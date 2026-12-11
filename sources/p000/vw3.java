package p000;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class vw3 implements Executor {

    /* JADX INFO: renamed from: f */
    public static final f62 f17907f = new f62(vw3.class);

    /* JADX INFO: renamed from: a */
    public final Executor f17908a;

    /* JADX INFO: renamed from: b */
    public final ArrayDeque f17909b = new ArrayDeque();

    /* JADX INFO: renamed from: c */
    public int f17910c = 1;

    /* JADX INFO: renamed from: d */
    public long f17911d = 0;

    /* JADX INFO: renamed from: e */
    public final eo3 f17912e = new eo3(7, this);

    public vw3(Executor executor) {
        executor.getClass();
        this.f17908a = executor;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.getClass();
        synchronized (this.f17909b) {
            int i = this.f17910c;
            if (i != 4 && i != 3) {
                long j = this.f17911d;
                ss3 ss3Var = new ss3(2, runnable);
                this.f17909b.add(ss3Var);
                this.f17910c = 2;
                try {
                    this.f17908a.execute(this.f17912e);
                    if (this.f17910c != 2) {
                        return;
                    }
                    synchronized (this.f17909b) {
                        try {
                            if (this.f17911d == j && this.f17910c == 2) {
                                this.f17910c = 3;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return;
                } catch (Throwable th2) {
                    synchronized (this.f17909b) {
                        try {
                            int i2 = this.f17910c;
                            boolean z = true;
                            if ((i2 != 1 && i2 != 2) || !this.f17909b.removeLastOccurrence(ss3Var)) {
                                z = false;
                            }
                            if (!(th2 instanceof RejectedExecutionException) || z) {
                                throw th2;
                            }
                            return;
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                }
            }
            this.f17909b.add(runnable);
        }
    }

    public final String toString() {
        return "SequentialExecutor@" + System.identityHashCode(this) + "{" + this.f17908a + "}";
    }
}
