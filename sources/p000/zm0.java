package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class zm0 extends Exception {

    /* JADX INFO: renamed from: a */
    public final Throwable f20621a;

    public zm0(Throwable th, ha0 ha0Var, fa0 fa0Var) {
        super("Coroutine dispatcher " + ha0Var + " threw an exception, context = " + fa0Var, th);
        this.f20621a = th;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.f20621a;
    }
}
