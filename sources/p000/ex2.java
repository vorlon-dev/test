package p000;

import android.app.Activity;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ex2 extends pa4 implements ba1 {

    /* JADX INFO: renamed from: a */
    public int f4643a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f4644b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ yl3 f4645c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Activity f4646d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ JSONObject f4647e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ex2(yl3 yl3Var, Activity activity, JSONObject jSONObject, Continuation<? super ex2> continuation) {
        super(2, continuation);
        this.f4645c = yl3Var;
        this.f4646d = activity;
        this.f4647e = jSONObject;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        ex2 ex2Var = new ex2(this.f4645c, this.f4646d, this.f4647e, continuation);
        ex2Var.f4644b = obj;
        return ex2Var;
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        return ((ex2) create((mt1) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        yl3 yl3Var;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i = this.f4643a;
        if (i == 0) {
            AbstractC2425a.m6890b(obj);
            mt1 mt1Var = (mt1) this.f4644b;
            yl3 yl3Var2 = this.f4645c;
            this.f4644b = yl3Var2;
            this.f4643a = 1;
            obj = mt1Var.m7557a(this.f4646d, this.f4647e, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            yl3Var = yl3Var2;
        } else {
            if (i != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yl3Var = (yl3) this.f4644b;
            AbstractC2425a.m6890b(obj);
        }
        yl3Var.f19827a = ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }
}
