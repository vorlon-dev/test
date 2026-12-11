package p000;

import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class n43 extends pa4 implements n91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ f43 f10966a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ie2.C1568a f10967b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n43(f43 f43Var, ie2.C1568a c1568a, Continuation<? super n43> continuation) {
        super(1, continuation);
        this.f10966a = f43Var;
        this.f10967b = c1568a;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Continuation continuation) {
        return new n43(this.f10966a, this.f10967b, continuation);
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        return ((n43) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        vz1.getCOROUTINE_SUSPENDED();
        AbstractC2425a.m6890b(obj);
        ie2 ie2Var = (ie2) this.f10966a.f4789x.getValue();
        ie2Var.getClass();
        ie2.C1568a c1568a = this.f10967b;
        c1568a.getClass();
        ((z53) ie2Var.f7160c).m11886d(new be2(c1568a.f7165a, c1568a.f7166b, null, null, null, 24, null), false);
        return Unit.INSTANCE;
    }
}
