package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ve2 implements r42 {

    /* JADX INFO: renamed from: a */
    public static final ve2 f17627a = new ve2();

    /* JADX INFO: renamed from: b */
    public static final tf3 f17628b = new tf3("kotlin.Long", sf3.f15418u);

    @Override // p000.r42
    public final Object deserialize(nh0 nh0Var) {
        return Long.valueOf(nh0Var.mo3025m());
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return f17628b;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, Object obj) {
        tr0Var.mo10112j(((Number) obj).longValue());
    }
}
