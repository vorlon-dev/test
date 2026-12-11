package p000;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class t12 extends cb2 implements on0, dw1 {

    /* JADX INFO: renamed from: d */
    public c22 f15792d;

    @Override // p000.dw1
    /* JADX INFO: renamed from: a */
    public final eu2 mo2801a() {
        return null;
    }

    @Override // p000.on0
    public final void dispose() {
        c22 c22VarM9923h = m9923h();
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c22.f1977a;
            Object obj = atomicReferenceFieldUpdater.get(c22VarM9923h);
            if (obj instanceof t12) {
                if (obj != this) {
                    return;
                }
                hr0 hr0Var = AbstractC3062yw.f20063m;
                while (!atomicReferenceFieldUpdater.compareAndSet(c22VarM9923h, obj, hr0Var)) {
                    if (atomicReferenceFieldUpdater.get(c22VarM9923h) != obj) {
                    }
                }
                return;
            }
            if (!(obj instanceof dw1) || ((dw1) obj).mo2801a() == null) {
                return;
            }
            while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = cb2.f2154a;
                Object obj2 = atomicReferenceFieldUpdater2.get(this);
                if (obj2 instanceof wn3) {
                    return;
                }
                if (obj2 == this) {
                    return;
                }
                obj2.getClass();
                cb2 cb2Var = (cb2) obj2;
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3 = cb2.f2156c;
                wn3 wn3Var = (wn3) atomicReferenceFieldUpdater3.get(cb2Var);
                if (wn3Var == null) {
                    wn3Var = new wn3(cb2Var);
                    atomicReferenceFieldUpdater3.set(cb2Var, wn3Var);
                }
                do {
                    if (atomicReferenceFieldUpdater2.compareAndSet(this, obj2, wn3Var)) {
                        cb2Var.m1903d();
                        return;
                    }
                } while (atomicReferenceFieldUpdater2.get(this) == obj2);
            }
        }
    }

    public f12 getParent() {
        return m9923h();
    }

    /* JADX INFO: renamed from: h */
    public final c22 m9923h() {
        c22 c22Var = this.f15792d;
        if (c22Var != null) {
            return c22Var;
        }
        nz1.m7896L("job");
        throw null;
    }

    /* JADX INFO: renamed from: i */
    public abstract boolean mo3502i();

    @Override // p000.dw1
    public final boolean isActive() {
        return true;
    }

    /* JADX INFO: renamed from: j */
    public abstract void mo3503j(Throwable th);

    @Override // p000.cb2
    public final String toString() {
        return getClass().getSimpleName() + '@' + lh0.m7241z(this) + "[job@" + lh0.m7241z(m9923h()) + ']';
    }
}
