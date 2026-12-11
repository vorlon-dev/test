package p000;

import io.ktor.client.HttpClient;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.HttpRequestKt;
import io.ktor.client.statement.HttpStatement;
import io.ktor.http.HttpMethod;
import io.ktor.util.reflect.TypeInfo;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class yw1 extends pa4 implements n91 {

    /* JADX INFO: renamed from: a */
    public int f20069a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f20070b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ cx1 f20071c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ vy4 f20072d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ String f20073e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ String f20074f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yw1(boolean z, cx1 cx1Var, vy4 vy4Var, String str, String str2, Continuation continuation) {
        super(1, continuation);
        this.f20070b = z;
        this.f20071c = cx1Var;
        this.f20072d = vy4Var;
        this.f20073e = str;
        this.f20074f = str2;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Continuation continuation) {
        return new yw1(this.f20070b, this.f20071c, this.f20072d, this.f20073e, this.f20074f, continuation);
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        return ((yw1) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i = this.f20069a;
        mm4 mm4VarM3702b = null;
        if (i != 0) {
            if (i == 1) {
                AbstractC2425a.m6890b(obj);
                return obj;
            }
            C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC2425a.m6890b(obj);
        boolean z = this.f20070b;
        cx1 cx1Var = this.f20071c;
        cx1Var.getClass();
        HttpClient httpClient = cx1Var.f3305a;
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        httpRequestBuilder.setMethod(HttpMethod.Companion.getPost());
        HttpRequestKt.url(httpRequestBuilder, "browse");
        vy4 vy4Var = this.f20072d;
        cx1.m2824a(cx1Var, httpRequestBuilder, vy4Var, false);
        httpRequestBuilder.setBody(new C2755rq(vy4Var.m10789a(cx1Var.f3306b, cx1Var.f3307c), this.f20073e, this.f20074f));
        C1337dz c1337dzM3701a = fm3.m3701a(C2755rq.class);
        try {
            mm4VarM3702b = fm3.m3702b(C2755rq.class);
        } catch (Throwable unused) {
        }
        httpRequestBuilder.setBodyType(new TypeInfo(c1337dzM3701a, mm4VarM3702b));
        HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient);
        this.f20069a = 1;
        Object objExecute = httpStatement.execute(this);
        return objExecute == coroutine_suspended ? coroutine_suspended : objExecute;
    }
}
