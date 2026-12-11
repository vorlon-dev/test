package p000;

import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class qd1 extends pa4 implements n91 {

    /* JADX INFO: renamed from: a */
    public int f14083a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ pd1.C2654b f14084b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qd1(pd1.C2654b c2654b, Continuation<? super qd1> continuation) {
        super(1, continuation);
        this.f14084b = c2654b;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Continuation continuation) {
        return new qd1(this.f14084b, continuation);
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        return ((qd1) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i = this.f14083a;
        if (i == 0) {
            AbstractC2425a.m6890b(obj);
            pd1 pd1Var = this.f14084b.f13351a;
            this.f14083a = 1;
            if (pd1Var.m8831b(this) == coroutine_suspended) {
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
