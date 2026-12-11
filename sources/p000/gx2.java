package p000;

import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class gx2 extends pa4 implements ba1 {

    /* JADX INFO: renamed from: a */
    public int f6225a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f6226b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ yl3 f6227c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ JSONObject f6228d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gx2(yl3 yl3Var, JSONObject jSONObject, Continuation<? super gx2> continuation) {
        super(2, continuation);
        this.f6227c = yl3Var;
        this.f6228d = jSONObject;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        gx2 gx2Var = new gx2(this.f6227c, this.f6228d, continuation);
        gx2Var.f6226b = obj;
        return gx2Var;
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        return ((gx2) create((mt1) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        yl3 yl3Var;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i = this.f6225a;
        if (i == 0) {
            AbstractC2425a.m6890b(obj);
            mt1 mt1Var = (mt1) this.f6226b;
            yl3 yl3Var2 = this.f6227c;
            this.f6226b = yl3Var2;
            this.f6225a = 1;
            obj = mt1Var.m7558b(this.f6228d, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            yl3Var = yl3Var2;
        } else {
            if (i != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yl3Var = (yl3) this.f6226b;
            AbstractC2425a.m6890b(obj);
        }
        yl3Var.f19827a = ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }
}
