package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class e24 implements r42 {

    /* JADX INFO: renamed from: a */
    public static final e24 f4048a = new e24();

    /* JADX INFO: renamed from: b */
    public static final tf3 f4049b = new tf3("kotlin.Short", sf3.f15419v);

    @Override // p000.r42
    public final Object deserialize(nh0 nh0Var) {
        return Short.valueOf(nh0Var.mo3027o());
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return f4049b;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, Object obj) {
        tr0Var.mo10115m(((Number) obj).shortValue());
    }
}
