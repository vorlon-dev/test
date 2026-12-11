package p000;

import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class yb2 implements Runnable {

    /* JADX INFO: renamed from: b */
    public static final Logger f19563b = Logger.getLogger(yb2.class.getName());

    /* JADX INFO: renamed from: a */
    public final Runnable f19564a;

    public yb2(Runnable runnable) {
        this.f19564a = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Runnable runnable = this.f19564a;
        try {
            runnable.run();
        } catch (Throwable th) {
            f19563b.log(Level.SEVERE, "Exception while executing runnable " + runnable, th);
            Object obj = yd4.f19614a;
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (th instanceof Error) {
                throw ((Error) th);
            }
            C0522cg.m1948h(th);
        }
    }

    public final String toString() {
        return "LogExceptionRunnable(" + this.f19564a + ")";
    }
}
