package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class e74 implements r42 {

    /* JADX INFO: renamed from: a */
    public static final e74 f4140a = new e74();

    /* JADX INFO: renamed from: b */
    public static final tf3 f4141b = new tf3("kotlin.String", sf3.f15420w);

    @Override // p000.r42
    public final Object deserialize(nh0 nh0Var) {
        return nh0Var.mo3036y();
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return f4141b;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, Object obj) {
        String str = (String) obj;
        str.getClass();
        tr0Var.mo10120r(str);
    }
}
