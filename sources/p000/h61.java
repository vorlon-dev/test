package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class h61 implements h44 {

    /* JADX INFO: renamed from: a */
    public final h44 f6387a;

    public h61(h44 h44Var) {
        h44Var.getClass();
        this.f6387a = h44Var;
    }

    @Override // p000.h44
    /* JADX INFO: renamed from: c */
    public final ze4 mo4418c() {
        return this.f6387a.mo4418c();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f6387a.close();
    }

    public final String toString() {
        return getClass().getSimpleName() + '(' + this.f6387a + ')';
    }

    @Override // p000.h44
    /* JADX INFO: renamed from: u */
    public long mo4419u(long j, C2714qs c2714qs) {
        c2714qs.getClass();
        return this.f6387a.mo4419u(j, c2714qs);
    }
}
