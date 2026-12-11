package p000;

import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class uy3 extends pa4 implements n91 {

    /* JADX INFO: renamed from: a */
    public int f17361a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ty3 f17362b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ long f17363c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uy3(ty3 ty3Var, long j, Continuation<? super uy3> continuation) {
        super(1, continuation);
        this.f17362b = ty3Var;
        this.f17363c = j;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Continuation continuation) {
        return new uy3(this.f17362b, this.f17363c, continuation);
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        return ((uy3) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i = this.f17361a;
        if (i == 0) {
            AbstractC2425a.m6890b(obj);
            eo1 eo1Var = this.f17362b.f16605f;
            this.f17361a = 1;
            r73 r73Var = (r73) eo1Var;
            if (r73Var.m9474d("os__session_duration", 0.0f, this.f17363c, ((ow1) r73Var.f14635a).m8709d(), this) == coroutine_suspended) {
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
