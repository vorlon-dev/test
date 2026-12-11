package p000;

import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class wn4 implements r42 {

    /* JADX INFO: renamed from: a */
    public static final wn4 f18475a = new wn4();

    /* JADX INFO: renamed from: b */
    public static final vw1 f18476b = yk3.m11640a(BuiltinSerializersKt.serializer(d24.f3407a), "kotlin.UShort");

    @Override // p000.r42
    public final Object deserialize(nh0 nh0Var) {
        return new sn4(nh0Var.mo3023k(f18476b).mo3027o());
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return f18476b;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, Object obj) {
        tr0Var.mo10110g(f18476b).mo10115m(((sn4) obj).f15604a);
    }
}
