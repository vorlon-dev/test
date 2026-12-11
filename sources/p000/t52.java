package p000;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class t52 implements ThreadFactory {

    /* JADX INFO: renamed from: a */
    public final q52 f15870a;

    /* JADX INFO: renamed from: b */
    public final AtomicInteger f15871b;

    public t52(q52 q52Var) {
        q52Var.getClass();
        this.f15870a = q52Var;
        this.f15871b = new AtomicInteger(1);
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        runnable.getClass();
        StringBuilder sb = new StringBuilder();
        q52 q52Var = this.f15870a;
        sb.append(q52Var.m9044f());
        sb.append('-');
        sb.append(this.f15871b.getAndIncrement());
        Thread thread = new Thread(runnable, sb.toString());
        thread.setDaemon(true);
        thread.setPriority(q52Var.m9042d());
        return thread;
    }
}
