package p000;

import io.ktor.client.plugins.sse.BuildersKt;
import io.ktor.client.request.HttpRequestBuilder;

/* JADX INFO: renamed from: ht */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C1544ht implements n91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6777a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f6778b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ n91 f6779c;

    public /* synthetic */ C1544ht(String str, n91 n91Var, int i) {
        this.f6777a = i;
        this.f6778b = str;
        this.f6779c = n91Var;
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        switch (this.f6777a) {
            case 0:
                return BuildersKt.serverSentEventsSession_Mswn__c$lambda$18(this.f6778b, this.f6779c, (HttpRequestBuilder) obj);
            case 1:
                return BuildersKt.serverSentEvents_3bFjkrY$lambda$9(this.f6778b, this.f6779c, (HttpRequestBuilder) obj);
            case 2:
                return io.ktor.client.plugins.websocket.BuildersKt.webSocket$lambda$13(this.f6778b, this.f6779c, (HttpRequestBuilder) obj);
            case 3:
                return BuildersKt.serverSentEvents_pTj2aPc$lambda$22(this.f6778b, this.f6779c, (HttpRequestBuilder) obj);
            case 4:
                return BuildersKt.serverSentEventsSession_mY9Nd3A$lambda$5(this.f6778b, this.f6779c, (HttpRequestBuilder) obj);
            case 5:
                return io.ktor.client.plugins.websocket.BuildersKt.wss$lambda$18(this.f6778b, this.f6779c, (HttpRequestBuilder) obj);
            default:
                return io.ktor.client.plugins.websocket.BuildersKt.webSocketSession$lambda$6(this.f6778b, this.f6779c, (HttpRequestBuilder) obj);
        }
    }
}
