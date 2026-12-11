package io.ktor.client.plugins;

import io.ktor.client.call.HttpClientCall;
import io.ktor.client.plugins.api.ClientPluginBuilder;
import io.ktor.client.plugins.api.Send;
import io.ktor.client.request.HttpRequestBuilder;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.ba1;
import p000.da1;
import p000.kh0;
import p000.pa4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@kh0(m6769c = "io.ktor.client.plugins.HttpRequestRetryKt$HttpRequestRetry$2$1", m6770f = "HttpRequestRetry.kt", m6771l = {352, 355, 371}, m6772m = "invokeSuspend")
public final class HttpRequestRetryKt$HttpRequestRetry$2$1 extends pa4 implements da1 {
    final /* synthetic */ ba1 $delay;
    final /* synthetic */ ba1 $delayMillis;
    final /* synthetic */ int $maxRetries;
    final /* synthetic */ ba1 $modifyRequest;
    final /* synthetic */ da1 $shouldRetry;
    final /* synthetic */ da1 $shouldRetryOnException;
    final /* synthetic */ ClientPluginBuilder<HttpRequestRetryConfig> $this_createClientPlugin;
    int I$0;
    int I$1;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HttpRequestRetryKt$HttpRequestRetry$2$1(da1 da1Var, da1 da1Var2, int i, ba1 ba1Var, ba1 ba1Var2, ClientPluginBuilder<HttpRequestRetryConfig> clientPluginBuilder, ba1 ba1Var3, Continuation<? super HttpRequestRetryKt$HttpRequestRetry$2$1> continuation) {
        super(3, continuation);
        this.$shouldRetry = da1Var;
        this.$shouldRetryOnException = da1Var2;
        this.$maxRetries = i;
        this.$delayMillis = ba1Var;
        this.$modifyRequest = ba1Var2;
        this.$this_createClientPlugin = clientPluginBuilder;
        this.$delay = ba1Var3;
    }

    @Override // p000.da1
    public final Object invoke(Send.Sender sender, HttpRequestBuilder httpRequestBuilder, Continuation<? super HttpClientCall> continuation) {
        HttpRequestRetryKt$HttpRequestRetry$2$1 httpRequestRetryKt$HttpRequestRetry$2$1 = new HttpRequestRetryKt$HttpRequestRetry$2$1(this.$shouldRetry, this.$shouldRetryOnException, this.$maxRetries, this.$delayMillis, this.$modifyRequest, this.$this_createClientPlugin, this.$delay, continuation);
        httpRequestRetryKt$HttpRequestRetry$2$1.L$0 = sender;
        httpRequestRetryKt$HttpRequestRetry$2$1.L$1 = httpRequestBuilder;
        return httpRequestRetryKt$HttpRequestRetry$2$1.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0150  */
    /* JADX WARN: Code duplicated, block: B:44:0x0152 A[Catch: all -> 0x0133, PHI: r0 r7 r8 r9 r10 r11 r12 r13 r14 r15
  0x0152: PHI (r0v6 java.lang.Object) = (r0v11 java.lang.Object), (r0v23 java.lang.Object) binds: [B:42:0x014e, B:18:0x00a0] A[DONT_GENERATE, DONT_INLINE]
  0x0152: PHI (r7v5 int) = (r7v6 int), (r7v11 int) binds: [B:42:0x014e, B:18:0x00a0] A[DONT_GENERATE, DONT_INLINE]
  0x0152: PHI (r8v6 int) = (r8v8 int), (r8v16 int) binds: [B:42:0x014e, B:18:0x00a0] A[DONT_GENERATE, DONT_INLINE]
  0x0152: PHI (r9v3 io.ktor.client.request.HttpRequestBuilder) = (r9v4 io.ktor.client.request.HttpRequestBuilder), (r9v14 io.ktor.client.request.HttpRequestBuilder) binds: [B:42:0x014e, B:18:0x00a0] A[DONT_GENERATE, DONT_INLINE]
  0x0152: PHI (r10v4 ba1) = (r10v5 ba1), (r10v17 ba1) binds: [B:42:0x014e, B:18:0x00a0] A[DONT_GENERATE, DONT_INLINE]
  0x0152: PHI (r11v4 ba1) = (r11v5 ba1), (r11v15 ba1) binds: [B:42:0x014e, B:18:0x00a0] A[DONT_GENERATE, DONT_INLINE]
  0x0152: PHI (r12v4 da1) = (r12v5 da1), (r12v16 da1) binds: [B:42:0x014e, B:18:0x00a0] A[DONT_GENERATE, DONT_INLINE]
  0x0152: PHI (r13v4 da1) = (r13v5 da1), (r13v12 da1) binds: [B:42:0x014e, B:18:0x00a0] A[DONT_GENERATE, DONT_INLINE]
  0x0152: PHI (r14v4 io.ktor.client.request.HttpRequestBuilder) = (r14v5 io.ktor.client.request.HttpRequestBuilder), (r14v11 io.ktor.client.request.HttpRequestBuilder) binds: [B:42:0x014e, B:18:0x00a0] A[DONT_GENERATE, DONT_INLINE]
  0x0152: PHI (r15v5 io.ktor.client.plugins.api.Send$Sender) = (r15v6 io.ktor.client.plugins.api.Send$Sender), (r15v11 io.ktor.client.plugins.api.Send$Sender) binds: [B:42:0x014e, B:18:0x00a0] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {all -> 0x0133, blocks: (B:38:0x011e, B:41:0x0136, B:44:0x0152, B:46:0x015a), top: B:64:0x011e }] */
    /* JADX WARN: Code duplicated, block: B:46:0x015a A[Catch: all -> 0x0133, TRY_LEAVE, TryCatch #1 {all -> 0x0133, blocks: (B:38:0x011e, B:41:0x0136, B:44:0x0152, B:46:0x015a), top: B:64:0x011e }] */
    /* JADX WARN: Code duplicated, block: B:50:0x017b  */
    /* JADX WARN: Code duplicated, block: B:51:0x017d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:52:0x017e A[Catch: all -> 0x0073, TRY_LEAVE, TryCatch #0 {all -> 0x0073, blocks: (B:48:0x0173, B:52:0x017e, B:12:0x006f, B:17:0x009d), top: B:63:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:60:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:64:0x011e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:60:0x01f0 -> B:8:0x003c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p000.AbstractC2620on
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            Method dump skipped, instruction units count: 543
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.HttpRequestRetryKt$HttpRequestRetry$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
