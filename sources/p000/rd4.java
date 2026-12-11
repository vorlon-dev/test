package p000;

import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class rd4 extends pa4 implements n91 {

    /* JADX INFO: renamed from: a */
    public int f14700a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ n91 f14701b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rd4(n91 n91Var, Continuation<? super rd4> continuation) {
        super(1, continuation);
        this.f14701b = n91Var;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Continuation continuation) {
        return new rd4(this.f14701b, continuation);
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        return ((rd4) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i = this.f14700a;
        if (i == 0) {
            AbstractC2425a.m6890b(obj);
            qd4 qd4Var = new qd4(this.f14701b, null);
            this.f14700a = 1;
            if (xd4.m11266h(qd4Var, this) == coroutine_suspended) {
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
