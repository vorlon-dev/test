package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class r00 implements AutoCloseable, qa0 {

    /* JADX INFO: renamed from: a */
    public final fa0 f14494a;

    public r00(fa0 fa0Var) {
        fa0Var.getClass();
        this.f14494a = fa0Var;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        g36.m4017c(this.f14494a);
    }

    @Override // p000.qa0
    public final fa0 getCoroutineContext() {
        return this.f14494a;
    }
}
