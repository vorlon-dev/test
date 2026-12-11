package p000;

import android.app.Activity;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ws1 extends pa4 implements ba1 {

    /* JADX INFO: renamed from: a */
    public int f18527a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ju4 f18528b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Activity f18529c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f18530d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ et1 f18531e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ws1(ju4 ju4Var, Activity activity, String str, et1 et1Var, Continuation<? super ws1> continuation) {
        super(2, continuation);
        this.f18528b = ju4Var;
        this.f18529c = activity;
        this.f18530d = str;
        this.f18531e = et1Var;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        return new ws1(this.f18528b, this.f18529c, this.f18530d, this.f18531e, continuation);
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        return ((ws1) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) throws Exception {
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i = this.f18527a;
        try {
            if (i == 0) {
                AbstractC2425a.m6890b(obj);
                ju4 ju4Var = this.f18528b;
                Activity activity = this.f18529c;
                String str = this.f18530d;
                boolean z = this.f18531e.f4573d;
                this.f18527a = 1;
                if (ju4Var.m6597i(activity, str, z, this) == coroutine_suspended) {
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
            if (e.getMessage() != null) {
                String message = e.getMessage();
                message.getClass();
                if (o74.m7975V0(message, "No WebView installed", false)) {
                    qd2 qd2Var = qd2.f14085a;
                    qd2.m9188c(gc2.INFO, "Error setting up WebView: ", e);
                }
            }
            throw e;
        }
        return Unit.INSTANCE;
    }
}
