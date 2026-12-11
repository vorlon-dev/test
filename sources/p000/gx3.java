package p000;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class gx3 implements Executor {

    /* JADX INFO: renamed from: c */
    public static final Logger f6229c = Logger.getLogger(gx3.class.getName());

    /* JADX INFO: renamed from: a */
    public boolean f6230a;

    /* JADX INFO: renamed from: b */
    public ArrayDeque f6231b;

    /* JADX INFO: renamed from: a */
    public final void m4347a() {
        while (true) {
            Runnable runnable = (Runnable) this.f6231b.poll();
            if (runnable == null) {
                return;
            }
            try {
                runnable.run();
            } catch (Throwable th) {
                f6229c.log(Level.SEVERE, "Exception while executing runnable " + runnable, th);
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        jd1.m6448t(runnable, "'task' must not be null.");
        if (this.f6230a) {
            if (this.f6231b == null) {
                this.f6231b = new ArrayDeque(4);
            }
            this.f6231b.add(runnable);
            return;
        }
        this.f6230a = true;
        try {
            runnable.run();
            if (this.f6231b != null) {
                m4347a();
            }
            this.f6230a = false;
        } catch (Throwable th) {
            try {
                f6229c.log(Level.SEVERE, "Exception while executing runnable " + runnable, th);
            } finally {
                if (this.f6231b != null) {
                    m4347a();
                }
                this.f6230a = false;
            }
        }
    }
}
