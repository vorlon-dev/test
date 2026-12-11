package p000;

/* JADX INFO: renamed from: bq */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0489bq implements r42 {

    /* JADX INFO: renamed from: a */
    public static final C0489bq f1675a = new C0489bq();

    /* JADX INFO: renamed from: b */
    public static final tf3 f1676b = new tf3("kotlin.Boolean", sf3.f15412o);

    @Override // p000.r42
    public final Object deserialize(nh0 nh0Var) {
        return Boolean.valueOf(nh0Var.mo3032t());
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return f1676b;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, Object obj) {
        tr0Var.mo10116n(((Boolean) obj).booleanValue());
    }
}
