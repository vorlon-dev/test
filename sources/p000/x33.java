package p000;

import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class x33 extends pa4 implements ba1 {

    /* JADX INFO: renamed from: a */
    public int f18695a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ n91 f18696b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x33(n91 n91Var, Continuation<? super x33> continuation) {
        super(2, continuation);
        this.f18696b = n91Var;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        return new x33(this.f18696b, continuation);
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        return ((x33) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i = this.f18695a;
        if (i == 0) {
            AbstractC2425a.m6890b(obj);
            this.f18695a = 1;
            if (this.f18696b.invoke(this) == coroutine_suspended) {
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
