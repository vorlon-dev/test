package p000;

import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class dz2 extends pa4 implements ba1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ yy2 f3984a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dz2(yy2 yy2Var, Continuation<? super dz2> continuation) {
        super(2, continuation);
        this.f3984a = yy2Var;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        return new dz2(this.f3984a, continuation);
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        return ((dz2) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        vz1.getCOROUTINE_SUSPENDED();
        AbstractC2425a.m6890b(obj);
        yy2 yy2Var = this.f3984a;
        mp1 mp1Var = yy2Var.f20152d;
        String strValueOf = String.valueOf((System.currentTimeMillis() / 1000) - 604800);
        strValueOf.getClass();
        ((ch0) yy2Var.f20151c).m1955a().m2848b("notification", "created_time < ?", new String[]{strValueOf});
        return Unit.INSTANCE;
    }
}
