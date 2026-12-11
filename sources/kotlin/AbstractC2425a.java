package kotlin;

/* JADX INFO: renamed from: kotlin.a */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2425a {
    /* JADX INFO: renamed from: a */
    public static final Result.Failure m6889a(Throwable th) {
        th.getClass();
        return new Result.Failure(th);
    }

    /* JADX INFO: renamed from: b */
    public static final void m6890b(Object obj) {
        if (obj instanceof Result.Failure) {
            throw ((Result.Failure) obj).exception;
        }
    }
}
