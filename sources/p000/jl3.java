package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class jl3 implements c64, x21, ra1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ e64 f8546a;
    private final f12 job = null;

    public jl3(e64 e64Var) {
        this.f8546a = e64Var;
    }

    @Override // p000.ra1
    /* JADX INFO: renamed from: b */
    public final x21 mo3321b(fa0 fa0Var, int i, EnumC2805ss enumC2805ss) {
        return pd6.m8880s(this, fa0Var, i, enumC2805ss);
    }

    @Override // p000.x21
    public final Object collect(y21 y21Var, Continuation continuation) {
        return this.f8546a.collect(y21Var, continuation);
    }
}
