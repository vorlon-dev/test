package p000;

/* JADX INFO: renamed from: j0 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2348j0 extends lh0 {
    @Override // p000.lh0
    /* JADX INFO: renamed from: J */
    public final void mo3495J(C2772s0 c2772s0, C2772s0 c2772s1) {
        c2772s0.f15101b = c2772s1;
    }

    @Override // p000.lh0
    /* JADX INFO: renamed from: K */
    public final void mo3496K(C2772s0 c2772s0, Thread thread) {
        c2772s0.f15100a = thread;
    }

    @Override // p000.lh0
    /* JADX INFO: renamed from: b */
    public final boolean mo3497b(AbstractC2856u0 abstractC2856u0, C1293d0 c1293d0, C1293d0 c1293d1) {
        synchronized (abstractC2856u0) {
            try {
                if (abstractC2856u0.f16648b != c1293d0) {
                    return false;
                }
                abstractC2856u0.f16648b = c1293d1;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p000.lh0
    /* JADX INFO: renamed from: c */
    public final boolean mo3498c(AbstractC2856u0 abstractC2856u0, Object obj, Object obj2) {
        synchronized (abstractC2856u0) {
            try {
                if (abstractC2856u0.f16647a != obj) {
                    return false;
                }
                abstractC2856u0.f16647a = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p000.lh0
    /* JADX INFO: renamed from: d */
    public final boolean mo3499d(AbstractC2856u0 abstractC2856u0, C2772s0 c2772s0, C2772s0 c2772s1) {
        synchronized (abstractC2856u0) {
            try {
                if (abstractC2856u0.f16649c != c2772s0) {
                    return false;
                }
                abstractC2856u0.f16649c = c2772s1;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p000.lh0
    /* JADX INFO: renamed from: w */
    public final C1293d0 mo3500w(AbstractC2856u0 abstractC2856u0) {
        C1293d0 c1293d0;
        C1293d0 c1293d1 = C1293d0.f3340d;
        synchronized (abstractC2856u0) {
            try {
                c1293d0 = abstractC2856u0.f16648b;
                if (c1293d0 != c1293d1) {
                    abstractC2856u0.f16648b = c1293d1;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c1293d0;
    }

    @Override // p000.lh0
    /* JADX INFO: renamed from: x */
    public final C2772s0 mo3501x(AbstractC2856u0 abstractC2856u0) {
        C2772s0 c2772s0;
        C2772s0 c2772s1 = C2772s0.f15099c;
        synchronized (abstractC2856u0) {
            try {
                c2772s0 = abstractC2856u0.f16649c;
                if (c2772s0 != c2772s1) {
                    abstractC2856u0.f16649c = c2772s1;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c2772s0;
    }
}
