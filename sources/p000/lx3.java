package p000;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class lx3 extends tx3 {

    /* JADX INFO: renamed from: n */
    public final AtomicIntegerFieldUpdater f10248n;

    public lx3(AtomicIntegerFieldUpdater atomicIntegerFieldUpdater) {
        this.f10248n = atomicIntegerFieldUpdater;
    }

    @Override // p000.tx3
    /* JADX INFO: renamed from: A */
    public final boolean mo7317A(nx3 nx3Var) {
        return this.f10248n.compareAndSet(nx3Var, 0, -1);
    }

    @Override // p000.tx3
    /* JADX INFO: renamed from: B */
    public final void mo7318B(nx3 nx3Var) {
        this.f10248n.set(nx3Var, 0);
    }
}
