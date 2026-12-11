package p000;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: sw */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2811sw extends AbstractC2675pw {

    /* JADX INFO: renamed from: d */
    public final x21 f15715d;

    public AbstractC2811sw(x21 x21Var, fa0 fa0Var, int i, EnumC2805ss enumC2805ss) {
        super(fa0Var, i, enumC2805ss);
        this.f15715d = x21Var;
    }

    @Override // p000.AbstractC2675pw, p000.x21
    public final Object collect(y21 y21Var, Continuation continuation) throws Throwable {
        if (this.f13721b == -3) {
            fa0 context = continuation.getContext();
            Boolean bool = Boolean.FALSE;
            C2996xd c2996xd = new C2996xd(11);
            fa0 fa0Var = this.f13720a;
            fa0 fa0VarPlus = !((Boolean) fa0Var.fold(bool, c2996xd)).booleanValue() ? context.plus(fa0Var) : vx5.m10763b(context, fa0Var, false);
            if (nz1.m7903b(fa0VarPlus, context)) {
                Object objMo9917g = mo9917g(y21Var, continuation);
                return objMo9917g == vz1.getCOROUTINE_SUSPENDED() ? objMo9917g : Unit.INSTANCE;
            }
            jg1 jg1Var = jg1.f8423b;
            if (nz1.m7903b(fa0VarPlus.get(jg1Var), context.get(jg1Var))) {
                fa0 context2 = continuation.getContext();
                if (!(y21Var instanceof pw3) && !(y21Var instanceof ju2)) {
                    y21Var = new l31(y21Var, context2);
                }
                Object objM4035u = g36.m4035u(fa0VarPlus, y21Var, AbstractC2606oe.m8070Y(fa0VarPlus), new C2131iv(this, null, 2), continuation);
                return objM4035u == vz1.getCOROUTINE_SUSPENDED() ? objM4035u : Unit.INSTANCE;
            }
        }
        Object objCollect = super.collect(y21Var, continuation);
        return objCollect == vz1.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }

    @Override // p000.AbstractC2675pw
    /* JADX INFO: renamed from: d */
    public final Object mo3948d(pg3 pg3Var, Continuation continuation) {
        Object objMo9917g = mo9917g(new pw3(pg3Var), continuation);
        return objMo9917g == vz1.getCOROUTINE_SUSPENDED() ? objMo9917g : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: g */
    public abstract Object mo9917g(y21 y21Var, Continuation continuation);

    @Override // p000.AbstractC2675pw
    public final String toString() {
        return this.f15715d + " -> " + super.toString();
    }
}
