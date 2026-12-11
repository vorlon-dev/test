package p000;

import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class kd4 extends pa4 implements n91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ l91 f9118a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kd4(l91 l91Var, Continuation<? super kd4> continuation) {
        super(1, continuation);
        this.f9118a = l91Var;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Continuation continuation) {
        return new kd4(this.f9118a, continuation);
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        return ((kd4) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        vz1.getCOROUTINE_SUSPENDED();
        AbstractC2425a.m6890b(obj);
        this.f9118a.invoke();
        return Unit.INSTANCE;
    }
}
