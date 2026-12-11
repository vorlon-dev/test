package p000;

import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class xi1 extends pa4 implements ba1 {

    /* JADX INFO: renamed from: a */
    public int f18996a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ vi1 f18997b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f18998c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f18999d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ JSONObject f19000e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f19001f;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ u63 f19002v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xi1(vi1 vi1Var, String str, String str2, JSONObject jSONObject, int i, u63 u63Var, Continuation<? super xi1> continuation) {
        super(2, continuation);
        this.f18997b = vi1Var;
        this.f18998c = str;
        this.f18999d = str2;
        this.f19000e = jSONObject;
        this.f19001f = i;
        this.f19002v = u63Var;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        return new xi1(this.f18997b, this.f18998c, this.f18999d, this.f19000e, this.f19001f, this.f19002v, continuation);
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        return ((xi1) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i = this.f18996a;
        if (i == 0) {
            AbstractC2425a.m6890b(obj);
            this.f18996a = 1;
            Object objM10686b = vi1.m10686b(this.f18997b, this.f18998c, this.f18999d, this.f19000e, this.f19001f, this.f19002v, this);
            return objM10686b == coroutine_suspended ? coroutine_suspended : objM10686b;
        }
        if (i == 1) {
            AbstractC2425a.m6890b(obj);
            return obj;
        }
        C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
