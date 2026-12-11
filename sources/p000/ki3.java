package p000;

import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ki3 extends pa4 implements ba1 {

    /* JADX INFO: renamed from: a */
    public bm3 f9256a;

    /* JADX INFO: renamed from: b */
    public int f9257b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ bm3 f9258c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ li3 f9259d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ki3(bm3 bm3Var, li3 li3Var, Continuation<? super ki3> continuation) {
        super(2, continuation);
        this.f9258c = bm3Var;
        this.f9259d = li3Var;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        return new ki3(this.f9258c, this.f9259d, continuation);
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        return ((ki3) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        bm3 bm3Var;
        bm3 bm3Var2;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i = this.f9257b;
        String str = null;
        if (i == 0) {
            AbstractC2425a.m6890b(obj);
            pt4 pt4Var = this.f9259d.f9960b;
            bm3Var = this.f9258c;
            if (pt4Var != null) {
                this.f9256a = bm3Var;
                this.f9257b = 1;
                obj = pt4Var.f13669a.receive(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                bm3Var2 = bm3Var;
            }
            bm3Var.f1638a = str;
            return Unit.INSTANCE;
        }
        if (i != 1) {
            C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        bm3Var2 = this.f9256a;
        AbstractC2425a.m6890b(obj);
        str = (String) obj;
        bm3Var = bm3Var2;
        bm3Var.f1638a = str;
        return Unit.INSTANCE;
    }
}
