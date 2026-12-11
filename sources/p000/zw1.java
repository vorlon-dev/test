package p000;

import io.ktor.client.HttpClient;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.HttpRequestKt;
import io.ktor.client.statement.HttpStatement;
import io.ktor.http.HttpMethod;
import io.ktor.http.LinkHeader;
import io.ktor.util.reflect.TypeInfo;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class zw1 extends pa4 implements n91 {

    /* JADX INFO: renamed from: a */
    public int f20784a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ cx1 f20785b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ vy4 f20786c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f20787d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ String f20788e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ String f20789f;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ Integer f20790v;

    /* JADX INFO: renamed from: w */
    public final /* synthetic */ String f20791w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zw1(cx1 cx1Var, vy4 vy4Var, String str, String str2, String str3, Integer num, String str4, Continuation continuation) {
        super(1, continuation);
        this.f20785b = cx1Var;
        this.f20786c = vy4Var;
        this.f20787d = str;
        this.f20788e = str2;
        this.f20789f = str3;
        this.f20790v = num;
        this.f20791w = str4;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Continuation continuation) {
        return new zw1(this.f20785b, this.f20786c, this.f20787d, this.f20788e, this.f20789f, this.f20790v, this.f20791w, continuation);
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        return ((zw1) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i = this.f20784a;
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
        cx1 cx1Var = this.f20785b;
        HttpClient httpClient = cx1Var.f3305a;
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        httpRequestBuilder.setMethod(HttpMethod.Companion.getPost());
        HttpRequestKt.url(httpRequestBuilder, LinkHeader.Rel.Next);
        vy4 vy4Var = this.f20786c;
        cx1.m2824a(cx1Var, httpRequestBuilder, vy4Var, true);
        httpRequestBuilder.setBody(new zs2(vy4Var.m10789a(cx1Var.f3306b, cx1Var.f3307c), this.f20787d, this.f20788e, this.f20789f, this.f20790v, this.f20791w));
        C1337dz c1337dzM3701a = fm3.m3701a(zs2.class);
        try {
            mm4VarM3702b = fm3.m3702b(zs2.class);
        } catch (Throwable unused) {
        }
        httpRequestBuilder.setBodyType(new TypeInfo(c1337dzM3701a, mm4VarM3702b));
        HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient);
        this.f20784a = 1;
        Object objExecute = httpStatement.execute(this);
        return objExecute == coroutine_suspended ? coroutine_suspended : objExecute;
    }
}
