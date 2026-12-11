package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class fy1 implements r42 {

    /* JADX INFO: renamed from: a */
    public static final fy1 f5452a = new fy1();

    /* JADX INFO: renamed from: b */
    public static final tf3 f5453b = new tf3("kotlin.Int", sf3.f15417t);

    @Override // p000.r42
    public final Object deserialize(nh0 nh0Var) {
        return Integer.valueOf(nh0Var.mo3022j());
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return f5453b;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, Object obj) {
        tr0Var.mo10119q(((Number) obj).intValue());
    }
}
