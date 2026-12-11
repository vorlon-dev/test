package p000;

import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class qn4 implements r42 {

    /* JADX INFO: renamed from: a */
    public static final qn4 f14271a = new qn4();

    /* JADX INFO: renamed from: b */
    public static final vw1 f14272b = yk3.m11640a(BuiltinSerializersKt.serializer(le2.f9850a), "kotlin.ULong");

    @Override // p000.r42
    public final Object deserialize(nh0 nh0Var) {
        return new mn4(nh0Var.mo3023k(f14272b).mo3025m());
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return f14272b;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, Object obj) {
        tr0Var.mo10110g(f14272b).mo10112j(((mn4) obj).f10711a);
    }
}
