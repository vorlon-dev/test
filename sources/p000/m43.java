package p000;

import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class m43 extends pa4 implements n91 {

    /* JADX INFO: renamed from: a */
    public int f10342a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ f43 f10343b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ sd2.C2788a f10344c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m43(f43 f43Var, sd2.C2788a c2788a, Continuation<? super m43> continuation) {
        super(1, continuation);
        this.f10343b = f43Var;
        this.f10344c = c2788a;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Continuation continuation) {
        return new m43(this.f10343b, this.f10344c, continuation);
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        return ((m43) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i = this.f10342a;
        if (i == 0) {
            AbstractC2425a.m6890b(obj);
            sd2 sd2Var = (sd2) this.f10343b.f4788w.getValue();
            this.f10342a = 1;
            if (sd2Var.m9811a(this.f10344c, this) == coroutine_suspended) {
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
