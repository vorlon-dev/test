package p000;

/* JADX INFO: renamed from: xt */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C3015xt implements r42 {

    /* JADX INFO: renamed from: a */
    public static final C3015xt f19164a = new C3015xt();

    /* JADX INFO: renamed from: b */
    public static final tf3 f19165b = new tf3("kotlin.Byte", sf3.f15413p);

    @Override // p000.r42
    public final Object deserialize(nh0 nh0Var) {
        return Byte.valueOf(nh0Var.mo3012C());
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return f19165b;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, Object obj) {
        tr0Var.mo10109f(((Number) obj).byteValue());
    }
}
