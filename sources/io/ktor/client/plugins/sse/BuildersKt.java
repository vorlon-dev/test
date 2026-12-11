package io.ktor.client.plugins.sse;

import io.ktor.client.HttpClient;
import io.ktor.client.HttpClientConfig;
import io.ktor.client.plugins.HttpClientPluginKt;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.HttpRequestKt;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpStatement;
import io.ktor.http.URLParserKt;
import io.ktor.util.AttributeKey;
import io.ktor.util.reflect.TypeInfo;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.C1337dz;
import p000.C1400et;
import p000.C1495gt;
import p000.C1544ht;
import p000.C2381jt;
import p000.ap0;
import p000.ba1;
import p000.e40;
import p000.fm3;
import p000.gm3;
import p000.mm4;
import p000.n91;
import p000.nz1;
import p000.t42;
import p000.tx3;
import p000.u30;
import p000.v42;
import p000.vz1;
import p000.ym4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class BuildersKt {
    private static final AttributeKey<ba1> deserializerAttr;
    private static final AttributeKey<ap0> reconnectionTimeAttr;
    private static final AttributeKey<Boolean> showCommentEventsAttr;
    private static final AttributeKey<Boolean> showRetryEventsAttr;
    private static final AttributeKey<Boolean> sseRequestAttr;

    static {
        mm4 mm4VarM3702b;
        mm4 mm4VarM3702b2;
        mm4 mm4VarM3702b3;
        mm4 mm4VarM3702b4;
        Class cls = Boolean.TYPE;
        C1337dz c1337dzM3701a = fm3.m3701a(Boolean.class);
        mm4 mm4VarM3704d = null;
        try {
            mm4VarM3702b = fm3.m3702b(cls);
        } catch (Throwable unused) {
            mm4VarM3702b = null;
        }
        sseRequestAttr = new AttributeKey<>("SSERequestFlag", new TypeInfo(c1337dzM3701a, mm4VarM3702b));
        C1337dz c1337dzM3701a2 = fm3.m3701a(ap0.class);
        try {
            mm4VarM3702b2 = fm3.m3702b(ap0.class);
        } catch (Throwable unused2) {
            mm4VarM3702b2 = null;
        }
        reconnectionTimeAttr = new AttributeKey<>("SSEReconnectionTime", new TypeInfo(c1337dzM3701a2, mm4VarM3702b2));
        C1337dz c1337dzM3701a3 = fm3.m3701a(Boolean.class);
        try {
            mm4VarM3702b3 = fm3.m3702b(cls);
        } catch (Throwable unused3) {
            mm4VarM3702b3 = null;
        }
        showCommentEventsAttr = new AttributeKey<>("SSEShowCommentEvents", new TypeInfo(c1337dzM3701a3, mm4VarM3702b3));
        C1337dz c1337dzM3701a4 = fm3.m3701a(Boolean.class);
        try {
            mm4VarM3702b4 = fm3.m3702b(cls);
        } catch (Throwable unused4) {
            mm4VarM3702b4 = null;
        }
        showRetryEventsAttr = new AttributeKey<>("SSEShowRetryEvents", new TypeInfo(c1337dzM3701a4, mm4VarM3702b4));
        C1337dz c1337dzM3701a5 = fm3.m3701a(ba1.class);
        try {
            t42 t42Var = v42.Companion;
            mm4 mm4VarM3702b5 = fm3.m3702b(TypeInfo.class);
            t42Var.getClass();
            v42 v42VarM9939a = t42.m9939a(mm4VarM3702b5);
            v42 v42VarM9939a2 = t42.m9939a(fm3.m3702b(String.class));
            gm3 gm3Var = fm3.f5138a;
            C1337dz c1337dzM3701a6 = fm3.m3701a(Object.class);
            List list = Collections.EMPTY_LIST;
            gm3Var.getClass();
            list.getClass();
            mm4VarM3704d = fm3.m3704d(ba1.class, v42VarM9939a, v42VarM9939a2, t42.m9939a(new mm4(c1337dzM3701a6, list, 1)));
        } catch (Throwable unused5) {
        }
        deserializerAttr = new AttributeKey<>("SSEDeserializer", new TypeInfo(c1337dzM3701a5, mm4VarM3704d));
    }

    public static final void SSE(HttpClientConfig<?> httpClientConfig, n91 n91Var) {
        httpClientConfig.getClass();
        n91Var.getClass();
        httpClientConfig.install(SSEKt.getSSE(), new C2381jt(0, n91Var));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SSE$lambda$0(n91 n91Var, SSEConfig sSEConfig) {
        sSEConfig.getClass();
        n91Var.invoke(sSEConfig);
        return Unit.INSTANCE;
    }

    private static final <T> void addAttribute(HttpRequestBuilder httpRequestBuilder, AttributeKey<T> attributeKey, T t) {
        if (t != null) {
            httpRequestBuilder.getAttributes().put(attributeKey, t);
        }
    }

    public static final AttributeKey<ba1> getDeserializerAttr() {
        return deserializerAttr;
    }

    public static final AttributeKey<ap0> getReconnectionTimeAttr() {
        return reconnectionTimeAttr;
    }

    public static final AttributeKey<Boolean> getShowCommentEventsAttr() {
        return showCommentEventsAttr;
    }

    public static final AttributeKey<Boolean> getShowRetryEventsAttr() {
        return showRetryEventsAttr;
    }

    public static final AttributeKey<Boolean> getSseRequestAttr() {
        return sseRequestAttr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Throwable mapToSSEException(HttpResponse httpResponse, Throwable th) {
        return (!(th instanceof SSEClientException) || ((SSEClientException) th).getResponse() == null) ? new SSEClientException(httpResponse, th, th.getMessage()) : th;
    }

    /* JADX INFO: renamed from: processSession-rp2poPw, reason: not valid java name */
    private static final <T> Object m12160processSessionrp2poPw(HttpClient httpClient, ap0 ap0Var, Boolean bool, Boolean bool2, n91 n91Var, n91 n91Var2, Continuation<? super T> continuation) {
        HttpClientPluginKt.plugin(httpClient, SSEKt.getSSE());
        tx3.m10176a();
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        n91Var.invoke(httpRequestBuilder);
        addAttribute(httpRequestBuilder, sseRequestAttr, Boolean.TRUE);
        addAttribute(httpRequestBuilder, reconnectionTimeAttr, ap0Var);
        addAttribute(httpRequestBuilder, showCommentEventsAttr, bool);
        addAttribute(httpRequestBuilder, showRetryEventsAttr, bool2);
        n91Var2.invoke(httpRequestBuilder);
        Unit unit = Unit.INSTANCE;
        new HttpStatement(httpRequestBuilder, httpClient);
        nz1.m7895K();
        throw null;
    }

    /* JADX INFO: renamed from: serverSentEvents-1wIb-0I, reason: not valid java name */
    public static final Object m12161serverSentEvents1wIb0I(HttpClient httpClient, String str, String str2, Integer num, String str3, ap0 ap0Var, Boolean bool, Boolean bool2, n91 n91Var, ba1 ba1Var, Continuation<? super Unit> continuation) {
        Object objM12169serverSentEventsmY9Nd3A = m12169serverSentEventsmY9Nd3A(httpClient, new C1495gt(str, str2, num, str3, n91Var, 0), ap0Var, bool, bool2, ba1Var, continuation);
        return objM12169serverSentEventsmY9Nd3A == vz1.getCOROUTINE_SUSPENDED() ? objM12169serverSentEventsmY9Nd3A : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: serverSentEvents-1wIb-0I$default, reason: not valid java name */
    public static /* synthetic */ Object m12162serverSentEvents1wIb0I$default(HttpClient httpClient, String str, String str2, Integer num, String str3, ap0 ap0Var, Boolean bool, Boolean bool2, n91 n91Var, ba1 ba1Var, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            num = null;
        }
        if ((i & 8) != 0) {
            str3 = null;
        }
        if ((i & 16) != 0) {
            ap0Var = null;
        }
        if ((i & 32) != 0) {
            bool = null;
        }
        if ((i & 64) != 0) {
            bool2 = null;
        }
        if ((i & 128) != 0) {
            n91Var = new C1400et(8);
        }
        return m12161serverSentEvents1wIb0I(httpClient, str, str2, num, str3, ap0Var, bool, bool2, n91Var, ba1Var, continuation);
    }

    /* JADX INFO: renamed from: serverSentEvents-3bFjkrY, reason: not valid java name */
    public static final Object m12163serverSentEvents3bFjkrY(HttpClient httpClient, String str, ap0 ap0Var, Boolean bool, Boolean bool2, n91 n91Var, ba1 ba1Var, Continuation<? super Unit> continuation) {
        Object objM12169serverSentEventsmY9Nd3A = m12169serverSentEventsmY9Nd3A(httpClient, new C1544ht(str, n91Var, 1), ap0Var, bool, bool2, ba1Var, continuation);
        return objM12169serverSentEventsmY9Nd3A == vz1.getCOROUTINE_SUSPENDED() ? objM12169serverSentEventsmY9Nd3A : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: serverSentEvents-3bFjkrY$default, reason: not valid java name */
    public static /* synthetic */ Object m12164serverSentEvents3bFjkrY$default(HttpClient httpClient, String str, ap0 ap0Var, Boolean bool, Boolean bool2, n91 n91Var, ba1 ba1Var, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            ap0Var = null;
        }
        if ((i & 4) != 0) {
            bool = null;
        }
        if ((i & 8) != 0) {
            bool2 = null;
        }
        if ((i & 16) != 0) {
            n91Var = new C1400et(7);
        }
        return m12163serverSentEvents3bFjkrY(httpClient, str, ap0Var, bool, bool2, n91Var, ba1Var, continuation);
    }

    /* JADX INFO: renamed from: serverSentEvents-BqdlHlk, reason: not valid java name */
    public static final Object m12165serverSentEventsBqdlHlk(HttpClient httpClient, String str, String str2, Integer num, String str3, ba1 ba1Var, ap0 ap0Var, Boolean bool, Boolean bool2, n91 n91Var, ba1 ba1Var2, Continuation<? super Unit> continuation) {
        Object objM12167serverSentEventsMswn_c = m12167serverSentEventsMswn_c(httpClient, new C1495gt(str, str2, num, str3, n91Var, 3), ba1Var, ap0Var, bool, bool2, ba1Var2, continuation);
        return objM12167serverSentEventsMswn_c == vz1.getCOROUTINE_SUSPENDED() ? objM12167serverSentEventsMswn_c : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: serverSentEvents-BqdlHlk$default, reason: not valid java name */
    public static /* synthetic */ Object m12166serverSentEventsBqdlHlk$default(HttpClient httpClient, String str, String str2, Integer num, String str3, ba1 ba1Var, ap0 ap0Var, Boolean bool, Boolean bool2, n91 n91Var, ba1 ba1Var2, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            num = null;
        }
        if ((i & 8) != 0) {
            str3 = null;
        }
        if ((i & 32) != 0) {
            ap0Var = null;
        }
        if ((i & 64) != 0) {
            bool = null;
        }
        if ((i & 128) != 0) {
            bool2 = null;
        }
        if ((i & 256) != 0) {
            n91Var = new C1400et(5);
        }
        return m12165serverSentEventsBqdlHlk(httpClient, str, str2, num, str3, ba1Var, ap0Var, bool, bool2, n91Var, ba1Var2, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    /* JADX INFO: renamed from: serverSentEvents-Mswn-_c, reason: not valid java name */
    public static final Object m12167serverSentEventsMswn_c(HttpClient httpClient, n91 n91Var, ba1 ba1Var, ap0 ap0Var, Boolean bool, Boolean bool2, ba1 ba1Var2, Continuation<? super Unit> continuation) {
        BuildersKt$serverSentEvents$8 buildersKt$serverSentEvents$8;
        ba1 ba1Var3;
        ClientSSESessionWithDeserialization clientSSESessionWithDeserialization;
        Throwable th;
        ClientSSESessionWithDeserialization clientSSESessionWithDeserialization2;
        if (continuation instanceof BuildersKt$serverSentEvents$8) {
            buildersKt$serverSentEvents$8 = (BuildersKt$serverSentEvents$8) continuation;
            int i = buildersKt$serverSentEvents$8.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                buildersKt$serverSentEvents$8.label = i - Integer.MIN_VALUE;
            } else {
                buildersKt$serverSentEvents$8 = new BuildersKt$serverSentEvents$8(continuation);
            }
        } else {
            buildersKt$serverSentEvents$8 = new BuildersKt$serverSentEvents$8(continuation);
        }
        BuildersKt$serverSentEvents$8 buildersKt$serverSentEvents$9 = buildersKt$serverSentEvents$8;
        Object obj = buildersKt$serverSentEvents$9.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = buildersKt$serverSentEvents$9.label;
        try {
            try {
                if (i2 == 0) {
                    AbstractC2425a.m6890b(obj);
                    buildersKt$serverSentEvents$9.L$0 = ba1Var2;
                    buildersKt$serverSentEvents$9.label = 1;
                    Object objM12177serverSentEventsSessionmY9Nd3A = m12177serverSentEventsSessionmY9Nd3A(httpClient, ba1Var, ap0Var, bool, bool2, n91Var, buildersKt$serverSentEvents$9);
                    if (objM12177serverSentEventsSessionmY9Nd3A != coroutine_suspended) {
                        obj = objM12177serverSentEventsSessionmY9Nd3A;
                        ba1Var3 = ba1Var2;
                    }
                    return coroutine_suspended;
                }
                if (i2 != 1) {
                    if (i2 != 2) {
                        C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    clientSSESessionWithDeserialization2 = (ClientSSESessionWithDeserialization) buildersKt$serverSentEvents$9.L$0;
                    try {
                        AbstractC2425a.m6890b(obj);
                        u30.m10284j(clientSSESessionWithDeserialization2, null);
                        return Unit.INSTANCE;
                    } catch (CancellationException e) {
                        throw e;
                    } catch (Throwable th2) {
                        th = th2;
                        throw mapToSSEException(clientSSESessionWithDeserialization2.getCall().getResponse(), th);
                    }
                }
                ba1Var3 = (ba1) buildersKt$serverSentEvents$9.L$0;
                AbstractC2425a.m6890b(obj);
                buildersKt$serverSentEvents$9.L$0 = clientSSESessionWithDeserialization;
                buildersKt$serverSentEvents$9.label = 2;
                if (ba1Var3.invoke(clientSSESessionWithDeserialization, buildersKt$serverSentEvents$9) != coroutine_suspended) {
                    clientSSESessionWithDeserialization2 = clientSSESessionWithDeserialization;
                    u30.m10284j(clientSSESessionWithDeserialization2, null);
                    return Unit.INSTANCE;
                }
                return coroutine_suspended;
            } catch (CancellationException e2) {
                throw e2;
            } catch (Throwable th3) {
                th = th3;
                clientSSESessionWithDeserialization2 = clientSSESessionWithDeserialization;
                throw mapToSSEException(clientSSESessionWithDeserialization2.getCall().getResponse(), th);
            }
            clientSSESessionWithDeserialization = (ClientSSESessionWithDeserialization) obj;
        } catch (Throwable th4) {
            u30.m10284j(httpClient, null);
            throw th4;
        }
    }

    /* JADX INFO: renamed from: serverSentEvents-Mswn-_c$default, reason: not valid java name */
    public static /* synthetic */ Object m12168serverSentEventsMswn_c$default(HttpClient httpClient, n91 n91Var, ba1 ba1Var, ap0 ap0Var, Boolean bool, Boolean bool2, ba1 ba1Var2, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            ap0Var = null;
        }
        if ((i & 8) != 0) {
            bool = null;
        }
        if ((i & 16) != 0) {
            bool2 = null;
        }
        return m12167serverSentEventsMswn_c(httpClient, n91Var, ba1Var, ap0Var, bool, bool2, ba1Var2, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0066, code lost:
    
        if (r14.invoke(r9, r6) == r0) goto L29;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.lang.Object, kotlin.Unit] */
    /* JADX INFO: renamed from: serverSentEvents-mY9Nd3A, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m12169serverSentEventsmY9Nd3A(io.ktor.client.HttpClient r9, p000.n91 r10, p000.ap0 r11, java.lang.Boolean r12, java.lang.Boolean r13, p000.ba1 r14, kotlin.coroutines.Continuation<? super kotlin.Unit> r15) {
        /*
            boolean r0 = r15 instanceof io.ktor.client.plugins.sse.BuildersKt$serverSentEvents$1
            if (r0 == 0) goto L14
            r0 = r15
            io.ktor.client.plugins.sse.BuildersKt$serverSentEvents$1 r0 = (io.ktor.client.plugins.sse.BuildersKt$serverSentEvents$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.label = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            io.ktor.client.plugins.sse.BuildersKt$serverSentEvents$1 r0 = new io.ktor.client.plugins.sse.BuildersKt$serverSentEvents$1
            r0.<init>(r15)
            goto L12
        L1a:
            java.lang.Object r15 = r6.result
            java.lang.Object r0 = p000.vz1.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r7 = 0
            r8 = 2
            r2 = 1
            if (r1 == 0) goto L48
            if (r1 == r2) goto L3f
            if (r1 != r8) goto L39
            java.lang.Object r9 = r6.L$0
            io.ktor.client.plugins.sse.ClientSSESession r9 = (io.ktor.client.plugins.sse.ClientSSESession) r9
            kotlin.AbstractC2425a.m6890b(r15)     // Catch: java.lang.Throwable -> L33 java.util.concurrent.CancellationException -> L36
            goto L69
        L33:
            r0 = move-exception
            r10 = r0
            goto L6f
        L36:
            r0 = move-exception
            r10 = r0
            goto L7f
        L39:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            p000.C0522cg.m1953m(r9)
            return r7
        L3f:
            java.lang.Object r9 = r6.L$0
            r14 = r9
            ba1 r14 = (p000.ba1) r14
            kotlin.AbstractC2425a.m6890b(r15)
            goto L5b
        L48:
            kotlin.AbstractC2425a.m6890b(r15)
            r6.L$0 = r14
            r6.label = r2
            r1 = r9
            r5 = r10
            r2 = r11
            r3 = r12
            r4 = r13
            java.lang.Object r15 = m12175serverSentEventsSessioni8z2VEo(r1, r2, r3, r4, r5, r6)
            if (r15 != r0) goto L5b
            goto L68
        L5b:
            r9 = r15
            io.ktor.client.plugins.sse.ClientSSESession r9 = (io.ktor.client.plugins.sse.ClientSSESession) r9
            r6.L$0 = r9     // Catch: java.lang.Throwable -> L33 java.util.concurrent.CancellationException -> L36
            r6.label = r8     // Catch: java.lang.Throwable -> L33 java.util.concurrent.CancellationException -> L36
            java.lang.Object r10 = r14.invoke(r9, r6)     // Catch: java.lang.Throwable -> L33 java.util.concurrent.CancellationException -> L36
            if (r10 != r0) goto L69
        L68:
            return r0
        L69:
            p000.u30.m10284j(r9, r7)
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        L6f:
            io.ktor.client.call.HttpClientCall r11 = r9.getCall()     // Catch: java.lang.Throwable -> L7c
            io.ktor.client.statement.HttpResponse r11 = r11.getResponse()     // Catch: java.lang.Throwable -> L7c
            java.lang.Throwable r10 = mapToSSEException(r11, r10)     // Catch: java.lang.Throwable -> L7c
            throw r10     // Catch: java.lang.Throwable -> L7c
        L7c:
            r0 = move-exception
            r10 = r0
            goto L80
        L7f:
            throw r10     // Catch: java.lang.Throwable -> L7c
        L80:
            p000.u30.m10284j(r9, r7)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.sse.BuildersKt.m12169serverSentEventsmY9Nd3A(io.ktor.client.HttpClient, n91, ap0, java.lang.Boolean, java.lang.Boolean, ba1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: serverSentEvents-mY9Nd3A$default, reason: not valid java name */
    public static /* synthetic */ Object m12170serverSentEventsmY9Nd3A$default(HttpClient httpClient, n91 n91Var, ap0 ap0Var, Boolean bool, Boolean bool2, ba1 ba1Var, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            ap0Var = null;
        }
        if ((i & 4) != 0) {
            bool = null;
        }
        if ((i & 8) != 0) {
            bool2 = null;
        }
        return m12169serverSentEventsmY9Nd3A(httpClient, n91Var, ap0Var, bool, bool2, ba1Var, continuation);
    }

    /* JADX INFO: renamed from: serverSentEvents-pTj2aPc, reason: not valid java name */
    public static final Object m12171serverSentEventspTj2aPc(HttpClient httpClient, String str, ba1 ba1Var, ap0 ap0Var, Boolean bool, Boolean bool2, n91 n91Var, ba1 ba1Var2, Continuation<? super Unit> continuation) {
        Object objM12167serverSentEventsMswn_c = m12167serverSentEventsMswn_c(httpClient, new C1544ht(str, n91Var, 3), ba1Var, ap0Var, bool, bool2, ba1Var2, continuation);
        return objM12167serverSentEventsMswn_c == vz1.getCOROUTINE_SUSPENDED() ? objM12167serverSentEventsMswn_c : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: serverSentEvents-pTj2aPc$default, reason: not valid java name */
    public static /* synthetic */ Object m12172serverSentEventspTj2aPc$default(HttpClient httpClient, String str, ba1 ba1Var, ap0 ap0Var, Boolean bool, Boolean bool2, n91 n91Var, ba1 ba1Var2, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            ap0Var = null;
        }
        if ((i & 8) != 0) {
            bool = null;
        }
        if ((i & 16) != 0) {
            bool2 = null;
        }
        if ((i & 32) != 0) {
            n91Var = new C1400et(10);
        }
        return m12171serverSentEventspTj2aPc(httpClient, str, ba1Var, ap0Var, bool, bool2, n91Var, ba1Var2, continuation);
    }

    /* JADX INFO: renamed from: serverSentEventsSession-Mswn-_c, reason: not valid java name */
    public static final Object m12173serverSentEventsSessionMswn_c(HttpClient httpClient, String str, ba1 ba1Var, ap0 ap0Var, Boolean bool, Boolean bool2, n91 n91Var, Continuation<? super ClientSSESessionWithDeserialization> continuation) {
        return m12177serverSentEventsSessionmY9Nd3A(httpClient, ba1Var, ap0Var, bool, bool2, new C1544ht(str, n91Var, 0), continuation);
    }

    /* JADX INFO: renamed from: serverSentEventsSession-Mswn-_c$default, reason: not valid java name */
    public static /* synthetic */ Object m12174serverSentEventsSessionMswn_c$default(HttpClient httpClient, String str, ba1 ba1Var, ap0 ap0Var, Boolean bool, Boolean bool2, n91 n91Var, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            ap0Var = null;
        }
        if ((i & 8) != 0) {
            bool = null;
        }
        if ((i & 16) != 0) {
            bool2 = null;
        }
        if ((i & 32) != 0) {
            n91Var = new C1400et(6);
        }
        return m12173serverSentEventsSessionMswn_c(httpClient, str, ba1Var, ap0Var, bool, bool2, n91Var, continuation);
    }

    /* JADX INFO: renamed from: serverSentEventsSession-i8z2VEo, reason: not valid java name */
    public static final Object m12175serverSentEventsSessioni8z2VEo(HttpClient httpClient, ap0 ap0Var, Boolean bool, Boolean bool2, n91 n91Var, Continuation<? super ClientSSESession> continuation) {
        HttpClientPluginKt.plugin(httpClient, SSEKt.getSSE());
        e40 e40VarM10176a = tx3.m10176a();
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        n91Var.invoke(httpRequestBuilder);
        addAttribute(httpRequestBuilder, sseRequestAttr, Boolean.TRUE);
        addAttribute(httpRequestBuilder, reconnectionTimeAttr, ap0Var);
        addAttribute(httpRequestBuilder, showCommentEventsAttr, bool);
        addAttribute(httpRequestBuilder, showRetryEventsAttr, bool2);
        ym4.m11704s(httpClient, null, new C1882xe0842c65(new HttpStatement(httpRequestBuilder, httpClient), e40VarM10176a, null), 3);
        return e40VarM10176a.await(continuation);
    }

    /* JADX INFO: renamed from: serverSentEventsSession-i8z2VEo$default, reason: not valid java name */
    public static /* synthetic */ Object m12176serverSentEventsSessioni8z2VEo$default(HttpClient httpClient, ap0 ap0Var, Boolean bool, Boolean bool2, n91 n91Var, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            ap0Var = null;
        }
        if ((i & 2) != 0) {
            bool = null;
        }
        if ((i & 4) != 0) {
            bool2 = null;
        }
        return m12175serverSentEventsSessioni8z2VEo(httpClient, ap0Var, bool, bool2, n91Var, continuation);
    }

    /* JADX INFO: renamed from: serverSentEventsSession-mY9Nd3A, reason: not valid java name */
    public static final Object m12177serverSentEventsSessionmY9Nd3A(HttpClient httpClient, ba1 ba1Var, ap0 ap0Var, Boolean bool, Boolean bool2, n91 n91Var, Continuation<? super ClientSSESessionWithDeserialization> continuation) {
        HttpClientPluginKt.plugin(httpClient, SSEKt.getSSE());
        e40 e40VarM10176a = tx3.m10176a();
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        n91Var.invoke(httpRequestBuilder);
        addAttribute(httpRequestBuilder, sseRequestAttr, Boolean.TRUE);
        addAttribute(httpRequestBuilder, reconnectionTimeAttr, ap0Var);
        addAttribute(httpRequestBuilder, showCommentEventsAttr, bool);
        addAttribute(httpRequestBuilder, showRetryEventsAttr, bool2);
        addAttribute(httpRequestBuilder, deserializerAttr, ba1Var);
        ym4.m11704s(httpClient, null, new C1883x557464bd(new HttpStatement(httpRequestBuilder, httpClient), e40VarM10176a, null), 3);
        return e40VarM10176a.await(continuation);
    }

    /* JADX INFO: renamed from: serverSentEventsSession-mY9Nd3A$default, reason: not valid java name */
    public static /* synthetic */ Object m12180serverSentEventsSessionmY9Nd3A$default(HttpClient httpClient, String str, ap0 ap0Var, Boolean bool, Boolean bool2, n91 n91Var, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            ap0Var = null;
        }
        if ((i & 4) != 0) {
            bool = null;
        }
        if ((i & 8) != 0) {
            bool2 = null;
        }
        if ((i & 16) != 0) {
            n91Var = new C1400et(24);
        }
        return m12178serverSentEventsSessionmY9Nd3A(httpClient, str, ap0Var, bool, bool2, n91Var, (Continuation<? super ClientSSESession>) continuation);
    }

    /* JADX INFO: renamed from: serverSentEventsSession-tL6_L-A, reason: not valid java name */
    public static final Object m12181serverSentEventsSessiontL6_LA(HttpClient httpClient, String str, String str2, Integer num, String str3, ba1 ba1Var, ap0 ap0Var, Boolean bool, Boolean bool2, n91 n91Var, Continuation<? super ClientSSESessionWithDeserialization> continuation) {
        return m12177serverSentEventsSessionmY9Nd3A(httpClient, ba1Var, ap0Var, bool, bool2, new C1495gt(str, str2, num, str3, n91Var, 2), continuation);
    }

    /* JADX INFO: renamed from: serverSentEventsSession-tL6_L-A$default, reason: not valid java name */
    public static /* synthetic */ Object m12182serverSentEventsSessiontL6_LA$default(HttpClient httpClient, String str, String str2, Integer num, String str3, ba1 ba1Var, ap0 ap0Var, Boolean bool, Boolean bool2, n91 n91Var, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            num = null;
        }
        if ((i & 8) != 0) {
            str3 = null;
        }
        if ((i & 32) != 0) {
            ap0Var = null;
        }
        if ((i & 64) != 0) {
            bool = null;
        }
        if ((i & 128) != 0) {
            bool2 = null;
        }
        if ((i & 256) != 0) {
            n91Var = new C1400et(12);
        }
        return m12181serverSentEventsSessiontL6_LA(httpClient, str, str2, num, str3, ba1Var, ap0Var, bool, bool2, n91Var, continuation);
    }

    /* JADX INFO: renamed from: serverSentEventsSession-xEWcMm4, reason: not valid java name */
    public static final Object m12183serverSentEventsSessionxEWcMm4(HttpClient httpClient, String str, String str2, Integer num, String str3, ap0 ap0Var, Boolean bool, Boolean bool2, n91 n91Var, Continuation<? super ClientSSESession> continuation) {
        return m12175serverSentEventsSessioni8z2VEo(httpClient, ap0Var, bool, bool2, new C1495gt(str, str2, num, str3, n91Var, 1), continuation);
    }

    /* JADX INFO: renamed from: serverSentEventsSession-xEWcMm4$default, reason: not valid java name */
    public static /* synthetic */ Object m12184serverSentEventsSessionxEWcMm4$default(HttpClient httpClient, String str, String str2, Integer num, String str3, ap0 ap0Var, Boolean bool, Boolean bool2, n91 n91Var, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            num = null;
        }
        if ((i & 8) != 0) {
            str3 = null;
        }
        if ((i & 16) != 0) {
            ap0Var = null;
        }
        if ((i & 32) != 0) {
            bool = null;
        }
        if ((i & 64) != 0) {
            bool2 = null;
        }
        if ((i & 128) != 0) {
            n91Var = new C1400et(16);
        }
        return m12183serverSentEventsSessionxEWcMm4(httpClient, str, str2, num, str3, ap0Var, bool, bool2, n91Var, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit serverSentEventsSession_Mswn__c$lambda$17(HttpRequestBuilder httpRequestBuilder) {
        httpRequestBuilder.getClass();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit serverSentEventsSession_Mswn__c$lambda$18(String str, n91 n91Var, HttpRequestBuilder httpRequestBuilder) {
        httpRequestBuilder.getClass();
        URLParserKt.takeFrom(httpRequestBuilder.getUrl(), str);
        n91Var.invoke(httpRequestBuilder);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit serverSentEventsSession_mY9Nd3A$lambda$4(HttpRequestBuilder httpRequestBuilder) {
        httpRequestBuilder.getClass();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit serverSentEventsSession_mY9Nd3A$lambda$5(String str, n91 n91Var, HttpRequestBuilder httpRequestBuilder) {
        httpRequestBuilder.getClass();
        URLParserKt.takeFrom(httpRequestBuilder.getUrl(), str);
        n91Var.invoke(httpRequestBuilder);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit serverSentEventsSession_tL6_L_A$lambda$15(HttpRequestBuilder httpRequestBuilder) {
        httpRequestBuilder.getClass();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit serverSentEventsSession_tL6_L_A$lambda$16(String str, String str2, Integer num, String str3, n91 n91Var, HttpRequestBuilder httpRequestBuilder) {
        httpRequestBuilder.getClass();
        HttpRequestKt.url$default(httpRequestBuilder, str, str2, num, str3, null, 16, null);
        n91Var.invoke(httpRequestBuilder);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit serverSentEventsSession_xEWcMm4$lambda$2(HttpRequestBuilder httpRequestBuilder) {
        httpRequestBuilder.getClass();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit serverSentEventsSession_xEWcMm4$lambda$3(String str, String str2, Integer num, String str3, n91 n91Var, HttpRequestBuilder httpRequestBuilder) {
        httpRequestBuilder.getClass();
        HttpRequestKt.url$default(httpRequestBuilder, str, str2, num, str3, null, 16, null);
        n91Var.invoke(httpRequestBuilder);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit serverSentEvents_1wIb_0I$lambda$6(HttpRequestBuilder httpRequestBuilder) {
        httpRequestBuilder.getClass();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit serverSentEvents_1wIb_0I$lambda$7(String str, String str2, Integer num, String str3, n91 n91Var, HttpRequestBuilder httpRequestBuilder) {
        httpRequestBuilder.getClass();
        HttpRequestKt.url$default(httpRequestBuilder, str, str2, num, str3, null, 16, null);
        n91Var.invoke(httpRequestBuilder);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit serverSentEvents_3bFjkrY$lambda$8(HttpRequestBuilder httpRequestBuilder) {
        httpRequestBuilder.getClass();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit serverSentEvents_3bFjkrY$lambda$9(String str, n91 n91Var, HttpRequestBuilder httpRequestBuilder) {
        httpRequestBuilder.getClass();
        URLParserKt.takeFrom(httpRequestBuilder.getUrl(), str);
        n91Var.invoke(httpRequestBuilder);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit serverSentEvents_BqdlHlk$lambda$19(HttpRequestBuilder httpRequestBuilder) {
        httpRequestBuilder.getClass();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit serverSentEvents_BqdlHlk$lambda$20(String str, String str2, Integer num, String str3, n91 n91Var, HttpRequestBuilder httpRequestBuilder) {
        httpRequestBuilder.getClass();
        HttpRequestKt.url$default(httpRequestBuilder, str, str2, num, str3, null, 16, null);
        n91Var.invoke(httpRequestBuilder);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit serverSentEvents_pTj2aPc$lambda$21(HttpRequestBuilder httpRequestBuilder) {
        httpRequestBuilder.getClass();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit serverSentEvents_pTj2aPc$lambda$22(String str, n91 n91Var, HttpRequestBuilder httpRequestBuilder) {
        httpRequestBuilder.getClass();
        URLParserKt.takeFrom(httpRequestBuilder.getUrl(), str);
        n91Var.invoke(httpRequestBuilder);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: sse-BAHpl2s, reason: not valid java name */
    public static final Object m12185sseBAHpl2s(HttpClient httpClient, String str, String str2, Integer num, String str3, n91 n91Var, ba1 ba1Var, ap0 ap0Var, Boolean bool, Boolean bool2, ba1 ba1Var2, Continuation<? super Unit> continuation) {
        Object objM12165serverSentEventsBqdlHlk = m12165serverSentEventsBqdlHlk(httpClient, str, str2, num, str3, ba1Var, ap0Var, bool, bool2, n91Var, ba1Var2, continuation);
        return objM12165serverSentEventsBqdlHlk == vz1.getCOROUTINE_SUSPENDED() ? objM12165serverSentEventsBqdlHlk : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: sse-BAHpl2s$default, reason: not valid java name */
    public static /* synthetic */ Object m12186sseBAHpl2s$default(HttpClient httpClient, String str, String str2, Integer num, String str3, n91 n91Var, ba1 ba1Var, ap0 ap0Var, Boolean bool, Boolean bool2, ba1 ba1Var2, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            num = null;
        }
        if ((i & 8) != 0) {
            str3 = null;
        }
        if ((i & 16) != 0) {
            n91Var = new C1400et(14);
        }
        if ((i & 64) != 0) {
            ap0Var = null;
        }
        if ((i & 128) != 0) {
            bool = null;
        }
        if ((i & 256) != 0) {
            bool2 = null;
        }
        return m12185sseBAHpl2s(httpClient, str, str2, num, str3, n91Var, ba1Var, ap0Var, bool, bool2, ba1Var2, continuation);
    }

    /* JADX INFO: renamed from: sse-Mswn-_c, reason: not valid java name */
    public static final Object m12187sseMswn_c(HttpClient httpClient, String str, n91 n91Var, ap0 ap0Var, Boolean bool, Boolean bool2, ba1 ba1Var, Continuation<? super Unit> continuation) {
        Object objM12163serverSentEvents3bFjkrY = m12163serverSentEvents3bFjkrY(httpClient, str, ap0Var, bool, bool2, n91Var, ba1Var, continuation);
        return objM12163serverSentEvents3bFjkrY == vz1.getCOROUTINE_SUSPENDED() ? objM12163serverSentEvents3bFjkrY : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: sse-Mswn-_c$default, reason: not valid java name */
    public static /* synthetic */ Object m12189sseMswn_c$default(HttpClient httpClient, String str, n91 n91Var, ap0 ap0Var, Boolean bool, Boolean bool2, ba1 ba1Var, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            n91Var = new C1400et(21);
        }
        return m12187sseMswn_c(httpClient, str, n91Var, (i & 4) != 0 ? null : ap0Var, (i & 8) != 0 ? null : bool, (i & 16) != 0 ? null : bool2, ba1Var, (Continuation<? super Unit>) continuation);
    }

    /* JADX INFO: renamed from: sse-Q9yt8Vw, reason: not valid java name */
    public static final Object m12191sseQ9yt8Vw(HttpClient httpClient, String str, n91 n91Var, ba1 ba1Var, ap0 ap0Var, Boolean bool, Boolean bool2, ba1 ba1Var2, Continuation<? super Unit> continuation) {
        Object objM12171serverSentEventspTj2aPc = m12171serverSentEventspTj2aPc(httpClient, str, ba1Var, ap0Var, bool, bool2, n91Var, ba1Var2, continuation);
        return objM12171serverSentEventspTj2aPc == vz1.getCOROUTINE_SUSPENDED() ? objM12171serverSentEventspTj2aPc : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: sse-Q9yt8Vw$default, reason: not valid java name */
    public static /* synthetic */ Object m12192sseQ9yt8Vw$default(HttpClient httpClient, String str, n91 n91Var, ba1 ba1Var, ap0 ap0Var, Boolean bool, Boolean bool2, ba1 ba1Var2, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            n91Var = new C1400et(13);
        }
        return m12191sseQ9yt8Vw(httpClient, str, n91Var, ba1Var, (i & 8) != 0 ? null : ap0Var, (i & 16) != 0 ? null : bool, (i & 32) != 0 ? null : bool2, ba1Var2, continuation);
    }

    /* JADX INFO: renamed from: sse-mY9Nd3A, reason: not valid java name */
    public static final Object m12193ssemY9Nd3A(HttpClient httpClient, n91 n91Var, ap0 ap0Var, Boolean bool, Boolean bool2, ba1 ba1Var, Continuation<? super Unit> continuation) {
        Object objM12169serverSentEventsmY9Nd3A = m12169serverSentEventsmY9Nd3A(httpClient, n91Var, ap0Var, bool, bool2, ba1Var, continuation);
        return objM12169serverSentEventsmY9Nd3A == vz1.getCOROUTINE_SUSPENDED() ? objM12169serverSentEventsmY9Nd3A : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: sse-mY9Nd3A$default, reason: not valid java name */
    public static /* synthetic */ Object m12194ssemY9Nd3A$default(HttpClient httpClient, n91 n91Var, ap0 ap0Var, Boolean bool, Boolean bool2, ba1 ba1Var, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            ap0Var = null;
        }
        if ((i & 4) != 0) {
            bool = null;
        }
        if ((i & 8) != 0) {
            bool2 = null;
        }
        return m12193ssemY9Nd3A(httpClient, n91Var, ap0Var, bool, bool2, ba1Var, continuation);
    }

    /* JADX INFO: renamed from: sse-tL6_L-A, reason: not valid java name */
    public static final Object m12195ssetL6_LA(HttpClient httpClient, String str, String str2, Integer num, String str3, n91 n91Var, ap0 ap0Var, Boolean bool, Boolean bool2, ba1 ba1Var, Continuation<? super Unit> continuation) {
        Object objM12161serverSentEvents1wIb0I = m12161serverSentEvents1wIb0I(httpClient, str, str2, num, str3, ap0Var, bool, bool2, n91Var, ba1Var, continuation);
        return objM12161serverSentEvents1wIb0I == vz1.getCOROUTINE_SUSPENDED() ? objM12161serverSentEvents1wIb0I : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: sse-tL6_L-A$default, reason: not valid java name */
    public static /* synthetic */ Object m12196ssetL6_LA$default(HttpClient httpClient, String str, String str2, Integer num, String str3, n91 n91Var, ap0 ap0Var, Boolean bool, Boolean bool2, ba1 ba1Var, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            num = null;
        }
        if ((i & 8) != 0) {
            str3 = null;
        }
        if ((i & 16) != 0) {
            n91Var = new C1400et(9);
        }
        if ((i & 32) != 0) {
            ap0Var = null;
        }
        if ((i & 64) != 0) {
            bool = null;
        }
        if ((i & 128) != 0) {
            bool2 = null;
        }
        return m12195ssetL6_LA(httpClient, str, str2, num, str3, n91Var, ap0Var, bool, bool2, ba1Var, continuation);
    }

    /* JADX INFO: renamed from: sseSession-Mswn-_c, reason: not valid java name */
    public static final Object m12197sseSessionMswn_c(HttpClient httpClient, String str, ba1 ba1Var, ap0 ap0Var, Boolean bool, Boolean bool2, n91 n91Var, Continuation<? super ClientSSESessionWithDeserialization> continuation) {
        return m12173serverSentEventsSessionMswn_c(httpClient, str, ba1Var, ap0Var, bool, bool2, n91Var, continuation);
    }

    /* JADX INFO: renamed from: sseSession-Mswn-_c$default, reason: not valid java name */
    public static /* synthetic */ Object m12198sseSessionMswn_c$default(HttpClient httpClient, String str, ba1 ba1Var, ap0 ap0Var, Boolean bool, Boolean bool2, n91 n91Var, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            ap0Var = null;
        }
        if ((i & 8) != 0) {
            bool = null;
        }
        if ((i & 16) != 0) {
            bool2 = null;
        }
        if ((i & 32) != 0) {
            n91Var = new C1400et(11);
        }
        return m12197sseSessionMswn_c(httpClient, str, ba1Var, ap0Var, bool, bool2, n91Var, continuation);
    }

    /* JADX INFO: renamed from: sseSession-i8z2VEo, reason: not valid java name */
    public static final Object m12199sseSessioni8z2VEo(HttpClient httpClient, ap0 ap0Var, Boolean bool, Boolean bool2, n91 n91Var, Continuation<? super ClientSSESession> continuation) {
        return m12175serverSentEventsSessioni8z2VEo(httpClient, ap0Var, bool, bool2, n91Var, continuation);
    }

    /* JADX INFO: renamed from: sseSession-i8z2VEo$default, reason: not valid java name */
    public static /* synthetic */ Object m12200sseSessioni8z2VEo$default(HttpClient httpClient, ap0 ap0Var, Boolean bool, Boolean bool2, n91 n91Var, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            ap0Var = null;
        }
        if ((i & 2) != 0) {
            bool = null;
        }
        if ((i & 4) != 0) {
            bool2 = null;
        }
        return m12199sseSessioni8z2VEo(httpClient, ap0Var, bool, bool2, n91Var, continuation);
    }

    /* JADX INFO: renamed from: sseSession-mY9Nd3A, reason: not valid java name */
    public static final Object m12202sseSessionmY9Nd3A(HttpClient httpClient, String str, ap0 ap0Var, Boolean bool, Boolean bool2, n91 n91Var, Continuation<? super ClientSSESession> continuation) {
        return m12178serverSentEventsSessionmY9Nd3A(httpClient, str, ap0Var, bool, bool2, n91Var, continuation);
    }

    /* JADX INFO: renamed from: sseSession-mY9Nd3A$default, reason: not valid java name */
    public static /* synthetic */ Object m12204sseSessionmY9Nd3A$default(HttpClient httpClient, String str, ap0 ap0Var, Boolean bool, Boolean bool2, n91 n91Var, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            ap0Var = null;
        }
        if ((i & 4) != 0) {
            bool = null;
        }
        if ((i & 8) != 0) {
            bool2 = null;
        }
        if ((i & 16) != 0) {
            n91Var = new C1400et(23);
        }
        return m12202sseSessionmY9Nd3A(httpClient, str, ap0Var, bool, bool2, n91Var, (Continuation<? super ClientSSESession>) continuation);
    }

    /* JADX INFO: renamed from: sseSession-tL6_L-A, reason: not valid java name */
    public static final Object m12205sseSessiontL6_LA(HttpClient httpClient, String str, String str2, Integer num, String str3, ba1 ba1Var, ap0 ap0Var, Boolean bool, Boolean bool2, n91 n91Var, Continuation<? super ClientSSESessionWithDeserialization> continuation) {
        return m12181serverSentEventsSessiontL6_LA(httpClient, str, str2, num, str3, ba1Var, ap0Var, bool, bool2, n91Var, continuation);
    }

    /* JADX INFO: renamed from: sseSession-tL6_L-A$default, reason: not valid java name */
    public static /* synthetic */ Object m12206sseSessiontL6_LA$default(HttpClient httpClient, String str, String str2, Integer num, String str3, ba1 ba1Var, ap0 ap0Var, Boolean bool, Boolean bool2, n91 n91Var, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            num = null;
        }
        if ((i & 8) != 0) {
            str3 = null;
        }
        if ((i & 32) != 0) {
            ap0Var = null;
        }
        if ((i & 64) != 0) {
            bool = null;
        }
        if ((i & 128) != 0) {
            bool2 = null;
        }
        if ((i & 256) != 0) {
            n91Var = new C1400et(20);
        }
        return m12205sseSessiontL6_LA(httpClient, str, str2, num, str3, ba1Var, ap0Var, bool, bool2, n91Var, continuation);
    }

    /* JADX INFO: renamed from: sseSession-xEWcMm4, reason: not valid java name */
    public static final Object m12207sseSessionxEWcMm4(HttpClient httpClient, String str, String str2, Integer num, String str3, ap0 ap0Var, Boolean bool, Boolean bool2, n91 n91Var, Continuation<? super ClientSSESession> continuation) {
        return m12183serverSentEventsSessionxEWcMm4(httpClient, str, str2, num, str3, ap0Var, bool, bool2, n91Var, continuation);
    }

    /* JADX INFO: renamed from: sseSession-xEWcMm4$default, reason: not valid java name */
    public static /* synthetic */ Object m12208sseSessionxEWcMm4$default(HttpClient httpClient, String str, String str2, Integer num, String str3, ap0 ap0Var, Boolean bool, Boolean bool2, n91 n91Var, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            num = null;
        }
        if ((i & 8) != 0) {
            str3 = null;
        }
        if ((i & 16) != 0) {
            ap0Var = null;
        }
        if ((i & 32) != 0) {
            bool = null;
        }
        if ((i & 64) != 0) {
            bool2 = null;
        }
        if ((i & 128) != 0) {
            n91Var = new C1400et(18);
        }
        return m12207sseSessionxEWcMm4(httpClient, str, str2, num, str3, ap0Var, bool, bool2, n91Var, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit sseSession_Mswn__c$lambda$24(HttpRequestBuilder httpRequestBuilder) {
        httpRequestBuilder.getClass();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit sseSession_mY9Nd3A$lambda$11(HttpRequestBuilder httpRequestBuilder) {
        httpRequestBuilder.getClass();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit sseSession_tL6_L_A$lambda$23(HttpRequestBuilder httpRequestBuilder) {
        httpRequestBuilder.getClass();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit sseSession_xEWcMm4$lambda$10(HttpRequestBuilder httpRequestBuilder) {
        httpRequestBuilder.getClass();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit sse_BAHpl2s$lambda$25(HttpRequestBuilder httpRequestBuilder) {
        httpRequestBuilder.getClass();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit sse_Mswn__c$lambda$13(HttpRequestBuilder httpRequestBuilder) {
        httpRequestBuilder.getClass();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit sse_Q9yt8Vw$lambda$26(HttpRequestBuilder httpRequestBuilder) {
        httpRequestBuilder.getClass();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit sse_tL6_L_A$lambda$12(HttpRequestBuilder httpRequestBuilder) {
        httpRequestBuilder.getClass();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: sseSession-mY9Nd3A, reason: not valid java name */
    public static final Object m12201sseSessionmY9Nd3A(HttpClient httpClient, ba1 ba1Var, ap0 ap0Var, Boolean bool, Boolean bool2, n91 n91Var, Continuation<? super ClientSSESessionWithDeserialization> continuation) {
        return m12177serverSentEventsSessionmY9Nd3A(httpClient, ba1Var, ap0Var, bool, bool2, n91Var, continuation);
    }

    /* JADX INFO: renamed from: sse-Mswn-_c, reason: not valid java name */
    public static final Object m12188sseMswn_c(HttpClient httpClient, n91 n91Var, ba1 ba1Var, ap0 ap0Var, Boolean bool, Boolean bool2, ba1 ba1Var2, Continuation<? super Unit> continuation) {
        Object objM12167serverSentEventsMswn_c = m12167serverSentEventsMswn_c(httpClient, n91Var, ba1Var, ap0Var, bool, bool2, ba1Var2, continuation);
        return objM12167serverSentEventsMswn_c == vz1.getCOROUTINE_SUSPENDED() ? objM12167serverSentEventsMswn_c : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: serverSentEventsSession-mY9Nd3A$default, reason: not valid java name */
    public static /* synthetic */ Object m12179serverSentEventsSessionmY9Nd3A$default(HttpClient httpClient, ba1 ba1Var, ap0 ap0Var, Boolean bool, Boolean bool2, n91 n91Var, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            ap0Var = null;
        }
        if ((i & 4) != 0) {
            bool = null;
        }
        if ((i & 8) != 0) {
            bool2 = null;
        }
        return m12177serverSentEventsSessionmY9Nd3A(httpClient, ba1Var, ap0Var, bool, bool2, n91Var, (Continuation<? super ClientSSESessionWithDeserialization>) continuation);
    }

    /* JADX INFO: renamed from: sseSession-mY9Nd3A$default, reason: not valid java name */
    public static /* synthetic */ Object m12203sseSessionmY9Nd3A$default(HttpClient httpClient, ba1 ba1Var, ap0 ap0Var, Boolean bool, Boolean bool2, n91 n91Var, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            ap0Var = null;
        }
        if ((i & 4) != 0) {
            bool = null;
        }
        if ((i & 8) != 0) {
            bool2 = null;
        }
        return m12201sseSessionmY9Nd3A(httpClient, ba1Var, ap0Var, bool, bool2, n91Var, (Continuation<? super ClientSSESessionWithDeserialization>) continuation);
    }

    /* JADX INFO: renamed from: sse-Mswn-_c$default, reason: not valid java name */
    public static /* synthetic */ Object m12190sseMswn_c$default(HttpClient httpClient, n91 n91Var, ba1 ba1Var, ap0 ap0Var, Boolean bool, Boolean bool2, ba1 ba1Var2, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            ap0Var = null;
        }
        if ((i & 8) != 0) {
            bool = null;
        }
        if ((i & 16) != 0) {
            bool2 = null;
        }
        return m12188sseMswn_c(httpClient, n91Var, ba1Var, ap0Var, bool, bool2, ba1Var2, (Continuation<? super Unit>) continuation);
    }

    /* JADX INFO: renamed from: serverSentEventsSession-mY9Nd3A, reason: not valid java name */
    public static final Object m12178serverSentEventsSessionmY9Nd3A(HttpClient httpClient, String str, ap0 ap0Var, Boolean bool, Boolean bool2, n91 n91Var, Continuation<? super ClientSSESession> continuation) {
        return m12175serverSentEventsSessioni8z2VEo(httpClient, ap0Var, bool, bool2, new C1544ht(str, n91Var, 4), continuation);
    }
}
