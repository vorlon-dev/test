package p000;

import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class p03 extends pa4 implements n91 {

    /* JADX INFO: renamed from: a */
    public int f13047a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ o03 f13048b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p03(o03 o03Var, Continuation<? super p03> continuation) {
        super(1, continuation);
        this.f13048b = o03Var;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Continuation continuation) {
        return new p03(this.f13048b, continuation);
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        return ((p03) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i = this.f13047a;
        if (i == 0) {
            AbstractC2425a.m6890b(obj);
            pn1 pn1Var = this.f13048b.f11508d;
            this.f13047a = 1;
            kj0 kj0Var = in0.f7320a;
            Object objM11678K = ym4.m11678K(cj0.f2297b, new c03((yy2) pn1Var, null), this);
            if (objM11678K != vz1.getCOROUTINE_SUSPENDED()) {
                objM11678K = Unit.INSTANCE;
            }
            if (objM11678K == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC2425a.m6890b(obj);
        }
        return Unit.INSTANCE;
    }
}
