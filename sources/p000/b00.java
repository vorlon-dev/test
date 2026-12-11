package p000;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class b00 extends ConcurrentLinkedQueue implements Executor {

    /* JADX INFO: renamed from: b */
    public static final Logger f1237b = Logger.getLogger(b00.class.getName());

    /* JADX INFO: renamed from: c */
    public static final Object f1238c = new Object();

    /* JADX INFO: renamed from: a */
    public volatile Object f1239a;

    /* JADX INFO: renamed from: a */
    public final void m1303a() throws InterruptedException {
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Runnable runnable = (Runnable) poll();
        if (runnable == null) {
            this.f1239a = Thread.currentThread();
            while (true) {
                try {
                    Runnable runnable2 = (Runnable) poll();
                    if (runnable2 != null) {
                        this.f1239a = null;
                        runnable = runnable2;
                        break;
                    } else {
                        LockSupport.park(this);
                        if (Thread.interrupted()) {
                            throw new InterruptedException();
                        }
                    }
                } catch (Throwable th) {
                    this.f1239a = null;
                    throw th;
                }
            }
        }
        do {
            try {
                runnable.run();
            } catch (Throwable th2) {
                f1237b.log(Level.WARNING, "Runnable threw exception", th2);
            }
            runnable = (Runnable) poll();
        } while (runnable != null);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        add(runnable);
        Object obj = this.f1239a;
        if (obj != f1238c) {
            LockSupport.unpark((Thread) obj);
        } else if (remove(runnable) && c00.f1922b) {
            throw new RejectedExecutionException();
        }
    }

    public final void shutdown() {
        this.f1239a = f1238c;
        while (true) {
            Runnable runnable = (Runnable) poll();
            if (runnable == null) {
                return;
            }
            try {
                runnable.run();
            } catch (Throwable th) {
                f1237b.log(Level.WARNING, "Runnable threw exception", th);
            }
        }
    }
}
