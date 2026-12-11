package p000;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: tw */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2850tw extends AbstractC2811sw {
    @Override // p000.AbstractC2675pw
    /* JADX INFO: renamed from: e */
    public final AbstractC2675pw mo3949e(fa0 fa0Var, int i, EnumC2805ss enumC2805ss) {
        return new C2850tw(this.f15715d, fa0Var, i, enumC2805ss);
    }

    @Override // p000.AbstractC2811sw
    /* JADX INFO: renamed from: g */
    public final Object mo9917g(y21 y21Var, Continuation continuation) {
        Object objCollect = this.f15715d.collect(y21Var, continuation);
        return objCollect == vz1.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }
}
