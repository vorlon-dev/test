package p000;

/* JADX INFO: renamed from: w */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2939w implements da0 {
    private final ea0 key;

    public AbstractC2939w(ea0 ea0Var) {
        ea0Var.getClass();
        this.key = ea0Var;
    }

    @Override // p000.fa0
    public /* bridge */ <R> R fold(R r, ba1 ba1Var) {
        return (R) rl5.m9593h(this, r, ba1Var);
    }

    @Override // p000.fa0
    public /* bridge */ <E extends da0> E get(ea0 ea0Var) {
        return (E) rl5.m9594i(this, ea0Var);
    }

    @Override // p000.da0
    public ea0 getKey() {
        return this.key;
    }

    @Override // p000.fa0
    public /* bridge */ fa0 minusKey(ea0 ea0Var) {
        return rl5.m9598r(this, ea0Var);
    }

    @Override // p000.fa0
    public /* bridge */ fa0 plus(fa0 fa0Var) {
        return rl5.m9600t(this, fa0Var);
    }
}
