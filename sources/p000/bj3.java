package p000;

import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class bj3 extends pa4 implements ba1 {

    /* JADX INFO: renamed from: a */
    public bm3 f1570a;

    /* JADX INFO: renamed from: b */
    public int f1571b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ bm3 f1572c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ zi3 f1573d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bj3(bm3 bm3Var, zi3 zi3Var, Continuation<? super bj3> continuation) {
        super(2, continuation);
        this.f1572c = bm3Var;
        this.f1573d = zi3Var;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        return new bj3(this.f1572c, this.f1573d, continuation);
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        return ((bj3) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        bm3 bm3Var;
        bm3 bm3Var2;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i = this.f1571b;
        String str = null;
        if (i == 0) {
            AbstractC2425a.m6890b(obj);
            pt4 pt4Var = this.f1573d.f20566b;
            bm3Var = this.f1572c;
            if (pt4Var != null) {
                this.f1570a = bm3Var;
                this.f1571b = 1;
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
        bm3Var2 = this.f1570a;
        AbstractC2425a.m6890b(obj);
        str = (String) obj;
        bm3Var = bm3Var2;
        bm3Var.f1638a = str;
        return Unit.INSTANCE;
    }
}
