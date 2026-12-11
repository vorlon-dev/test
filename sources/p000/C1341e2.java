package p000;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: e2 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C1341e2 extends tx3 {

    /* JADX INFO: renamed from: n */
    public final AtomicReferenceFieldUpdater f4028n;

    /* JADX INFO: renamed from: o */
    public final AtomicReferenceFieldUpdater f4029o;

    /* JADX INFO: renamed from: p */
    public final AtomicReferenceFieldUpdater f4030p;

    /* JADX INFO: renamed from: q */
    public final AtomicReferenceFieldUpdater f4031q;

    /* JADX INFO: renamed from: r */
    public final AtomicReferenceFieldUpdater f4032r;

    public C1341e2(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.f4028n = atomicReferenceFieldUpdater;
        this.f4029o = atomicReferenceFieldUpdater2;
        this.f4030p = atomicReferenceFieldUpdater3;
        this.f4031q = atomicReferenceFieldUpdater4;
        this.f4032r = atomicReferenceFieldUpdater5;
    }

    @Override // p000.tx3
    /* JADX INFO: renamed from: e */
    public final boolean mo3278e(AbstractC1505h2 abstractC1505h2, C1297d2 c1297d2, C1297d2 c1297d3) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f4031q;
            if (atomicReferenceFieldUpdater.compareAndSet(abstractC1505h2, c1297d2, c1297d3)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(abstractC1505h2) == c1297d2);
        return false;
    }

    @Override // p000.tx3
    /* JADX INFO: renamed from: f */
    public final boolean mo3279f(AbstractC1505h2 abstractC1505h2, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f4032r;
            if (atomicReferenceFieldUpdater.compareAndSet(abstractC1505h2, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(abstractC1505h2) == obj);
        return false;
    }

    @Override // p000.tx3
    /* JADX INFO: renamed from: g */
    public final boolean mo3280g(AbstractC1505h2 abstractC1505h2, C1463g2 c1463g2, C1463g2 c1463g3) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f4030p;
            if (atomicReferenceFieldUpdater.compareAndSet(abstractC1505h2, c1463g2, c1463g3)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(abstractC1505h2) == c1463g2);
        return false;
    }

    @Override // p000.tx3
    /* JADX INFO: renamed from: v */
    public final void mo3281v(C1463g2 c1463g2, C1463g2 c1463g3) {
        this.f4029o.lazySet(c1463g2, c1463g3);
    }

    @Override // p000.tx3
    /* JADX INFO: renamed from: w */
    public final void mo3282w(C1463g2 c1463g2, Thread thread) {
        this.f4028n.lazySet(c1463g2, thread);
    }
}
