package p000;

import java.util.Iterator;
import java.util.List;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ot0 extends pa4 implements n91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ qt0 f12899a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ n91 f12900b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ot0(qt0 qt0Var, n91 n91Var, Continuation<? super ot0> continuation) {
        super(1, continuation);
        this.f12899a = qt0Var;
        this.f12900b = n91Var;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Continuation continuation) {
        return new ot0(this.f12899a, this.f12900b, continuation);
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        return ((ot0) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        List listM4386b1;
        vz1.getCOROUTINE_SUSPENDED();
        AbstractC2425a.m6890b(obj);
        qt0 qt0Var = this.f12899a;
        synchronized (qt0Var.f14378a) {
            listM4386b1 = h10.m4386b1(qt0Var.f14378a);
        }
        Iterator it = listM4386b1.iterator();
        while (it.hasNext()) {
            this.f12900b.invoke(it.next());
        }
        return Unit.INSTANCE;
    }
}
