package p000;

import io.ktor.client.plugins.websocket.BuildersKt;
import io.ktor.client.request.BuildersJvmKt;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.http.cio.CIOHeaders;
import io.ktor.util.CaseInsensitiveMap;
import io.ktor.util.CaseInsensitiveString;
import java.util.Map;

/* JADX INFO: renamed from: et */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C1400et implements n91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4568a;

    public /* synthetic */ C1400et(int i) {
        this.f4568a = i;
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        switch (this.f4568a) {
            case 0:
                return BuildersJvmKt.get$lambda$2((HttpRequestBuilder) obj);
            case 1:
                return BuildersKt.webSocket$lambda$10((HttpRequestBuilder) obj);
            case 2:
                return BuildersKt.wss$lambda$17((HttpRequestBuilder) obj);
            case 3:
                return BuildersKt.wss$lambda$19((HttpRequestBuilder) obj);
            case 4:
                return BuildersKt.ws$lambda$14((HttpRequestBuilder) obj);
            case 5:
                return io.ktor.client.plugins.sse.BuildersKt.serverSentEvents_BqdlHlk$lambda$19((HttpRequestBuilder) obj);
            case 6:
                return io.ktor.client.plugins.sse.BuildersKt.serverSentEventsSession_Mswn__c$lambda$17((HttpRequestBuilder) obj);
            case 7:
                return io.ktor.client.plugins.sse.BuildersKt.serverSentEvents_3bFjkrY$lambda$8((HttpRequestBuilder) obj);
            case 8:
                return io.ktor.client.plugins.sse.BuildersKt.serverSentEvents_1wIb_0I$lambda$6((HttpRequestBuilder) obj);
            case 9:
                return io.ktor.client.plugins.sse.BuildersKt.sse_tL6_L_A$lambda$12((HttpRequestBuilder) obj);
            case 10:
                return io.ktor.client.plugins.sse.BuildersKt.serverSentEvents_pTj2aPc$lambda$21((HttpRequestBuilder) obj);
            case 11:
                return io.ktor.client.plugins.sse.BuildersKt.sseSession_Mswn__c$lambda$24((HttpRequestBuilder) obj);
            case 12:
                return io.ktor.client.plugins.sse.BuildersKt.serverSentEventsSession_tL6_L_A$lambda$15((HttpRequestBuilder) obj);
            case 13:
                return io.ktor.client.plugins.sse.BuildersKt.sse_Q9yt8Vw$lambda$26((HttpRequestBuilder) obj);
            case 14:
                return io.ktor.client.plugins.sse.BuildersKt.sse_BAHpl2s$lambda$25((HttpRequestBuilder) obj);
            case 15:
                return BuildersKt.webSocketSession$lambda$5((HttpRequestBuilder) obj);
            case 16:
                return io.ktor.client.plugins.sse.BuildersKt.serverSentEventsSession_xEWcMm4$lambda$2((HttpRequestBuilder) obj);
            case 17:
                return BuildersKt.webSocket$lambda$12((HttpRequestBuilder) obj);
            case 18:
                return io.ktor.client.plugins.sse.BuildersKt.sseSession_xEWcMm4$lambda$10((HttpRequestBuilder) obj);
            case 19:
                return BuildersKt.ws$lambda$15((HttpRequestBuilder) obj);
            case 20:
                return io.ktor.client.plugins.sse.BuildersKt.sseSession_tL6_L_A$lambda$23((HttpRequestBuilder) obj);
            case 21:
                return io.ktor.client.plugins.sse.BuildersKt.sse_Mswn__c$lambda$13((HttpRequestBuilder) obj);
            case 22:
                return BuildersKt.webSocketSession$lambda$3((HttpRequestBuilder) obj);
            case 23:
                return io.ktor.client.plugins.sse.BuildersKt.sseSession_mY9Nd3A$lambda$11((HttpRequestBuilder) obj);
            case 24:
                return io.ktor.client.plugins.sse.BuildersKt.serverSentEventsSession_mY9Nd3A$lambda$4((HttpRequestBuilder) obj);
            case 25:
                return CIOHeaders.getAll$lambda$2((CharSequence) obj);
            case 26:
                return CaseInsensitiveMap._get_entries_$lambda$3((Map.Entry) obj);
            case 27:
                return CaseInsensitiveMap._get_entries_$lambda$4((Map.Entry) obj);
            case 28:
                return CaseInsensitiveMap._get_keys_$lambda$1((CaseInsensitiveString) obj);
            default:
                return CaseInsensitiveMap._get_keys_$lambda$2((String) obj);
        }
    }
}
