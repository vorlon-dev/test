package p000;

import io.ktor.client.plugins.sse.BuildersKt;
import io.ktor.client.request.HttpRequestBuilder;

/* JADX INFO: renamed from: gt */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C1495gt implements n91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6117a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f6118b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f6119c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Integer f6120d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ String f6121e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ n91 f6122f;

    public /* synthetic */ C1495gt(String str, String str2, Integer num, String str3, n91 n91Var, int i) {
        this.f6117a = i;
        this.f6118b = str;
        this.f6119c = str2;
        this.f6120d = num;
        this.f6121e = str3;
        this.f6122f = n91Var;
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        switch (this.f6117a) {
            case 0:
                return BuildersKt.serverSentEvents_1wIb_0I$lambda$7(this.f6118b, this.f6119c, this.f6120d, this.f6121e, this.f6122f, (HttpRequestBuilder) obj);
            case 1:
                return BuildersKt.serverSentEventsSession_xEWcMm4$lambda$3(this.f6118b, this.f6119c, this.f6120d, this.f6121e, this.f6122f, (HttpRequestBuilder) obj);
            case 2:
                return BuildersKt.serverSentEventsSession_tL6_L_A$lambda$16(this.f6118b, this.f6119c, this.f6120d, this.f6121e, this.f6122f, (HttpRequestBuilder) obj);
            default:
                return BuildersKt.serverSentEvents_BqdlHlk$lambda$20(this.f6118b, this.f6119c, this.f6120d, this.f6121e, this.f6122f, (HttpRequestBuilder) obj);
        }
    }
}
