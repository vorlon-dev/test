package p000;

import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class xu1 extends pa4 implements n91 {

    /* JADX INFO: renamed from: a */
    public int f19186a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ uu1 f19187b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ yr3 f19188c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xu1(uu1 uu1Var, yr3 yr3Var, Continuation<? super xu1> continuation) {
        super(1, continuation);
        this.f19187b = uu1Var;
        this.f19188c = yr3Var;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Continuation continuation) {
        return new xu1(this.f19187b, this.f19188c, continuation);
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        return ((xu1) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i = this.f19186a;
        if (i == 0) {
            AbstractC2425a.m6890b(obj);
            this.f19186a = 1;
            if (uu1.m10442u(this.f19187b, this.f19188c, this) == coroutine_suspended) {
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
