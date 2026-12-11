package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class et3 implements c72, AutoCloseable {

    /* JADX INFO: renamed from: a */
    public final String f4577a;

    /* JADX INFO: renamed from: b */
    public final dt3 f4578b;

    /* JADX INFO: renamed from: c */
    public boolean f4579c;

    public et3(String str, dt3 dt3Var) {
        this.f4577a = str;
        this.f4578b = dt3Var;
    }

    /* JADX INFO: renamed from: S */
    public final void m3447S(w62 w62Var, kt3 kt3Var) {
        kt3Var.getClass();
        w62Var.getClass();
        if (this.f4579c) {
            C0522cg.m1953m("Already attached to lifecycleOwner");
            return;
        }
        this.f4579c = true;
        w62Var.mo4828a(this);
        kt3Var.m6923c(this.f4577a, (u61) this.f4578b.f3900a.f18169f);
    }

    @Override // p000.c72
    /* JADX INFO: renamed from: z */
    public final void mo128z(f72 f72Var, u62 u62Var) {
        if (u62Var == u62.ON_DESTROY) {
            this.f4579c = false;
            f72Var.getLifecycle().mo4829b(this);
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
    }
}
