package p000;

import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class eu0 implements ThreadFactory {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4589a;

    /* JADX INFO: renamed from: b */
    public final Object f4590b;

    public eu0(qp5 qp5Var) {
        this.f4589a = 1;
        this.f4590b = Executors.defaultThreadFactory();
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        int i = this.f4589a;
        Object obj = this.f4590b;
        switch (i) {
            case 0:
                Thread threadNewThread = Executors.defaultThreadFactory().newThread(new du0(runnable, 0));
                threadNewThread.setName("awaitEvenIfOnMainThread task continuation executor" + ((AtomicLong) obj).getAndIncrement());
                return threadNewThread;
            default:
                Thread threadNewThread2 = ((ThreadFactory) obj).newThread(runnable);
                threadNewThread2.setName("ScionFrontendApi");
                return threadNewThread2;
        }
    }

    public eu0(AtomicLong atomicLong) {
        this.f4589a = 0;
        this.f4590b = atomicLong;
    }
}
