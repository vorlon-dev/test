package p000;

import java.util.concurrent.locks.AbstractOwnableSynchronizer;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class lz1 extends AbstractOwnableSynchronizer implements Runnable {

    /* JADX INFO: renamed from: a */
    public final mz1 f10275a;

    public lz1(mz1 mz1Var) {
        this.f10275a = mz1Var;
    }

    /* JADX INFO: renamed from: a */
    public static void m7354a(lz1 lz1Var, Thread thread) {
        lz1Var.setExclusiveOwnerThread(thread);
    }

    public final String toString() {
        return this.f10275a.toString();
    }

    @Override // java.lang.Runnable
    public final void run() {
    }
}
