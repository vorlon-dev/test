package p000;

import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class iw2 extends pa4 implements ba1 {

    /* JADX INFO: renamed from: a */
    public int f7571a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ lw2 f7572b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ n03 f7573c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ yl3 f7574d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ ou2 f7575e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iw2(lw2 lw2Var, n03 n03Var, yl3 yl3Var, ou2 ou2Var, Continuation<? super iw2> continuation) {
        super(2, continuation);
        this.f7572b = lw2Var;
        this.f7573c = n03Var;
        this.f7574d = yl3Var;
        this.f7575e = ou2Var;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        return new iw2(this.f7572b, this.f7573c, this.f7574d, this.f7575e, continuation);
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        return ((iw2) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i = this.f7571a;
        if (i == 0) {
            AbstractC2425a.m6890b(obj);
            n54 n54VarM11260b = xd4.m11260b(new hw2(this.f7572b, this.f7573c, this.f7574d, this.f7575e, null));
            this.f7571a = 1;
            if (n54VarM11260b.join(this) == coroutine_suspended) {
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
