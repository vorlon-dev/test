package p000;

import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class my2 extends pa4 implements ba1 {

    /* JADX INFO: renamed from: a */
    public int f10872a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ iy2 f10873b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public my2(iy2 iy2Var, Continuation<? super my2> continuation) {
        super(2, continuation);
        this.f10873b = iy2Var;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        return new my2(this.f10873b, continuation);
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        return ((my2) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i = this.f10872a;
        if (i != 0) {
            if (i == 1) {
                AbstractC2425a.m6890b(obj);
                return obj;
            }
            C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC2425a.m6890b(obj);
        nt4 nt4Var = this.f10873b.f7626w;
        this.f10872a = 1;
        Object objReceive = nt4Var.f11356a.receive(this);
        return objReceive == coroutine_suspended ? coroutine_suspended : objReceive;
    }
}
