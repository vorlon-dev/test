package p000;

import com.google.firebase.firestore.model.MutableDocument;
import com.google.firebase.firestore.pipeline.evaluation.LogicalKt;
import io.ktor.client.plugins.DefaultRequest;
import io.ktor.client.plugins.DefaultRequestKt;
import io.ktor.client.plugins.api.MonitoringEvent;
import io.ktor.client.plugins.sse.BuildersKt;
import io.ktor.client.plugins.sse.SSEConfig;
import io.ktor.client.plugins.websocket.WebSockets;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.http.CodecsKt;

/* JADX INFO: renamed from: jt */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2381jt implements n91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8690a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ n91 f8691b;

    public /* synthetic */ C2381jt(int i, n91 n91Var) {
        this.f8690a = i;
        this.f8691b = n91Var;
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        int i = this.f8690a;
        n91 n91Var = this.f8691b;
        switch (i) {
            case 0:
                return BuildersKt.SSE$lambda$0(n91Var, (SSEConfig) obj);
            case 1:
                return io.ktor.client.plugins.websocket.BuildersKt.WebSockets$lambda$0(n91Var, (WebSockets.Config) obj);
            case 2:
                return io.ktor.client.plugins.websocket.BuildersKt.wss$lambda$16(n91Var, (HttpRequestBuilder) obj);
            case 3:
                return Boolean.valueOf(CodecsKt.forEach$lambda$11(n91Var, (C2757rs) obj));
            case 4:
                return DefaultRequestKt.defaultRequest$lambda$0(n91Var, (DefaultRequest.DefaultRequestBuilder) obj);
            case 5:
                return LogicalKt.evaluateIsNotNull$lambda$15$lambda$14(n91Var, (MutableDocument) obj);
            case 6:
                return LogicalKt.evaluateIsNull$lambda$13$lambda$12(n91Var, (MutableDocument) obj);
            default:
                return MonitoringEvent.install$lambda$0(n91Var, obj);
        }
    }
}
