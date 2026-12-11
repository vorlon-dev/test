package p000;

import android.util.Log;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class od2 extends pa4 implements ba1 {

    /* JADX INFO: renamed from: a */
    public int f11743a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ km1 f11744b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ gc2 f11745c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f11746d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Throwable f11747e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public od2(km1 km1Var, gc2 gc2Var, String str, Throwable th, Continuation<? super od2> continuation) {
        super(2, continuation);
        this.f11744b = km1Var;
        this.f11745c = gc2Var;
        this.f11746d = str;
        this.f11747e = th;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        return new od2(this.f11744b, this.f11745c, this.f11746d, this.f11747e, continuation);
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        return ((od2) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i = this.f11743a;
        try {
            if (i == 0) {
                AbstractC2425a.m6890b(obj);
                hc2 hc2Var = hc2.f6499a;
                km1 km1Var = this.f11744b;
                String strName = this.f11745c.name();
                String str = this.f11746d;
                Throwable th = this.f11747e;
                String name = th != null ? th.getClass().getName() : null;
                String message = th != null ? th.getMessage() : null;
                String strM3000p0 = th != null ? dc0.m3000p0(th) : null;
                this.f11743a = 1;
                hc2Var.getClass();
                if (hc2.m4476a(km1Var, strName, str, name, message, strM3000p0, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC2425a.m6890b(obj);
            }
        } catch (Throwable th2) {
            Log.e("OneSignal", "Failed to log to logger module: " + th2.getMessage(), th2);
        }
        return Unit.INSTANCE;
    }
}
