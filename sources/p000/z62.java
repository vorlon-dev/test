package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class z62 implements c72, qa0 {

    /* JADX INFO: renamed from: a */
    public final w62 f20364a;

    /* JADX INFO: renamed from: b */
    public final fa0 f20365b;

    public z62(w62 w62Var, fa0 fa0Var) {
        fa0Var.getClass();
        this.f20364a = w62Var;
        this.f20365b = fa0Var;
        if (((i72) w62Var).f7024d == v62.f17489a) {
            g36.m4017c(fa0Var);
        }
    }

    @Override // p000.qa0
    public final fa0 getCoroutineContext() {
        return this.f20365b;
    }

    @Override // p000.c72
    /* JADX INFO: renamed from: z */
    public final void mo128z(f72 f72Var, u62 u62Var) {
        w62 w62Var = this.f20364a;
        if (((i72) w62Var).f7024d.compareTo(v62.f17489a) <= 0) {
            w62Var.mo4829b(this);
            g36.m4017c(this.f20365b);
        }
    }
}
