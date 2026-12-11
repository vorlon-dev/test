package p000;

import java.util.Iterator;
import java.util.List;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class pt0 extends pa4 implements ba1 {

    /* JADX INFO: renamed from: a */
    public Iterator f13660a;

    /* JADX INFO: renamed from: b */
    public int f13661b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ qt0 f13662c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ ba1 f13663d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pt0(qt0 qt0Var, ba1 ba1Var, Continuation<? super pt0> continuation) {
        super(2, continuation);
        this.f13662c = qt0Var;
        this.f13663d = ba1Var;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        return new pt0(this.f13662c, this.f13663d, continuation);
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        return ((pt0) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        List listM4386b1;
        Iterator it;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i = this.f13661b;
        if (i == 0) {
            AbstractC2425a.m6890b(obj);
            qt0 qt0Var = this.f13662c;
            synchronized (qt0Var.f14378a) {
                listM4386b1 = h10.m4386b1(qt0Var.f14378a);
            }
            it = listM4386b1.iterator();
        } else {
            if (i != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = this.f13660a;
            AbstractC2425a.m6890b(obj);
        }
        while (it.hasNext()) {
            Object next = it.next();
            ba1 ba1Var = this.f13663d;
            this.f13660a = it;
            this.f13661b = 1;
            if (ba1Var.invoke(next, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
