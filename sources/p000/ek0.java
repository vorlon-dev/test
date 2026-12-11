package p000;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ek0 implements ThreadFactory {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4450a;

    /* JADX INFO: renamed from: b */
    public final AtomicInteger f4451b;

    public ek0(int i) {
        this.f4450a = i;
        switch (i) {
            case 1:
                this.f4451b = new AtomicInteger(1);
                break;
            default:
                this.f4451b = new AtomicInteger(0);
                break;
        }
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        int i = this.f4450a;
        AtomicInteger atomicInteger = this.f4451b;
        switch (i) {
            case 0:
                Thread thread = new Thread(runnable);
                thread.setName("arch_disk_io_" + atomicInteger.getAndIncrement());
                return thread;
            default:
                return new Thread(runnable, "ModernAsyncTask #" + atomicInteger.getAndIncrement());
        }
    }
}
