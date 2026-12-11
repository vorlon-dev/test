package p000;

import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ia2 extends pa4 implements n91 {

    /* JADX INFO: renamed from: a */
    public int f7096a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ na2 f7097b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ia2(na2 na2Var, Continuation<? super ia2> continuation) {
        super(1, continuation);
        this.f7097b = na2Var;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Continuation continuation) {
        return new ia2(this.f7097b, continuation);
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        return ((ia2) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i = this.f7096a;
        if (i == 0) {
            AbstractC2425a.m6890b(obj);
            this.f7096a = 1;
            if (na2.m7708d(this.f7097b, this) == coroutine_suspended) {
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
