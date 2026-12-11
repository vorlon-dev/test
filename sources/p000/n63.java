package p000;

import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class n63 extends pa4 implements ba1 {

    /* JADX INFO: renamed from: a */
    public int f10995a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ z53 f10996b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n63(z53 z53Var, Continuation<? super n63> continuation) {
        super(2, continuation);
        this.f10996b = z53Var;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        return new n63(this.f10996b, continuation);
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        return ((n63) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i = this.f10995a;
        if (i != 0) {
            if (i == 1) {
                AbstractC2425a.m6890b(obj);
                return obj;
            }
            C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC2425a.m6890b(obj);
        pt4 pt4Var = this.f10996b.f20337z;
        this.f10995a = 1;
        Object objReceive = pt4Var.f13669a.receive(this);
        return objReceive == coroutine_suspended ? coroutine_suspended : objReceive;
    }
}
