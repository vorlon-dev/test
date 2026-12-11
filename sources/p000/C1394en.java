package p000;

import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: en */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1394en extends pa4 implements ba1 {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f4480a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C0041an f4481b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1394en(C0041an c0041an, Continuation<? super C1394en> continuation) {
        super(2, continuation);
        this.f4481b = c0041an;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        C1394en c1394en = new C1394en(this.f4481b, continuation);
        c1394en.f4480a = obj;
        return c1394en;
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        return ((C1394en) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        vz1.getCOROUTINE_SUSPENDED();
        AbstractC2425a.m6890b(obj);
        qa0 qa0Var = (qa0) this.f4480a;
        qd2 qd2Var = qd2.f14085a;
        qd2.m9188c(gc2.DEBUG, "OSBackground sync, calling initWithContext", null);
        co4 co4Var = in0.f7321b;
        C0041an c0041an = this.f4481b;
        c0041an.f436f = ym4.m11704s(qa0Var, co4Var, new C1324dn(c0041an, null), 2);
        return Unit.INSTANCE;
    }
}
