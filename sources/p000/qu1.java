package p000;

import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class qu1 extends pa4 implements ba1 {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f14403a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ct1 f14404b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qu1(ct1 ct1Var, Continuation<? super qu1> continuation) {
        super(2, continuation);
        this.f14404b = ct1Var;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        qu1 qu1Var = new qu1(this.f14404b, continuation);
        qu1Var.f14403a = obj;
        return qu1Var;
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        return ((qu1) create((ql1) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        vz1.getCOROUTINE_SUSPENDED();
        AbstractC2425a.m6890b(obj);
        ql1 ql1Var = (ql1) this.f14403a;
        ct1 ct1Var = this.f14404b;
        v43 v43Var = (v43) ql1Var;
        v43Var.getClass();
        try {
            v43Var.m9740c("OneSignal#onClickInAppMessage", i53.m4814a(ct1Var));
        } catch (JSONException e) {
            e.getStackTrace();
            String str = "Encountered an error attempting to convert IInAppMessageClickEvent object to hash map:" + e.toString();
            qd2 qd2Var = qd2.f14085a;
            qd2.m9188c(gc2.ERROR, str, null);
        }
        return Unit.INSTANCE;
    }
}
