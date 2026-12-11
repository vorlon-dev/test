package p000;

import android.os.Process;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;

/* JADX INFO: renamed from: gf */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1479gf extends Thread {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5837a = 0;

    public /* synthetic */ C1479gf(String str) {
        super(str);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        switch (this.f5837a) {
            case 0:
                break;
            default:
                Process.setThreadPriority(19);
                synchronized (this) {
                    while (true) {
                        try {
                            wait();
                        } catch (InterruptedException unused) {
                            return;
                        }
                    }
                }
                break;
        }
        while (true) {
            try {
                C2412kf.Companion.getClass();
                ReentrantLock reentrantLock = C2412kf.f9149h;
                reentrantLock.lock();
                try {
                    C2412kf.Companion.getClass();
                    C2412kf c2412kfM3607b = C1437ff.m3607b();
                    if (c2412kfM3607b == C2412kf.f9153l) {
                        C2412kf.f9153l = null;
                        return;
                    }
                    Unit unit = Unit.INSTANCE;
                    reentrantLock.unlock();
                    if (c2412kfM3607b != null) {
                        c2412kfM3607b.mo3298l();
                    }
                } finally {
                    reentrantLock.unlock();
                }
            } catch (InterruptedException unused2) {
            }
        }
    }

    public /* synthetic */ C1479gf(ThreadGroup threadGroup, String str) {
        super(threadGroup, str);
    }
}
