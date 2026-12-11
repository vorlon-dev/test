package p000;

import java.util.Map;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.json.C2428c;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class h32 implements r42 {

    /* JADX INFO: renamed from: a */
    public static final h32 f6315a = new h32();

    /* JADX INFO: renamed from: b */
    public static final g32 f6316b = g32.f5572b;

    @Override // p000.r42
    public final Object deserialize(nh0 nh0Var) {
        pd6.m8864f(nh0Var);
        return new C2428c((Map) BuiltinSerializersKt.m6899a(BuiltinSerializersKt.serializer(a74.f140a), v22.f17429a).deserialize(nh0Var));
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return f6316b;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, Object obj) {
        C2428c c2428c = (C2428c) obj;
        c2428c.getClass();
        pd6.m8862e(tr0Var);
        BuiltinSerializersKt.m6899a(BuiltinSerializersKt.serializer(a74.f140a), v22.f17429a).serialize(tr0Var, c2428c);
    }
}
