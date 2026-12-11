package p000;

import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class av1 extends pa4 implements n91 {

    /* JADX INFO: renamed from: a */
    public int f1121a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ uu1 f1122b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ at1 f1123c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ jt1 f1124d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public av1(uu1 uu1Var, at1 at1Var, jt1 jt1Var, Continuation<? super av1> continuation) {
        super(1, continuation);
        this.f1122b = uu1Var;
        this.f1123c = at1Var;
        this.f1124d = jt1Var;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Continuation continuation) {
        return new av1(this.f1122b, this.f1123c, this.f1124d, continuation);
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        return ((av1) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i = this.f1121a;
        if (i == 0) {
            AbstractC2425a.m6890b(obj);
            this.f1121a = 1;
            if (uu1.m10440A(this.f1122b, this.f1123c, this.f1124d, this) == coroutine_suspended) {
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
