package p000;

import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class r03 extends pa4 implements n91 {

    /* JADX INFO: renamed from: a */
    public int f14498a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ o03 f14499b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f14500c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r03(o03 o03Var, String str, Continuation<? super r03> continuation) {
        super(1, continuation);
        this.f14499b = o03Var;
        this.f14500c = str;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Continuation continuation) {
        return new r03(this.f14499b, this.f14500c, continuation);
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        return ((r03) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i = this.f14498a;
        if (i == 0) {
            AbstractC2425a.m6890b(obj);
            pn1 pn1Var = this.f14499b.f11508d;
            this.f14498a = 1;
            kj0 kj0Var = in0.f7320a;
            Object objM11678K = ym4.m11678K(cj0.f2297b, new a03((yy2) pn1Var, this.f14500c, null), this);
            if (objM11678K != vz1.getCOROUTINE_SUSPENDED()) {
                objM11678K = Unit.INSTANCE;
            }
            if (objM11678K == coroutine_suspended) {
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
