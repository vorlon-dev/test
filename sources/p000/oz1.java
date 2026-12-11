package p000;

import kotlin.AbstractC2425a;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class oz1 extends lp3 {

    /* JADX INFO: renamed from: a */
    public int f13034a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ n91 f13035b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oz1(n91 n91Var, Continuation continuation) {
        super(continuation);
        this.f13035b = n91Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        int i = this.f13034a;
        if (i == 0) {
            this.f13034a = 1;
            AbstractC2425a.m6890b(obj);
            n91 n91Var = this.f13035b;
            im4.m4988g(1, n91Var);
            return n91Var.invoke(this);
        }
        if (i != 1) {
            C0522cg.m1953m("This coroutine had already completed");
            return null;
        }
        this.f13034a = 2;
        AbstractC2425a.m6890b(obj);
        return obj;
    }
}
