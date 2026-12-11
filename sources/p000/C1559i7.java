package p000;

import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: i7 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C1559i7 extends oq4 {

    /* JADX INFO: renamed from: j */
    public final AtomicReferenceFieldUpdater f7018j;

    /* JADX INFO: renamed from: k */
    public final AtomicIntegerFieldUpdater f7019k;

    public C1559i7(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicIntegerFieldUpdater atomicIntegerFieldUpdater) {
        this.f7018j = atomicReferenceFieldUpdater;
        this.f7019k = atomicIntegerFieldUpdater;
    }

    @Override // p000.oq4
    /* JADX INFO: renamed from: e */
    public final void mo4826e(q10 q10Var, Set set) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f7018j;
            if (atomicReferenceFieldUpdater.compareAndSet(q10Var, null, set)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(q10Var) == null);
    }

    @Override // p000.oq4
    /* JADX INFO: renamed from: g */
    public final int mo4827g(q10 q10Var) {
        return this.f7019k.decrementAndGet(q10Var);
    }
}
