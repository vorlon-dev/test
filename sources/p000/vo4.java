package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class vo4 extends UnsupportedOperationException {

    /* JADX INFO: renamed from: a */
    public final sw0 f17790a;

    public vo4(sw0 sw0Var) {
        this.f17790a = sw0Var;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return "Missing ".concat(String.valueOf(this.f17790a));
    }
}
