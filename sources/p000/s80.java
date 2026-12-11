package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class s80 implements qa0 {

    /* JADX INFO: renamed from: a */
    public final fa0 f15240a;

    public s80(fa0 fa0Var) {
        this.f15240a = fa0Var;
    }

    @Override // p000.qa0
    public final fa0 getCoroutineContext() {
        return this.f15240a;
    }

    public final String toString() {
        return "CoroutineScope(coroutineContext=" + this.f15240a + ')';
    }
}
