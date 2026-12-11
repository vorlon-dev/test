package p000;

import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: kq */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2431kq extends pa4 implements da1 {

    /* JADX INFO: renamed from: a */
    public int f9398a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ n91 f9399b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2431kq(n91 n91Var, Continuation<? super C2431kq> continuation) {
        super(3, continuation);
        this.f9399b = n91Var;
    }

    @Override // p000.da1
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ((Boolean) obj).booleanValue();
        return new C2431kq(this.f9399b, (Continuation) obj3).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i = this.f9398a;
        if (i == 0) {
            AbstractC2425a.m6890b(obj);
            this.f9398a = 1;
            if (this.f9399b.invoke(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC2425a.m6890b(obj);
        }
        return Unit.INSTANCE;
    }
}
