package p000;

import java.util.concurrent.CancellationException;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class pd4 extends pa4 implements n91 {

    /* JADX INFO: renamed from: a */
    public int f13359a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ n91 f13360b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ l91 f13361c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pd4(n91 n91Var, l91 l91Var, Continuation<? super pd4> continuation) {
        super(1, continuation);
        this.f13360b = n91Var;
        this.f13361c = l91Var;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Continuation continuation) {
        return new pd4(this.f13360b, this.f13361c, continuation);
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        return ((pd4) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i = this.f13359a;
        try {
            if (i == 0) {
                AbstractC2425a.m6890b(obj);
                n91 n91Var = this.f13360b;
                this.f13359a = 1;
                if (n91Var.invoke(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC2425a.m6890b(obj);
            }
            try {
                this.f13361c.invoke();
            } catch (Exception e) {
                qd2 qd2Var = qd2.f14085a;
                qd2.m9188c(gc2.ERROR, "Exception in suspendifyOnIngress onSuccess", e);
            } catch (LinkageError e2) {
                qd2 qd2Var2 = qd2.f14085a;
                qd2.m9188c(gc2.ERROR, "LinkageError in suspendifyOnIngress onSuccess", e2);
            }
            return Unit.INSTANCE;
        } catch (CancellationException e3) {
            throw e3;
        } catch (Exception e4) {
            qd2 qd2Var3 = qd2.f14085a;
            qd2.m9188c(gc2.ERROR, "Exception in suspendifyOnIngress", e4);
            return Unit.INSTANCE;
        } catch (LinkageError e5) {
            qd2 qd2Var4 = qd2.f14085a;
            qd2.m9188c(gc2.ERROR, "LinkageError in suspendifyOnIngress", e5);
            return Unit.INSTANCE;
        }
    }
}
