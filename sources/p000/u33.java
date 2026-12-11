package p000;

import java.util.concurrent.CancellationException;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class u33 extends pa4 implements n91 {

    /* JADX INFO: renamed from: a */
    public int f16746a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ q33 f16747b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u33(q33 q33Var, Continuation<? super u33> continuation) {
        super(1, continuation);
        this.f16747b = q33Var;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Continuation continuation) {
        return new u33(this.f16747b, continuation);
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        return ((u33) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i = this.f16746a;
        q33 q33Var = this.f16747b;
        try {
            if (i == 0) {
                AbstractC2425a.m6890b(obj);
                q33.m9026a(q33Var, "before-upload");
                this.f16746a = 1;
                if (q33.m9027b(q33Var, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC2425a.m6890b(obj);
            }
            q33.m9026a(q33Var, "after-cleanup");
        } catch (CancellationException e) {
            throw e;
        } catch (Throwable th) {
            String strM7638n = n32.m7638n(th, new StringBuilder("OneSignal: Crash uploader failed to start: "));
            qd2 qd2Var = qd2.f14085a;
            qd2.m9188c(gc2.WARN, strM7638n, th);
        }
        return Unit.INSTANCE;
    }
}
