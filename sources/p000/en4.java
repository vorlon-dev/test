package p000;

import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class en4 implements r42 {

    /* JADX INFO: renamed from: a */
    public static final en4 f4485a = new en4();

    /* JADX INFO: renamed from: b */
    public static final vw1 f4486b = yk3.m11640a(BuiltinSerializersKt.serializer(C2931vt.f17849a), "kotlin.UByte");

    @Override // p000.r42
    public final Object deserialize(nh0 nh0Var) {
        return new an4(nh0Var.mo3023k(f4486b).mo3012C());
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return f4486b;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, Object obj) {
        tr0Var.mo10110g(f4486b).mo10109f(((an4) obj).f446a);
    }
}
