package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class m64 extends RuntimeException {

    /* JADX INFO: renamed from: a */
    public final j64 f10377a;

    /* JADX INFO: renamed from: b */
    public final fl2 f10378b;

    /* JADX INFO: renamed from: c */
    public final boolean f10379c;

    public m64(j64 j64Var, fl2 fl2Var) {
        super(j64.m6327c(j64Var), j64Var.f8232c);
        this.f10377a = j64Var;
        this.f10378b = fl2Var;
        this.f10379c = true;
        fillInStackTrace();
    }

    @Override // java.lang.Throwable
    public final synchronized Throwable fillInStackTrace() {
        return this.f10379c ? super.fillInStackTrace() : this;
    }
}
