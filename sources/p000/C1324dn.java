package p000;

import java.util.Iterator;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: dn */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1324dn extends pa4 implements ba1 {

    /* JADX INFO: renamed from: a */
    public Iterator f3816a;

    /* JADX INFO: renamed from: b */
    public int f3817b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C0041an f3818c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1324dn(C0041an c0041an, Continuation<? super C1324dn> continuation) {
        super(2, continuation);
        this.f3818c = c0041an;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        return new C1324dn(this.f3818c, continuation);
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        return ((C1324dn) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        Iterator it;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i = this.f3817b;
        if (i == 0) {
            AbstractC2425a.m6890b(obj);
            C0041an c0041an = this.f3818c;
            synchronized (c0041an.f434d) {
                c0041an.f435e = 0L;
                Unit unit = Unit.INSTANCE;
            }
            it = this.f3818c.f432b.iterator();
        } else {
            if (i != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = this.f3816a;
            AbstractC2425a.m6890b(obj);
        }
        while (it.hasNext()) {
            gk1 gk1Var = (gk1) it.next();
            this.f3816a = it;
            this.f3817b = 1;
            if (gk1Var.mo4085b() == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        C0041an.m415a(this.f3818c);
        return Unit.INSTANCE;
    }
}
