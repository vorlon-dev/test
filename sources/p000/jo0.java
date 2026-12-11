package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class jo0 implements r42 {

    /* JADX INFO: renamed from: a */
    public static final jo0 f8586a = new jo0();

    /* JADX INFO: renamed from: b */
    public static final tf3 f8587b = new tf3("kotlin.Double", sf3.f15415r);

    @Override // p000.r42
    public final Object deserialize(nh0 nh0Var) {
        return Double.valueOf(nh0Var.mo3030r());
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return f8587b;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, Object obj) {
        tr0Var.mo10108e(((Number) obj).doubleValue());
    }
}
