package p000;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class io4 implements r42 {

    /* JADX INFO: renamed from: b */
    public static final io4 f7447b = new io4();

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ js0 f7448a = new js0(Unit.INSTANCE);

    @Override // p000.r42
    public final Object deserialize(nh0 nh0Var) {
        this.f7448a.deserialize(nh0Var);
        return Unit.INSTANCE;
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return this.f7448a.getDescriptor();
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, Object obj) {
        Unit unit = (Unit) obj;
        unit.getClass();
        this.f7448a.serialize(tr0Var, unit);
    }
}
