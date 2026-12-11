package p000;

import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class l73 extends pa4 implements n91 {

    /* JADX INFO: renamed from: a */
    public int f9714a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ r73 f9715b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ g73 f9716c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l73(r73 r73Var, g73 g73Var, Continuation<? super l73> continuation) {
        super(1, continuation);
        this.f9715b = r73Var;
        this.f9716c = g73Var;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Continuation continuation) {
        return new l73(this.f9715b, this.f9716c, continuation);
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        return ((l73) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i = this.f9714a;
        if (i == 0) {
            AbstractC2425a.m6890b(obj);
            go1 go1Var = this.f9715b.f14636b;
            this.f9714a = 1;
            StringBuilder sb = new StringBuilder("OutcomeEventsCache.saveUniqueOutcomeEventParams(eventParams: ");
            g73 g73Var = this.f9716c;
            sb.append(g73Var);
            sb.append(')');
            String string = sb.toString();
            qd2 qd2Var = qd2.f14085a;
            qd2.m9188c(gc2.DEBUG, string, null);
            Object objM11678K = ym4.m11678K(cj0.f2297b, new d83(g73Var, (e83) go1Var, null), this);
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
