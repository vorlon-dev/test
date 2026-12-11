package io.ktor.client.plugins;

import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.util.logging.LoggerJvmKt;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.AbstractC3062yw;
import p000.C0522cg;
import p000.ba1;
import p000.f12;
import p000.kh0;
import p000.pa4;
import p000.qa0;
import p000.t93;
import p000.vz1;
import p000.yc2;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@kh0(m6769c = "io.ktor.client.plugins.HttpTimeoutKt$applyRequestTimeout$killer$1", m6770f = "HttpTimeout.kt", m6771l = {184}, m6772m = "invokeSuspend")
public final class HttpTimeoutKt$applyRequestTimeout$killer$1 extends pa4 implements ba1 {
    final /* synthetic */ f12 $executionContext;
    final /* synthetic */ HttpRequestBuilder $request;
    final /* synthetic */ Long $requestTimeout;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HttpTimeoutKt$applyRequestTimeout$killer$1(Long l, HttpRequestBuilder httpRequestBuilder, f12 f12Var, Continuation<? super HttpTimeoutKt$applyRequestTimeout$killer$1> continuation) {
        super(2, continuation);
        this.$requestTimeout = l;
        this.$request = httpRequestBuilder;
        this.$executionContext = f12Var;
    }

    @Override // p000.AbstractC2620on
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HttpTimeoutKt$applyRequestTimeout$killer$1(this.$requestTimeout, this.$request, this.$executionContext, continuation);
    }

    @Override // p000.ba1
    public final Object invoke(qa0 qa0Var, Continuation<? super Unit> continuation) {
        return ((HttpTimeoutKt$applyRequestTimeout$killer$1) create(qa0Var, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            AbstractC2425a.m6890b(obj);
            long jLongValue = this.$requestTimeout.longValue();
            this.label = 1;
            if (t93.m9976k(jLongValue, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC2425a.m6890b(obj);
        }
        HttpRequestTimeoutException httpRequestTimeoutException = new HttpRequestTimeoutException(this.$request);
        yc2 yc2Var = HttpTimeoutKt.LOGGER;
        HttpRequestBuilder httpRequestBuilder = this.$request;
        if (LoggerJvmKt.isTraceEnabled(yc2Var)) {
            yc2Var.mo4279h("Request timeout: " + httpRequestBuilder.getUrl());
        }
        f12 f12Var = this.$executionContext;
        String message = httpRequestTimeoutException.getMessage();
        message.getClass();
        f12Var.cancel(AbstractC3062yw.m11772a(message, httpRequestTimeoutException));
        return Unit.INSTANCE;
    }
}
