package p000;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: renamed from: ex */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1405ex extends zv3 {

    /* JADX INFO: renamed from: e */
    public final C2972ws f4635e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ AtomicReferenceArray f4636f;

    public C1405ex(long j, C1405ex c1405ex, C2972ws c2972ws, int i) {
        super(j, c1405ex, i);
        this.f4635e = c2972ws;
        this.f4636f = new AtomicReferenceArray(AbstractC3058ys.f19964b * 2);
    }

    @Override // p000.zv3
    /* JADX INFO: renamed from: g */
    public final int mo3469g() {
        return AbstractC3058ys.f19964b;
    }

    @Override // p000.zv3
    /* JADX INFO: renamed from: h */
    public final void mo3470h(int i, fa0 fa0Var) {
        C2972ws c2972ws;
        int i2 = AbstractC3058ys.f19964b;
        boolean z = i >= i2;
        if (z) {
            i -= i2;
        }
        this.f4636f.get(i * 2);
        while (true) {
            Object objM3472l = m3472l(i);
            boolean z2 = objM3472l instanceof mt4;
            c2972ws = this.f4635e;
            if (z2 || (objM3472l instanceof ot4)) {
                if (m3471k(i, objM3472l, z ? AbstractC3058ys.f19972j : AbstractC3058ys.f19973k)) {
                    m3474n(i, null);
                    m3473m(i, !z);
                    if (z) {
                        c2972ws.getClass();
                        return;
                    }
                    return;
                }
            } else {
                if (objM3472l == AbstractC3058ys.f19972j || objM3472l == AbstractC3058ys.f19973k) {
                    break;
                }
                if (objM3472l != AbstractC3058ys.f19969g && objM3472l != AbstractC3058ys.f19968f) {
                    if (objM3472l == AbstractC3058ys.f19971i || objM3472l == AbstractC3058ys.f19966d || objM3472l == AbstractC3058ys.f19974l) {
                        return;
                    }
                    ff0.m3611f(objM3472l, "unexpected state: ");
                    return;
                }
            }
        }
        m3474n(i, null);
        if (z) {
            c2972ws.getClass();
        }
    }

    /* JADX INFO: renamed from: k */
    public final boolean m3471k(int i, Object obj, Object obj2) {
        AtomicReferenceArray atomicReferenceArray;
        int i2 = (i * 2) + 1;
        do {
            atomicReferenceArray = this.f4636f;
            if (atomicReferenceArray.compareAndSet(i2, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceArray.get(i2) == obj);
        return false;
    }

    /* JADX INFO: renamed from: l */
    public final Object m3472l(int i) {
        return this.f4636f.get((i * 2) + 1);
    }

    /* JADX INFO: renamed from: m */
    public final void m3473m(int i, boolean z) {
        if (z) {
            C2972ws c2972ws = this.f4635e;
            c2972ws.getClass();
            c2972ws.m11084z((this.f20778c * ((long) AbstractC3058ys.f19964b)) + ((long) i));
        }
        m12089i();
    }

    /* JADX INFO: renamed from: n */
    public final void m3474n(int i, Object obj) {
        this.f4636f.set(i * 2, obj);
    }

    /* JADX INFO: renamed from: o */
    public final void m3475o(int i, Object obj) {
        this.f4636f.set((i * 2) + 1, obj);
    }
}
