package p000;

import android.os.Process;
import java.util.concurrent.BlockingQueue;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class xt5 extends Thread {

    /* JADX INFO: renamed from: a */
    public final Object f19174a;

    /* JADX INFO: renamed from: b */
    public final BlockingQueue f19175b;

    /* JADX INFO: renamed from: c */
    public boolean f19176c = false;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ au5 f19177d;

    public xt5(au5 au5Var, String str, BlockingQueue blockingQueue) {
        this.f19177d = au5Var;
        lh0.m7228k(blockingQueue);
        this.f19174a = new Object();
        this.f19175b = blockingQueue;
        setName(str);
    }

    /* JADX INFO: renamed from: a */
    public final void m11392a() {
        au5 au5Var = this.f19177d;
        synchronized (au5Var.f1109x) {
            try {
                if (!this.f19176c) {
                    au5Var.f1110y.release();
                    au5Var.f1109x.notifyAll();
                    if (this == au5Var.f1103c) {
                        au5Var.f1103c = null;
                    } else if (this == au5Var.f1104d) {
                        au5Var.f1104d = null;
                    } else {
                        cs5 cs5Var = ((gu5) au5Var.f19021a).f6170f;
                        gu5.m4323m(cs5Var);
                        cs5Var.f3248f.m12035a("Current scheduler thread is neither worker nor network");
                    }
                    this.f19176c = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        boolean z = false;
        while (!z) {
            try {
                this.f19177d.f1110y.acquire();
                z = true;
            } catch (InterruptedException e) {
                cs5 cs5Var = ((gu5) this.f19177d.f19021a).f6170f;
                gu5.m4323m(cs5Var);
                cs5Var.f3251x.m12036b(e, String.valueOf(getName()).concat(" was interrupted"));
            }
        }
        try {
            int threadPriority = Process.getThreadPriority(Process.myTid());
            while (true) {
                BlockingQueue blockingQueue = this.f19175b;
                vt5 vt5Var = (vt5) blockingQueue.poll();
                if (vt5Var != null) {
                    Process.setThreadPriority(true != vt5Var.f17862b ? 10 : threadPriority);
                    vt5Var.run();
                } else {
                    Object obj = this.f19174a;
                    synchronized (obj) {
                        if (blockingQueue.peek() == null) {
                            this.f19177d.getClass();
                            try {
                                obj.wait(30000L);
                            } catch (InterruptedException e2) {
                                cs5 cs5Var2 = ((gu5) this.f19177d.f19021a).f6170f;
                                gu5.m4323m(cs5Var2);
                                cs5Var2.f3251x.m12036b(e2, String.valueOf(getName()).concat(" was interrupted"));
                            }
                        }
                    }
                    synchronized (this.f19177d.f1109x) {
                        if (this.f19175b.peek() == null) {
                            m11392a();
                            m11392a();
                            return;
                        }
                    }
                }
            }
        } catch (Throwable th) {
            m11392a();
            throw th;
        }
    }
}
