package p000;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: qw */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class C2718qw extends AbstractC2675pw {

    /* JADX INFO: renamed from: d */
    public final ba1 f14423d;

    public C2718qw(ba1 ba1Var, fa0 fa0Var, int i, EnumC2805ss enumC2805ss) {
        super(fa0Var, i, enumC2805ss);
        this.f14423d = ba1Var;
    }

    @Override // p000.AbstractC2675pw
    /* JADX INFO: renamed from: d */
    public Object mo3948d(pg3 pg3Var, Continuation continuation) {
        Object objInvoke = this.f14423d.invoke(pg3Var, continuation);
        return objInvoke == vz1.getCOROUTINE_SUSPENDED() ? objInvoke : Unit.INSTANCE;
    }

    @Override // p000.AbstractC2675pw
    /* JADX INFO: renamed from: e */
    public AbstractC2675pw mo3949e(fa0 fa0Var, int i, EnumC2805ss enumC2805ss) {
        return new C2718qw(this.f14423d, fa0Var, i, enumC2805ss);
    }

    @Override // p000.AbstractC2675pw
    public final String toString() {
        return "block[" + this.f14423d + "] -> " + super.toString();
    }
}
