package p000;

import kotlin.AbstractC2425a;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class qz1 extends lp3 {

    /* JADX INFO: renamed from: a */
    public int f14469a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ba1 f14470b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f14471c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qz1(ba1 ba1Var, Object obj, Continuation continuation) {
        super(continuation);
        this.f14470b = ba1Var;
        this.f14471c = obj;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        int i = this.f14469a;
        if (i == 0) {
            this.f14469a = 1;
            AbstractC2425a.m6890b(obj);
            ba1 ba1Var = this.f14470b;
            im4.m4988g(2, ba1Var);
            return ba1Var.invoke(this.f14471c, this);
        }
        if (i != 1) {
            C0522cg.m1953m("This coroutine had already completed");
            return null;
        }
        this.f14469a = 2;
        AbstractC2425a.m6890b(obj);
        return obj;
    }
}
