package p000;

import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class f63 extends pa4 implements ba1 {

    /* JADX INFO: renamed from: a */
    public int f4849a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ pt4 f4850b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f63(pt4 pt4Var, Continuation<? super f63> continuation) {
        super(2, continuation);
        this.f4850b = pt4Var;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        return new f63(this.f4850b, continuation);
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        return ((f63) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i = this.f4849a;
        if (i == 0) {
            AbstractC2425a.m6890b(obj);
            this.f4849a = 1;
            Object objReceive = this.f4850b.f13669a.receive(this);
            return objReceive == coroutine_suspended ? coroutine_suspended : objReceive;
        }
        if (i == 1) {
            AbstractC2425a.m6890b(obj);
            return obj;
        }
        C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
