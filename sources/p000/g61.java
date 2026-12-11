package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class g61 implements x34 {

    /* JADX INFO: renamed from: a */
    public final x34 f5651a;

    public g61(x34 x34Var) {
        x34Var.getClass();
        this.f5651a = x34Var;
    }

    @Override // p000.x34
    /* JADX INFO: renamed from: c */
    public final ze4 mo3070c() {
        return this.f5651a.mo3070c();
    }

    @Override // p000.x34, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f5651a.close();
    }

    @Override // p000.x34, java.io.Flushable
    public void flush() {
        this.f5651a.flush();
    }

    public final String toString() {
        return getClass().getSimpleName() + '(' + this.f5651a + ')';
    }

    @Override // p000.x34
    /* JADX INFO: renamed from: v */
    public void mo3071v(long j, C2714qs c2714qs) {
        this.f5651a.mo3071v(j, c2714qs);
    }
}
