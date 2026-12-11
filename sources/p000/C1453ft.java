package p000;

import io.ktor.client.plugins.websocket.BuildersKt;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.http.HttpMethod;

/* JADX INFO: renamed from: ft */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C1453ft implements n91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5386a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ HttpMethod f5387b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f5388c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Integer f5389d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ String f5390e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ n91 f5391f;

    public /* synthetic */ C1453ft(HttpMethod httpMethod, String str, Integer num, String str2, n91 n91Var, int i) {
        this.f5386a = i;
        this.f5387b = httpMethod;
        this.f5388c = str;
        this.f5389d = num;
        this.f5390e = str2;
        this.f5391f = n91Var;
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        switch (this.f5386a) {
            case 0:
                return BuildersKt.webSocketSession$lambda$4(this.f5387b, this.f5388c, this.f5389d, this.f5390e, this.f5391f, (HttpRequestBuilder) obj);
            default:
                return BuildersKt.webSocket$lambda$11(this.f5387b, this.f5388c, this.f5389d, this.f5390e, this.f5391f, (HttpRequestBuilder) obj);
        }
    }
}
