package p000;

import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class xy3 extends pa4 implements n91 {

    /* JADX INFO: renamed from: a */
    public int f19279a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ yy3 f19280b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f19281c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xy3(yy3 yy3Var, String str, Continuation<? super xy3> continuation) {
        super(1, continuation);
        this.f19280b = yy3Var;
        this.f19281c = str;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Continuation continuation) {
        return new xy3(this.f19280b, this.f19281c, continuation);
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        return ((xy3) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i = this.f19279a;
        if (i == 0) {
            AbstractC2425a.m6890b(obj);
            eo1 eo1Var = this.f19280b.f20154a;
            this.f19279a = 1;
            r73 r73Var = (r73) eo1Var;
            if (r73Var.m9476h(this.f19281c, ((ow1) r73Var.f14635a).m8709d(), this) == coroutine_suspended) {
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
