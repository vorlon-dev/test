package p000;

import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class vy3 extends pa4 implements n91 {

    /* JADX INFO: renamed from: a */
    public int f17963a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ yy3 f17964b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f17965c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vy3(yy3 yy3Var, String str, Continuation<? super vy3> continuation) {
        super(1, continuation);
        this.f17964b = yy3Var;
        this.f17965c = str;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Continuation continuation) {
        return new vy3(this.f17964b, this.f17965c, continuation);
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        return ((vy3) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i = this.f17963a;
        if (i == 0) {
            AbstractC2425a.m6890b(obj);
            eo1 eo1Var = this.f17964b.f20154a;
            this.f17963a = 1;
            r73 r73Var = (r73) eo1Var;
            if (r73Var.m9474d(this.f17965c, 0.0f, 0L, ((ow1) r73Var.f14635a).m8709d(), this) == coroutine_suspended) {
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
