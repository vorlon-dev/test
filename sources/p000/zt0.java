package p000;

import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class zt0 extends AtomicReference implements Executor, Runnable {

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ int f20732e = 0;

    /* JADX INFO: renamed from: a */
    public bm0 f20733a;

    /* JADX INFO: renamed from: b */
    public Executor f20734b;

    /* JADX INFO: renamed from: c */
    public Runnable f20735c;

    /* JADX INFO: renamed from: d */
    public Thread f20736d;

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        if (get() == yt0.f19995b) {
            this.f20734b = null;
            this.f20733a = null;
            return;
        }
        this.f20736d = Thread.currentThread();
        try {
            bm0 bm0Var = this.f20733a;
            Objects.requireNonNull(bm0Var);
            lx4 lx4Var = (lx4) bm0Var.f1637c;
            if (((Thread) lx4Var.f10255b) == this.f20736d) {
                this.f20733a = null;
                jd1.m6454z(((Runnable) lx4Var.f10256c) == null);
                lx4Var.f10256c = runnable;
                Executor executor = this.f20734b;
                Objects.requireNonNull(executor);
                lx4Var.f10257d = executor;
                this.f20734b = null;
            } else {
                Executor executor2 = this.f20734b;
                Objects.requireNonNull(executor2);
                this.f20734b = null;
                this.f20735c = runnable;
                executor2.execute(this);
            }
        } finally {
            this.f20736d = null;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        Executor executor;
        Thread threadCurrentThread = Thread.currentThread();
        if (threadCurrentThread != this.f20736d) {
            Runnable runnable = this.f20735c;
            Objects.requireNonNull(runnable);
            this.f20735c = null;
            runnable.run();
            return;
        }
        lx4 lx4Var = new lx4(13);
        lx4Var.f10255b = threadCurrentThread;
        bm0 bm0Var = this.f20733a;
        Objects.requireNonNull(bm0Var);
        bm0Var.f1637c = lx4Var;
        this.f20733a = null;
        try {
            Runnable runnable2 = this.f20735c;
            Objects.requireNonNull(runnable2);
            this.f20735c = null;
            runnable2.run();
            while (true) {
                Runnable runnable3 = (Runnable) lx4Var.f10256c;
                if (runnable3 == null || (executor = (Executor) lx4Var.f10257d) == null) {
                    break;
                }
                lx4Var.f10256c = null;
                lx4Var.f10257d = null;
                executor.execute(runnable3);
            }
            lx4Var.f10255b = null;
        } catch (Throwable th) {
            lx4Var.f10255b = null;
            throw th;
        }
    }
}
