package p000;

import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class gw2 extends pa4 implements ba1 {

    /* JADX INFO: renamed from: a */
    public int f6213a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ lw2 f6214b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ xy2 f6215c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ yl3 f6216d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ ou2 f6217e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gw2(lw2 lw2Var, xy2 xy2Var, yl3 yl3Var, ou2 ou2Var, Continuation<? super gw2> continuation) {
        super(2, continuation);
        this.f6214b = lw2Var;
        this.f6215c = xy2Var;
        this.f6216d = yl3Var;
        this.f6217e = ou2Var;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        return new gw2(this.f6214b, this.f6215c, this.f6216d, this.f6217e, continuation);
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        return ((gw2) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i = this.f6213a;
        if (i == 0) {
            AbstractC2425a.m6890b(obj);
            n54 n54VarM11260b = xd4.m11260b(new fw2(this.f6214b, this.f6215c, this.f6216d, this.f6217e, null));
            this.f6213a = 1;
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
