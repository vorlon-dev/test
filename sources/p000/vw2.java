package p000;

import java.util.concurrent.ExecutionException;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class vw2 extends pa4 implements ba1 {

    /* JADX INFO: renamed from: a */
    public int f17905a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ w53 f17906b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vw2(w53 w53Var, Continuation<? super vw2> continuation) {
        super(2, continuation);
        this.f17906b = w53Var;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        return new vw2(this.f17906b, continuation);
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        return ((vw2) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object obj2;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i = this.f17905a;
        if (i == 0) {
            AbstractC2425a.m6890b(obj);
            b04 b04Var = (b04) ((bm0) this.f17906b).f1637c;
            b04Var.getClass();
            if (b04Var.isDone()) {
                try {
                    obj2 = b04Var.get();
                } catch (ExecutionException e) {
                    Throwable cause = e.getCause();
                    if (cause == null) {
                        throw e;
                    }
                    throw cause;
                }
            } else {
                this.f17905a = 1;
                C2891uv c2891uv = new C2891uv(1, uz1.intercepted(this));
                c2891uv.m10478r();
                b04Var.mo2193a(new tw2(c2891uv, b04Var), xm0.f19057a);
                c2891uv.m10480t(new uw2(b04Var));
                obj = c2891uv.m10477q();
                vz1.getCOROUTINE_SUSPENDED();
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            obj2.getClass();
            return obj2;
        }
        if (i != 1) {
            C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC2425a.m6890b(obj);
        obj2 = obj;
        obj2.getClass();
        return obj2;
    }
}
