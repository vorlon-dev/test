package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class lo4 extends ha0 {

    /* JADX INFO: renamed from: b */
    public static final lo4 f10114b = new lo4();

    @Override // p000.ha0
    /* JADX INFO: renamed from: L */
    public final ha0 mo1983L(int i, String str) {
        i15.m4777h(i);
        if (i >= qc4.f14077d) {
            return str != null ? new or2(this, str) : this;
        }
        return super.mo1983L(i, str);
    }

    @Override // p000.ha0
    /* JADX INFO: renamed from: o */
    public final void mo1396o(fa0 fa0Var, Runnable runnable) {
        kj0.f9262c.f9263b.m8812i(runnable, true, false);
    }

    @Override // p000.ha0
    /* JADX INFO: renamed from: p */
    public final void mo1984p(fa0 fa0Var, Runnable runnable) {
        kj0.f9262c.f9263b.m8812i(runnable, true, true);
    }

    @Override // p000.ha0
    public final String toString() {
        return "Dispatchers.IO";
    }
}
