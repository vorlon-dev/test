package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class k64 extends Exception {

    /* JADX INFO: renamed from: a */
    public final j64 f8974a;

    /* JADX INFO: renamed from: b */
    public final boolean f8975b;

    public k64(j64 j64Var) {
        super(j64.m6327c(j64Var), j64Var.f8232c);
        this.f8974a = j64Var;
        this.f8975b = true;
        fillInStackTrace();
    }

    @Override // java.lang.Throwable
    public final synchronized Throwable fillInStackTrace() {
        return this.f8975b ? super.fillInStackTrace() : this;
    }
}
