package p000;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: xw */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C3018xw extends AbstractC2811sw {

    /* JADX INFO: renamed from: e */
    public final o31 f19235e;

    public C3018xw(o31 o31Var, x21 x21Var, fa0 fa0Var, int i, EnumC2805ss enumC2805ss) {
        super(x21Var, fa0Var, i, enumC2805ss);
        this.f19235e = o31Var;
    }

    @Override // p000.AbstractC2675pw
    /* JADX INFO: renamed from: e */
    public final AbstractC2675pw mo3949e(fa0 fa0Var, int i, EnumC2805ss enumC2805ss) {
        return new C3018xw(this.f19235e, this.f15715d, fa0Var, i, enumC2805ss);
    }

    @Override // p000.AbstractC2811sw
    /* JADX INFO: renamed from: g */
    public final Object mo9917g(y21 y21Var, Continuation continuation) throws Throwable {
        Object objM10298q = u30.m10298q(new C2893uw(this, y21Var, null), continuation);
        return objM10298q == vz1.getCOROUTINE_SUSPENDED() ? objM10298q : Unit.INSTANCE;
    }
}
