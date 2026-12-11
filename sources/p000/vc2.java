package p000;

import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class vc2 extends pa4 implements ba1 {

    /* JADX INFO: renamed from: a */
    public int f17581a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ oc2 f17582b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vc2(oc2 oc2Var, Continuation<? super vc2> continuation) {
        super(2, continuation);
        this.f17582b = oc2Var;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        return new vc2(this.f17582b, continuation);
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        return ((vc2) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i = this.f17581a;
        if (i != 0) {
            if (i == 1) {
                AbstractC2425a.m6890b(obj);
                return obj;
            }
            C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC2425a.m6890b(obj);
        uc2 uc2Var = new uc2(this.f17582b, null);
        this.f17581a = 1;
        Object objM9064D = q65.m9064D(5000L, uc2Var, this);
        return objM9064D == coroutine_suspended ? coroutine_suspended : objM9064D;
    }
}
