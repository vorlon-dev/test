package p000;

import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class kn4 implements r42 {

    /* JADX INFO: renamed from: a */
    public static final kn4 f9356a = new kn4();

    /* JADX INFO: renamed from: b */
    public static final vw1 f9357b = yk3.m11640a(BuiltinSerializersKt.serializer(zx1.f20808a), "kotlin.UInt");

    @Override // p000.r42
    public final Object deserialize(nh0 nh0Var) {
        return new gn4(nh0Var.mo3023k(f9357b).mo3022j());
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return f9357b;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, Object obj) {
        tr0Var.mo10110g(f9357b).mo10119q(((gn4) obj).f6039a);
    }
}
