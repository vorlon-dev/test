package p000;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: iq */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ThreadFactoryC2126iq implements ThreadFactory {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7465a = 0;

    public /* synthetic */ ThreadFactoryC2126iq() {
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        switch (this.f7465a) {
            case 0:
                C2378jq.a aVar = C2378jq.Companion;
                Thread thread = new Thread(runnable, "OS_BroadcastDeadline");
                thread.setDaemon(true);
                thread.setPriority(4);
                return thread;
            default:
                Thread thread2 = new Thread(runnable, "OSOperationRepoScope");
                thread2.setDaemon(true);
                return thread2;
        }
    }

    public /* synthetic */ ThreadFactoryC2126iq(AtomicInteger atomicInteger) {
    }
}
