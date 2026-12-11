package p000;

import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class y54 extends pa4 implements n91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ z54 f19429a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y54(z54 z54Var, Continuation<? super y54> continuation) {
        super(1, continuation);
        this.f19429a = z54Var;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Continuation continuation) {
        return new y54(this.f19429a, continuation);
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        return ((y54) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        vz1.getCOROUTINE_SUSPENDED();
        AbstractC2425a.m6890b(obj);
        for (fp1 fp1Var : this.f19429a.f20348a.m11107b(fp1.class)) {
            try {
                fp1Var.start();
            } catch (Throwable th) {
                String strConcat = "OneSignal: Startable service failed: ".concat(fp1Var.getClass().getSimpleName());
                qd2 qd2Var = qd2.f14085a;
                qd2.m9188c(gc2.ERROR, strConcat, th);
            }
        }
        return Unit.INSTANCE;
    }
}
