package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class w21 implements r42 {

    /* JADX INFO: renamed from: a */
    public static final w21 f18028a = new w21();

    /* JADX INFO: renamed from: b */
    public static final tf3 f18029b = new tf3("kotlin.Float", sf3.f15416s);

    @Override // p000.r42
    public final Object deserialize(nh0 nh0Var) {
        return Float.valueOf(nh0Var.mo3028p());
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return f18029b;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, Object obj) {
        tr0Var.mo10117o(((Number) obj).floatValue());
    }
}
