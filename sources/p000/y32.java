package p000;

import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class y32 extends pa4 implements n91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ a42 f19362a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f19363b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y32(a42 a42Var, String str, Continuation<? super y32> continuation) {
        super(1, continuation);
        this.f19362a = a42Var;
        this.f19363b = str;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Continuation continuation) {
        return new y32(this.f19362a, this.f19363b, continuation);
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        return ((y32) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        vz1.getCOROUTINE_SUSPENDED();
        AbstractC2425a.m6890b(obj);
        a42 a42Var = this.f19362a;
        a42Var.f75e.m9398a(new x32(a42Var, this.f19363b));
        return Unit.INSTANCE;
    }
}
