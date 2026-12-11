package p000;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: f0 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C1410f0 extends lh0 {

    /* JADX INFO: renamed from: k */
    public final AtomicReferenceFieldUpdater f4707k;

    /* JADX INFO: renamed from: l */
    public final AtomicReferenceFieldUpdater f4708l;

    /* JADX INFO: renamed from: m */
    public final AtomicReferenceFieldUpdater f4709m;

    /* JADX INFO: renamed from: n */
    public final AtomicReferenceFieldUpdater f4710n;

    /* JADX INFO: renamed from: o */
    public final AtomicReferenceFieldUpdater f4711o;

    public C1410f0(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.f4707k = atomicReferenceFieldUpdater;
        this.f4708l = atomicReferenceFieldUpdater2;
        this.f4709m = atomicReferenceFieldUpdater3;
        this.f4710n = atomicReferenceFieldUpdater4;
        this.f4711o = atomicReferenceFieldUpdater5;
    }

    @Override // p000.lh0
    /* JADX INFO: renamed from: J */
    public final void mo3495J(C2772s0 c2772s0, C2772s0 c2772s1) {
        this.f4708l.lazySet(c2772s0, c2772s1);
    }

    @Override // p000.lh0
    /* JADX INFO: renamed from: K */
    public final void mo3496K(C2772s0 c2772s0, Thread thread) {
        this.f4707k.lazySet(c2772s0, thread);
    }

    @Override // p000.lh0
    /* JADX INFO: renamed from: b */
    public final boolean mo3497b(AbstractC2856u0 abstractC2856u0, C1293d0 c1293d0, C1293d0 c1293d1) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f4710n;
            if (atomicReferenceFieldUpdater.compareAndSet(abstractC2856u0, c1293d0, c1293d1)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(abstractC2856u0) == c1293d0);
        return false;
    }

    @Override // p000.lh0
    /* JADX INFO: renamed from: c */
    public final boolean mo3498c(AbstractC2856u0 abstractC2856u0, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f4711o;
            if (atomicReferenceFieldUpdater.compareAndSet(abstractC2856u0, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(abstractC2856u0) == obj);
        return false;
    }

    @Override // p000.lh0
    /* JADX INFO: renamed from: d */
    public final boolean mo3499d(AbstractC2856u0 abstractC2856u0, C2772s0 c2772s0, C2772s0 c2772s1) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f4709m;
            if (atomicReferenceFieldUpdater.compareAndSet(abstractC2856u0, c2772s0, c2772s1)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(abstractC2856u0) == c2772s0);
        return false;
    }

    @Override // p000.lh0
    /* JADX INFO: renamed from: w */
    public final C1293d0 mo3500w(AbstractC2856u0 abstractC2856u0) {
        return (C1293d0) this.f4710n.getAndSet(abstractC2856u0, C1293d0.f3340d);
    }

    @Override // p000.lh0
    /* JADX INFO: renamed from: x */
    public final C2772s0 mo3501x(AbstractC2856u0 abstractC2856u0) {
        return (C2772s0) this.f4709m.getAndSet(abstractC2856u0, C2772s0.f15099c);
    }
}
