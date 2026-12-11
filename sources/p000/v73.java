package p000;

import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class v73 extends pa4 implements ba1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ e83 f17511a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ g73 f17512b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v73(e83 e83Var, g73 g73Var, Continuation<? super v73> continuation) {
        super(2, continuation);
        this.f17511a = e83Var;
        this.f17512b = g73Var;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        return new v73(this.f17511a, this.f17512b, continuation);
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        return ((v73) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        vz1.getCOROUTINE_SUSPENDED();
        AbstractC2425a.m6890b(obj);
        ((ch0) this.f17511a.f4147a).m1955a().m2848b("outcome", "timestamp = ?", new String[]{String.valueOf(this.f17512b.f5677e)});
        return Unit.INSTANCE;
    }
}
