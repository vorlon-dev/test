package p000;

import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class hb2 extends pa4 implements ba1 {

    /* JADX INFO: renamed from: a */
    public int f6480a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ib2 f6481b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hb2(ib2 ib2Var, Continuation<? super hb2> continuation) {
        super(2, continuation);
        this.f6481b = ib2Var;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        return new hb2(this.f6481b, continuation);
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        return ((hb2) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i = this.f6480a;
        if (i == 0) {
            AbstractC2425a.m6890b(obj);
            C2972ws c2972ws = this.f6481b.f7117i;
            this.f6480a = 1;
            if (c2972ws.receive(this) == coroutine_suspended) {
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
