package p000;

import java.util.concurrent.locks.LockSupport;

/* JADX INFO: renamed from: vp */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2927vp extends AbstractC2897v {

    /* JADX INFO: renamed from: d */
    public final Thread f17792d;

    /* JADX INFO: renamed from: e */
    public final ht0 f17793e;

    public C2927vp(fa0 fa0Var, Thread thread, ht0 ht0Var) {
        super(fa0Var, true, true);
        this.f17792d = thread;
        this.f17793e = ht0Var;
    }

    @Override // p000.c22
    /* JADX INFO: renamed from: e */
    public final void mo1239e(Object obj) {
        Thread threadCurrentThread = Thread.currentThread();
        Thread thread = this.f17792d;
        if (nz1.m7903b(threadCurrentThread, thread)) {
            return;
        }
        LockSupport.unpark(thread);
    }
}
