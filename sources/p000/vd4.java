package p000;

import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class vd4 extends pa4 implements n91 {

    /* JADX INFO: renamed from: a */
    public int f17606a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ n91 f17607b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ n91 f17608c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vd4(n91 n91Var, n91 n91Var2, Continuation<? super vd4> continuation) {
        super(1, continuation);
        this.f17607b = n91Var;
        this.f17608c = n91Var2;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Continuation continuation) {
        return new vd4(this.f17607b, this.f17608c, continuation);
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        return ((vd4) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i = this.f17606a;
        n91 n91Var = this.f17608c;
        try {
            if (i == 0) {
                AbstractC2425a.m6890b(obj);
                n91 n91Var2 = this.f17607b;
                this.f17606a = 1;
                if (n91Var2.invoke(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC2425a.m6890b(obj);
            }
        } catch (Exception e) {
            qd2 qd2Var = qd2.f14085a;
            qd2.m9188c(gc2.ERROR, "Exception in suspendifyWithErrorHandling", e);
            if (n91Var != null) {
                n91Var.invoke(e);
            }
        } catch (LinkageError e2) {
            qd2 qd2Var2 = qd2.f14085a;
            qd2.m9188c(gc2.ERROR, "LinkageError in suspendifyWithErrorHandling", e2);
            if (n91Var != null) {
                n91Var.invoke(new Exception(e2));
            }
        }
        return Unit.INSTANCE;
    }
}
