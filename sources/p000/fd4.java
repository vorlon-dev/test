package p000;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class fd4 extends t12 {

    /* JADX INFO: renamed from: v */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f4958v = AtomicIntegerFieldUpdater.newUpdater(fd4.class, "_state$volatile");
    private volatile /* synthetic */ int _state$volatile;

    /* JADX INFO: renamed from: e */
    public final Thread f4959e = Thread.currentThread();

    /* JADX INFO: renamed from: f */
    public on0 f4960f;

    /* JADX INFO: renamed from: l */
    public static void m3599l(int i) {
        throw new IllegalStateException(("Illegal state " + i).toString());
    }

    @Override // p000.t12
    /* JADX INFO: renamed from: i */
    public final boolean mo3502i() {
        return true;
    }

    @Override // p000.t12
    /* JADX INFO: renamed from: j */
    public final void mo3503j(Throwable th) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i;
        do {
            atomicIntegerFieldUpdater = f4958v;
            i = atomicIntegerFieldUpdater.get(this);
            if (i != 0) {
                if (i == 1 || i == 2 || i == 3) {
                    return;
                }
                m3599l(i);
                throw null;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i, 2));
        this.f4959e.interrupt();
        atomicIntegerFieldUpdater.set(this, 3);
    }

    /* JADX INFO: renamed from: k */
    public final void m3600k() {
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f4958v;
            int i = atomicIntegerFieldUpdater.get(this);
            if (i != 0) {
                if (i != 2) {
                    if (i == 3) {
                        Thread.interrupted();
                        return;
                    } else {
                        m3599l(i);
                        throw null;
                    }
                }
            } else if (atomicIntegerFieldUpdater.compareAndSet(this, i, 1)) {
                on0 on0Var = this.f4960f;
                if (on0Var != null) {
                    on0Var.dispose();
                    return;
                }
                return;
            }
        }
    }
}
