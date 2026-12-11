package kotlinx.serialization;

import p000.kx3;
import p000.nh0;
import p000.r42;
import p000.tr0;
import p000.ww3;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ContextualSerializer<T> implements r42 {
    private final r42 serializer(kx3 kx3Var) {
        kx3Var.mo2828a(null, null);
        throw null;
    }

    @Override // p000.r42
    public final Object deserialize(nh0 nh0Var) {
        return nh0Var.mo3031s(serializer(nh0Var.mo7732a()));
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return null;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, Object obj) {
        obj.getClass();
        tr0Var.mo10114l(serializer(tr0Var.mo10106a()), obj);
    }
}
