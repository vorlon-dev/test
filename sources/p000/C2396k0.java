package p000;

/* JADX INFO: renamed from: k0 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2396k0 extends jd1 {
    @Override // p000.jd1
    /* JADX INFO: renamed from: U */
    public final void mo3988U(C2816t0 c2816t0, C2816t0 c2816t1) {
        c2816t0.f15780b = c2816t1;
    }

    @Override // p000.jd1
    /* JADX INFO: renamed from: V */
    public final void mo3989V(C2816t0 c2816t0, Thread thread) {
        c2816t0.f15779a = thread;
    }

    @Override // p000.jd1
    /* JADX INFO: renamed from: f */
    public final boolean mo3990f(AbstractC2898v0 abstractC2898v0, C1339e0 c1339e0, C1339e0 c1339e1) {
        synchronized (abstractC2898v0) {
            try {
                if (abstractC2898v0.f17385b != c1339e0) {
                    return false;
                }
                abstractC2898v0.f17385b = c1339e1;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p000.jd1
    /* JADX INFO: renamed from: g */
    public final boolean mo3991g(AbstractC2898v0 abstractC2898v0, Object obj, Object obj2) {
        synchronized (abstractC2898v0) {
            try {
                if (abstractC2898v0.f17384a != obj) {
                    return false;
                }
                abstractC2898v0.f17384a = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p000.jd1
    /* JADX INFO: renamed from: h */
    public final boolean mo3992h(AbstractC2898v0 abstractC2898v0, C2816t0 c2816t0, C2816t0 c2816t1) {
        synchronized (abstractC2898v0) {
            try {
                if (abstractC2898v0.f17386c != c2816t0) {
                    return false;
                }
                abstractC2898v0.f17386c = c2816t1;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
