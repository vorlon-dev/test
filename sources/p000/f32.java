package p000;

import kotlinx.serialization.json.JsonNull;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class f32 implements r42 {

    /* JADX INFO: renamed from: a */
    public static final f32 f4756a = new f32();

    /* JADX INFO: renamed from: b */
    public static final yw3 f4757b = t93.m9970e("kotlinx.serialization.json.JsonNull", bx3.f1837o, new ww3[0]);

    @Override // p000.r42
    public final Object deserialize(nh0 nh0Var) {
        pd6.m8864f(nh0Var);
        if (nh0Var.mo3010A()) {
            throw new r22("Expected 'null' literal");
        }
        return JsonNull.INSTANCE;
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return f4757b;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, Object obj) {
        ((JsonNull) obj).getClass();
        pd6.m8862e(tr0Var);
        tr0Var.mo10113k();
    }
}
