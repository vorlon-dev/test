package p000;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: g0 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C1461g0 extends jd1 {

    /* JADX INFO: renamed from: A */
    public final AtomicReferenceFieldUpdater f5478A;

    /* JADX INFO: renamed from: B */
    public final AtomicReferenceFieldUpdater f5479B;

    /* JADX INFO: renamed from: C */
    public final AtomicReferenceFieldUpdater f5480C;

    /* JADX INFO: renamed from: D */
    public final AtomicReferenceFieldUpdater f5481D;

    /* JADX INFO: renamed from: z */
    public final AtomicReferenceFieldUpdater f5482z;

    public C1461g0(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        super(5);
        this.f5482z = atomicReferenceFieldUpdater;
        this.f5478A = atomicReferenceFieldUpdater2;
        this.f5479B = atomicReferenceFieldUpdater3;
        this.f5480C = atomicReferenceFieldUpdater4;
        this.f5481D = atomicReferenceFieldUpdater5;
    }

    @Override // p000.jd1
    /* JADX INFO: renamed from: U */
    public final void mo3988U(C2816t0 c2816t0, C2816t0 c2816t1) {
        this.f5478A.lazySet(c2816t0, c2816t1);
    }

    @Override // p000.jd1
    /* JADX INFO: renamed from: V */
    public final void mo3989V(C2816t0 c2816t0, Thread thread) {
        this.f5482z.lazySet(c2816t0, thread);
    }

    @Override // p000.jd1
    /* JADX INFO: renamed from: f */
    public final boolean mo3990f(AbstractC2898v0 abstractC2898v0, C1339e0 c1339e0, C1339e0 c1339e1) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f5480C;
            if (atomicReferenceFieldUpdater.compareAndSet(abstractC2898v0, c1339e0, c1339e1)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(abstractC2898v0) == c1339e0);
        return false;
    }

    @Override // p000.jd1
    /* JADX INFO: renamed from: g */
    public final boolean mo3991g(AbstractC2898v0 abstractC2898v0, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f5481D;
            if (atomicReferenceFieldUpdater.compareAndSet(abstractC2898v0, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(abstractC2898v0) == obj);
        return false;
    }

    @Override // p000.jd1
    /* JADX INFO: renamed from: h */
    public final boolean mo3992h(AbstractC2898v0 abstractC2898v0, C2816t0 c2816t0, C2816t0 c2816t1) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f5479B;
            if (atomicReferenceFieldUpdater.compareAndSet(abstractC2898v0, c2816t0, c2816t1)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(abstractC2898v0) == c2816t0);
        return false;
    }
}
