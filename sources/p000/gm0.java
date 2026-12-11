package p000;

import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class gm0 extends pa4 implements n91 {

    /* JADX INFO: renamed from: a */
    public int f6019a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ im0 f6020b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gm0(im0 im0Var, Continuation<? super gm0> continuation) {
        super(1, continuation);
        this.f6020b = im0Var;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Continuation continuation) {
        return new gm0(this.f6020b, continuation);
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        return ((gm0) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i = this.f6019a;
        if (i == 0) {
            AbstractC2425a.m6890b(obj);
            xn1 xn1Var = this.f6020b.f7304d;
            this.f6019a = 1;
            if (xn1Var.mo2003b(true, this) == coroutine_suspended) {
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
