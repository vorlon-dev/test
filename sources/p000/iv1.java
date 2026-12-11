package p000;

import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class iv1 extends pa4 implements n91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ uu1 f7552a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iv1(uu1 uu1Var, Continuation<? super iv1> continuation) {
        super(1, continuation);
        this.f7552a = uu1Var;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Continuation continuation) {
        return new iv1(this.f7552a, continuation);
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        return ((iv1) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        vz1.getCOROUTINE_SUSPENDED();
        AbstractC2425a.m6890b(obj);
        ((rs1) this.f7552a.f17213D).m9643a();
        return Unit.INSTANCE;
    }
}
