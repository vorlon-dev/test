package p000;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: cq */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1282cq {

    /* JADX INFO: renamed from: a */
    public final ConcurrentLinkedQueue f3205a = new ConcurrentLinkedQueue();

    /* JADX INFO: renamed from: b */
    public final AtomicBoolean f3206b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: a */
    public final void m2759a() {
        AtomicBoolean atomicBoolean = this.f3206b;
        if (!atomicBoolean.compareAndSet(false, true)) {
            return;
        }
        try {
            Thread thread = new Thread(new k61(this, 11), "OneSignal-bootstrap");
            thread.setDaemon(true);
            thread.setPriority(5);
            thread.start();
        } catch (Throwable th) {
            atomicBoolean.set(false);
            b43.f1297a.getClass();
            b43.m1327d("bootstrap thread failed to start", th);
            while (true) {
                bb1 bb1Var = (bb1) this.f3205a.poll();
                if (bb1Var == null) {
                    return;
                } else {
                    bb1Var.m1394T("OneSignal dispatcher bootstrap thread failed to start");
                }
            }
        }
    }
}
