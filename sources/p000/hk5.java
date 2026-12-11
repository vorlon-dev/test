package p000;

import java.lang.ref.WeakReference;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class hk5 extends Thread {

    /* JADX INFO: renamed from: a */
    public final WeakReference f6684a;

    /* JADX INFO: renamed from: b */
    public final long f6685b;

    /* JADX INFO: renamed from: c */
    public final CountDownLatch f6686c = new CountDownLatch(1);

    /* JADX INFO: renamed from: d */
    public boolean f6687d = false;

    public hk5(C1511h7 c1511h7, long j) {
        this.f6684a = new WeakReference(c1511h7);
        this.f6685b = j;
        start();
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        C1511h7 c1511h7;
        WeakReference weakReference = this.f6684a;
        try {
            if (this.f6686c.await(this.f6685b, TimeUnit.MILLISECONDS) || (c1511h7 = (C1511h7) weakReference.get()) == null) {
                return;
            }
            c1511h7.m4438b();
            this.f6687d = true;
        } catch (InterruptedException unused) {
            C1511h7 c1511h8 = (C1511h7) weakReference.get();
            if (c1511h8 != null) {
                c1511h8.m4438b();
                this.f6687d = true;
            }
        }
    }
}
