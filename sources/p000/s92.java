package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class s92 extends wq2 {

    /* JADX INFO: renamed from: l */
    public final j55 f15254l;

    /* JADX INFO: renamed from: m */
    public f72 f15255m;

    /* JADX INFO: renamed from: n */
    public l50 f15256n;

    public s92(j55 j55Var) {
        this.f15254l = j55Var;
        if (j55Var.f8193a == null) {
            j55Var.f8193a = this;
        } else {
            C0522cg.m1953m("There is already a listener registered");
            throw null;
        }
    }

    @Override // p000.i92
    /* JADX INFO: renamed from: e */
    public final void mo4865e() {
        j55 j55Var = this.f15254l;
        j55Var.f8194b = true;
        j55Var.f8196d = false;
        j55Var.f8195c = false;
        j55Var.f8201i.drainPermits();
        j55Var.m6310a();
        j55Var.f8199g = new RunnableC1386ef(j55Var);
        j55Var.m6311b();
    }

    @Override // p000.i92
    /* JADX INFO: renamed from: f */
    public final void mo4866f() {
        this.f15254l.f8194b = false;
    }

    @Override // p000.i92
    /* JADX INFO: renamed from: g */
    public final void mo4867g(a23 a23Var) {
        super.mo4867g(a23Var);
        this.f15255m = null;
        this.f15256n = null;
    }

    /* JADX INFO: renamed from: j */
    public final void m9777j() {
        f72 f72Var = this.f15255m;
        l50 l50Var = this.f15256n;
        if (f72Var == null || l50Var == null) {
            return;
        }
        super.mo4867g(l50Var);
        m4864d(f72Var, l50Var);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(64);
        sb.append("LoaderInfo{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" #0 : ");
        jd1.m6426e(this.f15254l, sb);
        sb.append("}}");
        return sb.toString();
    }
}
