package p000;

/* JADX INFO: renamed from: f2 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C1412f2 extends tx3 {
    @Override // p000.tx3
    /* JADX INFO: renamed from: e */
    public final boolean mo3278e(AbstractC1505h2 abstractC1505h2, C1297d2 c1297d2, C1297d2 c1297d3) {
        synchronized (abstractC1505h2) {
            try {
                if (abstractC1505h2.f6295b != c1297d2) {
                    return false;
                }
                abstractC1505h2.f6295b = c1297d3;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p000.tx3
    /* JADX INFO: renamed from: f */
    public final boolean mo3279f(AbstractC1505h2 abstractC1505h2, Object obj, Object obj2) {
        synchronized (abstractC1505h2) {
            try {
                if (abstractC1505h2.f6294a != obj) {
                    return false;
                }
                abstractC1505h2.f6294a = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p000.tx3
    /* JADX INFO: renamed from: g */
    public final boolean mo3280g(AbstractC1505h2 abstractC1505h2, C1463g2 c1463g2, C1463g2 c1463g3) {
        synchronized (abstractC1505h2) {
            try {
                if (abstractC1505h2.f6296c != c1463g2) {
                    return false;
                }
                abstractC1505h2.f6296c = c1463g3;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p000.tx3
    /* JADX INFO: renamed from: v */
    public final void mo3281v(C1463g2 c1463g2, C1463g2 c1463g3) {
        c1463g2.f5517b = c1463g3;
    }

    @Override // p000.tx3
    /* JADX INFO: renamed from: w */
    public final void mo3282w(C1463g2 c1463g2, Thread thread) {
        c1463g2.f5516a = thread;
    }
}
