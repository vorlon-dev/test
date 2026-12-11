package p000;

import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class bu1 extends pa4 implements n91 {

    /* JADX INFO: renamed from: a */
    public int f1755a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ut1 f1756b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bu1(ut1 ut1Var, Continuation<? super bu1> continuation) {
        super(1, continuation);
        this.f1756b = ut1Var;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Continuation continuation) {
        return new bu1(this.f1756b, continuation);
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        return ((bu1) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i = this.f1755a;
        if (i == 0) {
            AbstractC2425a.m6890b(obj);
            this.f1755a = 1;
            ut1.C2886a c2886a = ut1.Companion;
            if (this.f1756b.m10434g(this) == coroutine_suspended) {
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
