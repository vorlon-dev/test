package io.ktor.client.plugins.websocket;

import androidx.media3.extractor.metadata.dvbsi.AppInfoTableDecoder;
import io.ktor.client.HttpClient;
import io.ktor.client.HttpClientConfig;
import io.ktor.client.plugins.HttpClientPluginKt;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.HttpRequestKt;
import io.ktor.client.request.UtilsKt;
import io.ktor.client.statement.HttpStatement;
import io.ktor.http.HttpMethod;
import io.ktor.http.URLBuilder;
import io.ktor.http.URLParserKt;
import io.ktor.http.URLProtocol;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.C1400et;
import p000.C1453ft;
import p000.C1544ht;
import p000.C2381jt;
import p000.C2845ts;
import p000.C2996xd;
import p000.ba1;
import p000.d40;
import p000.e40;
import p000.kh0;
import p000.n91;
import p000.pa4;
import p000.qa0;
import p000.tx3;
import p000.vz1;
import p000.ym4;
import p000.z80;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class BuildersKt {

    /* JADX INFO: renamed from: io.ktor.client.plugins.websocket.BuildersKt$webSocket$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.client.plugins.websocket.BuildersKt", m6770f = "builders.kt", m6771l = {271, 274, 114, AppInfoTableDecoder.APPLICATION_INFORMATION_TABLE_ID, AppInfoTableDecoder.APPLICATION_INFORMATION_TABLE_ID, 295, 295}, m6772m = "webSocket")
    public static final class C18881 extends z80 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C18881(Continuation<? super C18881> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BuildersKt.webSocket(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.plugins.websocket.BuildersKt$webSocketSession$2 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.client.plugins.websocket.BuildersKt$webSocketSession$2", m6770f = "builders.kt", m6771l = {269, 272, 56, 293, 293}, m6772m = "invokeSuspend")
    public static final class C18892 extends pa4 implements ba1 {
        final /* synthetic */ d40 $sessionDeferred;
        final /* synthetic */ HttpStatement $statement;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18892(HttpStatement httpStatement, d40 d40Var, Continuation<? super C18892> continuation) {
            super(2, continuation);
            this.$statement = httpStatement;
            this.$sessionDeferred = d40Var;
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C18892(this.$statement, this.$sessionDeferred, continuation);
        }

        @Override // p000.ba1
        public final Object invoke(qa0 qa0Var, Continuation<? super Unit> continuation) {
            return ((C18892) create(qa0Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:50:0x00b6 A[Catch: all -> 0x005c, TRY_ENTER, TRY_LEAVE, TryCatch #5 {all -> 0x005c, blocks: (B:27:0x0057, B:50:0x00b6, B:58:0x00ec, B:59:0x00f3), top: B:77:0x0057 }] */
        /* JADX WARN: Code duplicated, block: B:53:0x00dc  */
        /* JADX WARN: Code duplicated, block: B:58:0x00ec A[Catch: all -> 0x005c, TRY_ENTER, TryCatch #5 {all -> 0x005c, blocks: (B:27:0x0057, B:50:0x00b6, B:58:0x00ec, B:59:0x00f3), top: B:77:0x0057 }] */
        /* JADX WARN: Code restructure failed: missing block: B:56:0x00e9, code lost:
        
            if (r2.cleanup(r0, r13) == r1) goto L63;
         */
        /* JADX WARN: Code restructure failed: missing block: B:62:0x0101, code lost:
        
            if (r2.cleanup(r14, r13) == r1) goto L63;
         */
        @Override // p000.AbstractC2620on
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                Method dump skipped, instruction units count: 276
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.websocket.BuildersKt.C18892.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static final void WebSockets(HttpClientConfig<?> httpClientConfig, n91 n91Var) {
        httpClientConfig.getClass();
        n91Var.getClass();
        httpClientConfig.install(WebSockets.Plugin, new C2381jt(1, n91Var));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WebSockets$lambda$0(n91 n91Var, WebSockets.Config config) {
        config.getClass();
        n91Var.invoke(config);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:52:0x00fc A[Catch: all -> 0x0055, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0055, blocks: (B:19:0x0050, B:71:0x014e, B:72:0x0155, B:24:0x0066, B:60:0x011e, B:57:0x010e, B:68:0x013c, B:32:0x0093, B:52:0x00fc, B:73:0x0156, B:74:0x015d), top: B:86:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x010d  */
    /* JADX WARN: Code duplicated, block: B:59:0x011d  */
    /* JADX WARN: Code duplicated, block: B:60:0x011e A[Catch: all -> 0x0055, PHI: r0 r8 r10
  0x011e: PHI (r0v15 io.ktor.client.statement.HttpStatement) = (r0v12 io.ktor.client.statement.HttpStatement), (r0v17 io.ktor.client.statement.HttpStatement) binds: [B:58:0x011b, B:24:0x0066] A[DONT_GENERATE, DONT_INLINE]
  0x011e: PHI (r8v26 io.ktor.client.plugins.websocket.DefaultClientWebSocketSession) = 
  (r8v22 io.ktor.client.plugins.websocket.DefaultClientWebSocketSession)
  (r8v32 io.ktor.client.plugins.websocket.DefaultClientWebSocketSession)
 binds: [B:58:0x011b, B:24:0x0066] A[DONT_GENERATE, DONT_INLINE]
  0x011e: PHI (r10v17 io.ktor.client.statement.HttpResponse) = (r10v12 io.ktor.client.statement.HttpResponse), (r10v19 io.ktor.client.statement.HttpResponse) binds: [B:58:0x011b, B:24:0x0066] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #1 {all -> 0x0055, blocks: (B:19:0x0050, B:71:0x014e, B:72:0x0155, B:24:0x0066, B:60:0x011e, B:57:0x010e, B:68:0x013c, B:32:0x0093, B:52:0x00fc, B:73:0x0156, B:74:0x015d), top: B:86:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x014d  */
    /* JADX WARN: Code duplicated, block: B:73:0x0156 A[Catch: all -> 0x0055, TryCatch #1 {all -> 0x0055, blocks: (B:19:0x0050, B:71:0x014e, B:72:0x0155, B:24:0x0066, B:60:0x011e, B:57:0x010e, B:68:0x013c, B:32:0x0093, B:52:0x00fc, B:73:0x0156, B:74:0x015d), top: B:86:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0134, code lost:
    
        if (r0.cleanup(r10, r1) == r2) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0171, code lost:
    
        if (r0.cleanup(r10, r1) == r2) goto L79;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Class, java.lang.Class<io.ktor.client.plugins.websocket.DefaultClientWebSocketSession>] */
    /* JADX WARN: Type inference failed for: r0v1, types: [io.ktor.client.statement.HttpStatement] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r10v0, types: [ba1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v1, types: [io.ktor.client.statement.HttpResponse] */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v22 */
    /* JADX WARN: Type inference failed for: r10v23 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r8v12, types: [ba1] */
    /* JADX WARN: Type inference failed for: r8v41 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v0, types: [n91] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object webSocket(io.ktor.client.HttpClient r8, p000.n91 r9, p000.ba1 r10, kotlin.coroutines.Continuation<? super kotlin.Unit> r11) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 400
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.websocket.BuildersKt.webSocket(io.ktor.client.HttpClient, n91, ba1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ Object webSocket$default(HttpClient httpClient, HttpMethod httpMethod, String str, Integer num, String str2, n91 n91Var, ba1 ba1Var, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            httpMethod = HttpMethod.Companion.getGet();
        }
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            num = null;
        }
        if ((i & 8) != 0) {
            str2 = null;
        }
        if ((i & 16) != 0) {
            n91Var = new C1400et(1);
        }
        n91 n91Var2 = n91Var;
        return webSocket(httpClient, httpMethod, str, num, str2, n91Var2, ba1Var, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit webSocket$lambda$10(HttpRequestBuilder httpRequestBuilder) {
        httpRequestBuilder.getClass();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit webSocket$lambda$11(HttpMethod httpMethod, String str, Integer num, String str2, n91 n91Var, HttpRequestBuilder httpRequestBuilder) {
        httpRequestBuilder.getClass();
        httpRequestBuilder.setMethod(httpMethod);
        HttpRequestKt.url$default(httpRequestBuilder, "ws", str, num, str2, null, 16, null);
        n91Var.invoke(httpRequestBuilder);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit webSocket$lambda$12(HttpRequestBuilder httpRequestBuilder) {
        httpRequestBuilder.getClass();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit webSocket$lambda$13(String str, n91 n91Var, HttpRequestBuilder httpRequestBuilder) {
        httpRequestBuilder.getClass();
        httpRequestBuilder.getUrl().setProtocol(URLProtocol.Companion.getWS());
        httpRequestBuilder.getUrl().setPort(UtilsKt.getPort(httpRequestBuilder));
        URLParserKt.takeFrom(httpRequestBuilder.getUrl(), str);
        n91Var.invoke(httpRequestBuilder);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit webSocket$lambda$8$lambda$7(URLBuilder uRLBuilder, URLBuilder uRLBuilder2) {
        uRLBuilder.getClass();
        uRLBuilder2.getClass();
        uRLBuilder.setProtocol(URLProtocol.Companion.getWS());
        return Unit.INSTANCE;
    }

    public static final Object webSocketSession(HttpClient httpClient, n91 n91Var, Continuation<? super DefaultClientWebSocketSession> continuation) {
        HttpClientPluginKt.plugin(httpClient, WebSockets.Plugin);
        e40 e40VarM10176a = tx3.m10176a();
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        httpRequestBuilder.url(new C2996xd(4));
        n91Var.invoke(httpRequestBuilder);
        ym4.m11704s(httpClient, null, new C18892(new HttpStatement(httpRequestBuilder, httpClient), e40VarM10176a, null), 3);
        return e40VarM10176a.await(continuation);
    }

    public static /* synthetic */ Object webSocketSession$default(HttpClient httpClient, HttpMethod httpMethod, String str, Integer num, String str2, n91 n91Var, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            httpMethod = HttpMethod.Companion.getGet();
        }
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            num = null;
        }
        if ((i & 8) != 0) {
            str2 = null;
        }
        if ((i & 16) != 0) {
            n91Var = new C1400et(22);
        }
        return webSocketSession(httpClient, httpMethod, str, num, str2, n91Var, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit webSocketSession$lambda$2$lambda$1(URLBuilder uRLBuilder, URLBuilder uRLBuilder2) {
        uRLBuilder.getClass();
        uRLBuilder2.getClass();
        uRLBuilder.setProtocol(URLProtocol.Companion.getWS());
        uRLBuilder.setPort(uRLBuilder.getProtocol().getDefaultPort());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit webSocketSession$lambda$3(HttpRequestBuilder httpRequestBuilder) {
        httpRequestBuilder.getClass();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit webSocketSession$lambda$4(HttpMethod httpMethod, String str, Integer num, String str2, n91 n91Var, HttpRequestBuilder httpRequestBuilder) {
        httpRequestBuilder.getClass();
        httpRequestBuilder.setMethod(httpMethod);
        HttpRequestKt.url$default(httpRequestBuilder, "ws", str, num, str2, null, 16, null);
        n91Var.invoke(httpRequestBuilder);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit webSocketSession$lambda$5(HttpRequestBuilder httpRequestBuilder) {
        httpRequestBuilder.getClass();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit webSocketSession$lambda$6(String str, n91 n91Var, HttpRequestBuilder httpRequestBuilder) {
        httpRequestBuilder.getClass();
        URLParserKt.takeFrom(httpRequestBuilder.getUrl(), str);
        n91Var.invoke(httpRequestBuilder);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: ws */
    public static final Object m5560ws(HttpClient httpClient, HttpMethod httpMethod, String str, Integer num, String str2, n91 n91Var, ba1 ba1Var, Continuation<? super Unit> continuation) throws Throwable {
        Object objWebSocket = webSocket(httpClient, httpMethod, str, num, str2, n91Var, ba1Var, continuation);
        return objWebSocket == vz1.getCOROUTINE_SUSPENDED() ? objWebSocket : Unit.INSTANCE;
    }

    public static /* synthetic */ Object ws$default(HttpClient httpClient, HttpMethod httpMethod, String str, Integer num, String str2, n91 n91Var, ba1 ba1Var, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            httpMethod = HttpMethod.Companion.getGet();
        }
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            num = null;
        }
        if ((i & 8) != 0) {
            str2 = null;
        }
        if ((i & 16) != 0) {
            n91Var = new C1400et(4);
        }
        n91 n91Var2 = n91Var;
        return m5560ws(httpClient, httpMethod, str, num, str2, n91Var2, ba1Var, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ws$lambda$14(HttpRequestBuilder httpRequestBuilder) {
        httpRequestBuilder.getClass();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ws$lambda$15(HttpRequestBuilder httpRequestBuilder) {
        httpRequestBuilder.getClass();
        return Unit.INSTANCE;
    }

    public static final Object wss(HttpClient httpClient, HttpMethod httpMethod, String str, Integer num, String str2, n91 n91Var, ba1 ba1Var, Continuation<? super Unit> continuation) throws Throwable {
        Object objWebSocket = webSocket(httpClient, httpMethod, str, num, str2, new C2845ts(1, num, n91Var), ba1Var, continuation);
        return objWebSocket == vz1.getCOROUTINE_SUSPENDED() ? objWebSocket : Unit.INSTANCE;
    }

    public static /* synthetic */ Object wss$default(HttpClient httpClient, HttpMethod httpMethod, String str, Integer num, String str2, n91 n91Var, ba1 ba1Var, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            httpMethod = HttpMethod.Companion.getGet();
        }
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            num = null;
        }
        if ((i & 8) != 0) {
            str2 = null;
        }
        if ((i & 16) != 0) {
            n91Var = new C1400et(3);
        }
        n91 n91Var2 = n91Var;
        return wss(httpClient, httpMethod, str, num, str2, n91Var2, ba1Var, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit wss$lambda$16(n91 n91Var, HttpRequestBuilder httpRequestBuilder) {
        httpRequestBuilder.getClass();
        httpRequestBuilder.getUrl().setProtocol(URLProtocol.Companion.getWSS());
        httpRequestBuilder.getUrl().setPort(httpRequestBuilder.getUrl().getProtocol().getDefaultPort());
        n91Var.invoke(httpRequestBuilder);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit wss$lambda$17(HttpRequestBuilder httpRequestBuilder) {
        httpRequestBuilder.getClass();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit wss$lambda$18(String str, n91 n91Var, HttpRequestBuilder httpRequestBuilder) {
        httpRequestBuilder.getClass();
        URLParserKt.takeFrom(httpRequestBuilder.getUrl(), str);
        n91Var.invoke(httpRequestBuilder);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit wss$lambda$19(HttpRequestBuilder httpRequestBuilder) {
        httpRequestBuilder.getClass();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit wss$lambda$20(Integer num, n91 n91Var, HttpRequestBuilder httpRequestBuilder) {
        httpRequestBuilder.getClass();
        httpRequestBuilder.getUrl().setProtocol(URLProtocol.Companion.getWSS());
        if (num != null) {
            httpRequestBuilder.getUrl().setPort(num.intValue());
        }
        n91Var.invoke(httpRequestBuilder);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: ws */
    public static final Object m5562ws(HttpClient httpClient, n91 n91Var, ba1 ba1Var, Continuation<? super Unit> continuation) throws Throwable {
        Object objWebSocket = webSocket(httpClient, n91Var, ba1Var, continuation);
        return objWebSocket == vz1.getCOROUTINE_SUSPENDED() ? objWebSocket : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: ws */
    public static final Object m5561ws(HttpClient httpClient, String str, n91 n91Var, ba1 ba1Var, Continuation<? super Unit> continuation) throws Throwable {
        Object objWebSocket = webSocket(httpClient, str, n91Var, ba1Var, continuation);
        return objWebSocket == vz1.getCOROUTINE_SUSPENDED() ? objWebSocket : Unit.INSTANCE;
    }

    public static final Object wss(HttpClient httpClient, String str, n91 n91Var, ba1 ba1Var, Continuation<? super Unit> continuation) throws Throwable {
        Object objWss = wss(httpClient, new C1544ht(str, n91Var, 5), ba1Var, continuation);
        return objWss == vz1.getCOROUTINE_SUSPENDED() ? objWss : Unit.INSTANCE;
    }

    public static final Object wss(HttpClient httpClient, n91 n91Var, ba1 ba1Var, Continuation<? super Unit> continuation) throws Throwable {
        Object objWebSocket = webSocket(httpClient, new C2381jt(2, n91Var), ba1Var, continuation);
        return objWebSocket == vz1.getCOROUTINE_SUSPENDED() ? objWebSocket : Unit.INSTANCE;
    }

    public static final Object webSocketSession(HttpClient httpClient, HttpMethod httpMethod, String str, Integer num, String str2, n91 n91Var, Continuation<? super DefaultClientWebSocketSession> continuation) {
        return webSocketSession(httpClient, new C1453ft(httpMethod, str, num, str2, n91Var, 0), continuation);
    }

    public static final Object webSocketSession(HttpClient httpClient, String str, n91 n91Var, Continuation<? super DefaultClientWebSocketSession> continuation) {
        return webSocketSession(httpClient, new C1544ht(str, n91Var, 6), continuation);
    }

    public static /* synthetic */ Object webSocket$default(HttpClient httpClient, String str, n91 n91Var, ba1 ba1Var, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            n91Var = new C1400et(17);
        }
        return webSocket(httpClient, str, n91Var, ba1Var, continuation);
    }

    public static /* synthetic */ Object webSocketSession$default(HttpClient httpClient, String str, n91 n91Var, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            n91Var = new C1400et(15);
        }
        return webSocketSession(httpClient, str, n91Var, continuation);
    }

    public static /* synthetic */ Object ws$default(HttpClient httpClient, String str, n91 n91Var, ba1 ba1Var, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            n91Var = new C1400et(19);
        }
        return m5561ws(httpClient, str, n91Var, ba1Var, continuation);
    }

    public static /* synthetic */ Object wss$default(HttpClient httpClient, String str, n91 n91Var, ba1 ba1Var, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            n91Var = new C1400et(2);
        }
        return wss(httpClient, str, n91Var, ba1Var, continuation);
    }

    public static final Object webSocket(HttpClient httpClient, HttpMethod httpMethod, String str, Integer num, String str2, n91 n91Var, ba1 ba1Var, Continuation<? super Unit> continuation) throws Throwable {
        Object objWebSocket = webSocket(httpClient, new C1453ft(httpMethod, str, num, str2, n91Var, 1), ba1Var, continuation);
        return objWebSocket == vz1.getCOROUTINE_SUSPENDED() ? objWebSocket : Unit.INSTANCE;
    }

    public static final Object webSocket(HttpClient httpClient, String str, n91 n91Var, ba1 ba1Var, Continuation<? super Unit> continuation) throws Throwable {
        Object objWebSocket = webSocket(httpClient, HttpMethod.Companion.getGet(), null, null, null, new C1544ht(str, n91Var, 2), ba1Var, continuation);
        return objWebSocket == vz1.getCOROUTINE_SUSPENDED() ? objWebSocket : Unit.INSTANCE;
    }
}
