package p000;

import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class qu4 extends pa4 implements n91 {

    /* JADX INFO: renamed from: a */
    public int f14408a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ju4 f14409b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f14410c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qu4(ju4 ju4Var, int i, Continuation<? super qu4> continuation) {
        super(1, continuation);
        this.f14409b = ju4Var;
        this.f14410c = i;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Continuation continuation) {
        return new qu4(this.f14409b, this.f14410c, continuation);
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        return ((qu4) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i = this.f14408a;
        if (i == 0) {
            AbstractC2425a.m6890b(obj);
            Integer num = new Integer(this.f14410c);
            this.f14408a = 1;
            ju4.C2384a c2384a = ju4.Companion;
            if (this.f14409b.m6598j(num, this) == coroutine_suspended) {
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
