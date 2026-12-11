package p000;

import kotlin.AbstractC2425a;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class rz1 extends z80 {

    /* JADX INFO: renamed from: a */
    public int f15090a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ba1 f15091b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f15092c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rz1(Continuation continuation, fa0 fa0Var, ba1 ba1Var, Object obj) {
        super(fa0Var, continuation);
        this.f15091b = ba1Var;
        this.f15092c = obj;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        int i = this.f15090a;
        if (i == 0) {
            this.f15090a = 1;
            AbstractC2425a.m6890b(obj);
            ba1 ba1Var = this.f15091b;
            im4.m4988g(2, ba1Var);
            return ba1Var.invoke(this.f15092c, this);
        }
        if (i != 1) {
            C0522cg.m1953m("This coroutine had already completed");
            return null;
        }
        this.f15090a = 2;
        AbstractC2425a.m6890b(obj);
        return obj;
    }
}
