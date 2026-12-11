package p000;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class uw3 implements Executor {

    /* JADX INFO: renamed from: f */
    public static final Logger f17309f = Logger.getLogger(uw3.class.getName());

    /* JADX INFO: renamed from: a */
    public final Executor f17310a;

    /* JADX INFO: renamed from: b */
    public final ArrayDeque f17311b = new ArrayDeque();

    /* JADX INFO: renamed from: c */
    public int f17312c = 1;

    /* JADX INFO: renamed from: d */
    public long f17313d = 0;

    /* JADX INFO: renamed from: e */
    public final eo3 f17314e = new eo3(6, this);

    public uw3(Executor executor) {
        lh0.m7228k(executor);
        this.f17310a = executor;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        lh0.m7228k(runnable);
        synchronized (this.f17311b) {
            int i = this.f17312c;
            if (i != 4 && i != 3) {
                long j = this.f17313d;
                boolean z = true;
                ss3 ss3Var = new ss3(1, runnable);
                this.f17311b.add(ss3Var);
                this.f17312c = 2;
                try {
                    this.f17310a.execute(this.f17314e);
                    if (this.f17312c != 2) {
                        return;
                    }
                    synchronized (this.f17311b) {
                        try {
                            if (this.f17313d == j && this.f17312c == 2) {
                                this.f17312c = 3;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return;
                } catch (Error | RuntimeException e) {
                    synchronized (this.f17311b) {
                        try {
                            int i2 = this.f17312c;
                            if ((i2 != 1 && i2 != 2) || !this.f17311b.removeLastOccurrence(ss3Var)) {
                                z = false;
                            }
                            if (!(e instanceof RejectedExecutionException) || z) {
                                throw e;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    return;
                }
            }
            this.f17311b.add(runnable);
        }
    }

    public final String toString() {
        return "SequentialExecutor@" + System.identityHashCode(this) + "{" + this.f17310a + "}";
    }
}
