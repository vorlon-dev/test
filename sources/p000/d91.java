package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class d91 extends RuntimeException {

    /* JADX INFO: renamed from: a */
    public final int f3525a;

    /* JADX INFO: renamed from: b */
    public final Throwable f3526b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d91(int i, Throwable th) {
        super(th);
        if (i == 0) {
            throw null;
        }
        this.f3525a = i;
        this.f3526b = th;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.f3526b;
    }
}
