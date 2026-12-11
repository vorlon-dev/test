package p000;

import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class uc2 extends pa4 implements ba1 {

    /* JADX INFO: renamed from: a */
    public int f16890a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ oc2 f16891b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uc2(oc2 oc2Var, Continuation<? super uc2> continuation) {
        super(2, continuation);
        this.f16891b = oc2Var;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        return new uc2(this.f16891b, continuation);
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        return ((uc2) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i = this.f16890a;
        if (i == 0) {
            AbstractC2425a.m6890b(obj);
            ib2 ib2Var = this.f16891b.f11728l;
            this.f16890a = 1;
            Object objM4895a = ib2Var.m4895a(this);
            if (objM4895a != vz1.getCOROUTINE_SUSPENDED()) {
                objM4895a = Unit.INSTANCE;
            }
            if (objM4895a == coroutine_suspended) {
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
