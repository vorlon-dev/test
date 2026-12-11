package p000;

/* JADX INFO: renamed from: hy */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1549hy implements r42 {

    /* JADX INFO: renamed from: a */
    public static final C1549hy f6857a = new C1549hy();

    /* JADX INFO: renamed from: b */
    public static final tf3 f6858b = new tf3("kotlin.Char", sf3.f15414q);

    @Override // p000.r42
    public final Object deserialize(nh0 nh0Var) {
        return Character.valueOf(nh0Var.mo3033u());
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return f6858b;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, Object obj) {
        tr0Var.mo10118p(((Character) obj).charValue());
    }
}
