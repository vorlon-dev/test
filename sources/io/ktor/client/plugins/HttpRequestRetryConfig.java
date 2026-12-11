package io.ktor.client.plugins;

import io.ktor.client.plugins.HttpRequestRetryConfig;
import io.ktor.client.plugins.HttpRetryDelayContext;
import io.ktor.client.plugins.HttpRetryShouldRetryContext;
import io.ktor.client.request.HttpRequest;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.statement.HttpResponse;
import io.ktor.http.Headers;
import io.ktor.http.HttpHeaders;
import io.ktor.utils.p007io.KtorDsl;
import java.util.concurrent.CancellationException;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.C2996xd;
import p000.ba1;
import p000.da1;
import p000.gj1;
import p000.kh0;
import p000.nk3;
import p000.nz1;
import p000.pa4;
import p000.t93;
import p000.v74;
import p000.vz1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@KtorDsl
public final class HttpRequestRetryConfig {
    public ba1 delayMillis;
    private int maxRetries;
    public da1 shouldRetry;
    public da1 shouldRetryOnException;
    private ba1 delay = new C18311(null);
    private ba1 modifyRequest = new C2996xd(17);

    public HttpRequestRetryConfig() {
        retryOnExceptionOrServerErrors(3);
        exponentialDelay$default(this, 0.0d, 0L, 0L, 0L, false, 31, null);
    }

    public static /* synthetic */ void constantDelay$default(HttpRequestRetryConfig httpRequestRetryConfig, long j, long j2, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 1000;
        }
        if ((i & 2) != 0) {
            j2 = 1000;
        }
        if ((i & 4) != 0) {
            z = true;
        }
        httpRequestRetryConfig.constantDelay(j, j2, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long constantDelay$lambda$7(long j, HttpRequestRetryConfig httpRequestRetryConfig, long j2, HttpRetryDelayContext httpRetryDelayContext, int i) {
        httpRetryDelayContext.getClass();
        return j + httpRequestRetryConfig.randomMs(j2);
    }

    public static /* synthetic */ void delayMillis$default(HttpRequestRetryConfig httpRequestRetryConfig, boolean z, ba1 ba1Var, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        httpRequestRetryConfig.delayMillis(z, ba1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long delayMillis$lambda$6(boolean z, ba1 ba1Var, HttpRetryDelayContext httpRetryDelayContext, int i) {
        Headers headers;
        String str;
        Long lM10607U0;
        httpRetryDelayContext.getClass();
        if (!z) {
            return ((Number) ba1Var.invoke(httpRetryDelayContext, Integer.valueOf(i))).longValue();
        }
        HttpResponse response = httpRetryDelayContext.getResponse();
        Long lValueOf = (response == null || (headers = response.getHeaders()) == null || (str = headers.get(HttpHeaders.INSTANCE.getRetryAfter())) == null || (lM10607U0 = v74.m10607U0(str)) == null) ? null : Long.valueOf(lM10607U0.longValue() * 1000);
        return Math.max(((Number) ba1Var.invoke(httpRetryDelayContext, Integer.valueOf(i))).longValue(), lValueOf != null ? lValueOf.longValue() : 0L);
    }

    public static /* synthetic */ void exponentialDelay$default(HttpRequestRetryConfig httpRequestRetryConfig, double d, long j, long j2, long j3, boolean z, int i, Object obj) {
        httpRequestRetryConfig.exponentialDelay((i & 1) != 0 ? 2.0d : d, (i & 2) != 0 ? 1000L : j, (i & 4) != 0 ? 60000L : j2, (i & 8) == 0 ? j3 : 1000L, (i & 16) != 0 ? true : z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long exponentialDelay$lambda$8(double d, long j, long j2, HttpRequestRetryConfig httpRequestRetryConfig, long j3, HttpRetryDelayContext httpRetryDelayContext, int i) {
        httpRetryDelayContext.getClass();
        return Math.min((long) (Math.pow(d, i - 1) * j), j2) + httpRequestRetryConfig.randomMs(j3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit modifyRequest$lambda$0(HttpRetryModifyRequestContext httpRetryModifyRequestContext, HttpRequestBuilder httpRequestBuilder) {
        httpRetryModifyRequestContext.getClass();
        httpRequestBuilder.getClass();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean noRetry$lambda$1(HttpRetryShouldRetryContext httpRetryShouldRetryContext, HttpRequest httpRequest, HttpResponse httpResponse) {
        httpRetryShouldRetryContext.getClass();
        httpRequest.getClass();
        httpResponse.getClass();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean noRetry$lambda$2(HttpRetryShouldRetryContext httpRetryShouldRetryContext, HttpRequestBuilder httpRequestBuilder, Throwable th) {
        httpRetryShouldRetryContext.getClass();
        httpRequestBuilder.getClass();
        th.getClass();
        return false;
    }

    private final long randomMs(long j) {
        if (j == 0) {
            return 0L;
        }
        return nk3.f11212b.mo7517f(j);
    }

    public static /* synthetic */ void retryIf$default(HttpRequestRetryConfig httpRequestRetryConfig, int i, da1 da1Var, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = -1;
        }
        httpRequestRetryConfig.retryIf(i, da1Var);
    }

    public static /* synthetic */ void retryOnException$default(HttpRequestRetryConfig httpRequestRetryConfig, int i, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = -1;
        }
        if ((i2 & 2) != 0) {
            z = false;
        }
        httpRequestRetryConfig.retryOnException(i, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean retryOnException$lambda$3(boolean z, HttpRetryShouldRetryContext httpRetryShouldRetryContext, HttpRequestBuilder httpRequestBuilder, Throwable th) {
        httpRetryShouldRetryContext.getClass();
        httpRequestBuilder.getClass();
        th.getClass();
        if (HttpRequestRetryKt.isTimeoutException(th)) {
            return z;
        }
        return !(th instanceof CancellationException);
    }

    public static /* synthetic */ void retryOnExceptionIf$default(HttpRequestRetryConfig httpRequestRetryConfig, int i, da1 da1Var, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = -1;
        }
        httpRequestRetryConfig.retryOnExceptionIf(i, da1Var);
    }

    public static /* synthetic */ void retryOnExceptionOrServerErrors$default(HttpRequestRetryConfig httpRequestRetryConfig, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = -1;
        }
        httpRequestRetryConfig.retryOnExceptionOrServerErrors(i);
    }

    public static /* synthetic */ void retryOnServerErrors$default(HttpRequestRetryConfig httpRequestRetryConfig, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = -1;
        }
        httpRequestRetryConfig.retryOnServerErrors(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean retryOnServerErrors$lambda$5(HttpRetryShouldRetryContext httpRetryShouldRetryContext, HttpRequest httpRequest, HttpResponse httpResponse) {
        httpRetryShouldRetryContext.getClass();
        httpRequest.getClass();
        httpResponse.getClass();
        int value = httpResponse.getStatus().getValue();
        return 500 <= value && value < 600;
    }

    public final void constantDelay(final long j, final long j2, boolean z) {
        if (j <= 0) {
            C0522cg.m1953m("Check failed.");
        } else if (j2 >= 0) {
            delayMillis(z, new ba1() { // from class: hj1
                @Override // p000.ba1
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    return Long.valueOf(HttpRequestRetryConfig.constantDelay$lambda$7(j, this, j2, (HttpRetryDelayContext) obj, iIntValue));
                }
            });
        } else {
            C0522cg.m1953m("Check failed.");
        }
    }

    public final void delay(ba1 ba1Var) {
        ba1Var.getClass();
        this.delay = ba1Var;
    }

    public final void delayMillis(final boolean z, final ba1 ba1Var) {
        ba1Var.getClass();
        setDelayMillis$ktor_client_core(new ba1() { // from class: ij1
            @Override // p000.ba1
            public final Object invoke(Object obj, Object obj2) {
                int iIntValue = ((Integer) obj2).intValue();
                return Long.valueOf(HttpRequestRetryConfig.delayMillis$lambda$6(z, ba1Var, (HttpRetryDelayContext) obj, iIntValue));
            }
        });
    }

    public final void exponentialDelay(final double d, final long j, final long j2, final long j3, boolean z) {
        if (d <= 0.0d) {
            C0522cg.m1953m("Check failed.");
            return;
        }
        if (j <= 0) {
            C0522cg.m1953m("Check failed.");
            return;
        }
        if (j2 <= 0) {
            C0522cg.m1953m("Check failed.");
        } else if (j3 >= 0) {
            delayMillis(z, new ba1() { // from class: jj1
                @Override // p000.ba1
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    return Long.valueOf(HttpRequestRetryConfig.exponentialDelay$lambda$8(d, j, j2, this, j3, (HttpRetryDelayContext) obj, iIntValue));
                }
            });
        } else {
            C0522cg.m1953m("Check failed.");
        }
    }

    public final ba1 getDelay$ktor_client_core() {
        return this.delay;
    }

    public final ba1 getDelayMillis$ktor_client_core() {
        ba1 ba1Var = this.delayMillis;
        if (ba1Var != null) {
            return ba1Var;
        }
        nz1.m7896L("delayMillis");
        throw null;
    }

    public final int getMaxRetries() {
        return this.maxRetries;
    }

    public final ba1 getModifyRequest() {
        return this.modifyRequest;
    }

    public final da1 getRetryIf() {
        if (this.shouldRetry != null) {
            return getShouldRetry$ktor_client_core();
        }
        return null;
    }

    public final da1 getRetryOnExceptionIf() {
        if (this.shouldRetryOnException != null) {
            return getShouldRetryOnException$ktor_client_core();
        }
        return null;
    }

    public final da1 getShouldRetry$ktor_client_core() {
        da1 da1Var = this.shouldRetry;
        if (da1Var != null) {
            return da1Var;
        }
        nz1.m7896L("shouldRetry");
        throw null;
    }

    public final da1 getShouldRetryOnException$ktor_client_core() {
        da1 da1Var = this.shouldRetryOnException;
        if (da1Var != null) {
            return da1Var;
        }
        nz1.m7896L("shouldRetryOnException");
        throw null;
    }

    public final void modifyRequest(ba1 ba1Var) {
        ba1Var.getClass();
        this.modifyRequest = ba1Var;
    }

    public final void noRetry() {
        this.maxRetries = 0;
        setShouldRetry$ktor_client_core(new gj1(0));
        setShouldRetryOnException$ktor_client_core(new gj1(1));
    }

    public final void retryIf(int i, da1 da1Var) {
        da1Var.getClass();
        if (i != -1) {
            this.maxRetries = i;
        }
        setShouldRetry$ktor_client_core(da1Var);
    }

    public final void retryOnException(int i, final boolean z) {
        retryOnExceptionIf(i, new da1() { // from class: fj1
            @Override // p000.da1
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return Boolean.valueOf(HttpRequestRetryConfig.retryOnException$lambda$3(z, (HttpRetryShouldRetryContext) obj, (HttpRequestBuilder) obj2, (Throwable) obj3));
            }
        });
    }

    public final void retryOnExceptionIf(int i, da1 da1Var) {
        da1Var.getClass();
        if (i != -1) {
            this.maxRetries = i;
        }
        setShouldRetryOnException$ktor_client_core(da1Var);
    }

    public final void retryOnExceptionOrServerErrors(int i) {
        retryOnServerErrors(i);
        retryOnException$default(this, i, false, 2, null);
    }

    public final void retryOnServerErrors(int i) {
        retryIf(i, new gj1(2));
    }

    public final void setDelay$ktor_client_core(ba1 ba1Var) {
        ba1Var.getClass();
        this.delay = ba1Var;
    }

    public final void setDelayMillis$ktor_client_core(ba1 ba1Var) {
        ba1Var.getClass();
        this.delayMillis = ba1Var;
    }

    public final void setMaxRetries(int i) {
        this.maxRetries = i;
    }

    public final void setShouldRetry$ktor_client_core(da1 da1Var) {
        da1Var.getClass();
        this.shouldRetry = da1Var;
    }

    public final void setShouldRetryOnException$ktor_client_core(da1 da1Var) {
        da1Var.getClass();
        this.shouldRetryOnException = da1Var;
    }

    /* JADX INFO: renamed from: io.ktor.client.plugins.HttpRequestRetryConfig$delay$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.client.plugins.HttpRequestRetryConfig$delay$1", m6770f = "HttpRequestRetry.kt", m6771l = {42}, m6772m = "invokeSuspend")
    public static final class C18311 extends pa4 implements ba1 {
        /* synthetic */ long J$0;
        int label;

        public C18311(Continuation<? super C18311> continuation) {
            super(2, continuation);
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C18311 c18311 = new C18311(continuation);
            c18311.J$0 = ((Number) obj).longValue();
            return c18311;
        }

        public final Object invoke(long j, Continuation<? super Unit> continuation) {
            return ((C18311) create(Long.valueOf(j), continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                AbstractC2425a.m6890b(obj);
                long j = this.J$0;
                this.label = 1;
                if (t93.m9976k(j, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC2425a.m6890b(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // p000.ba1
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return invoke(((Number) obj).longValue(), (Continuation<? super Unit>) obj2);
        }
    }
}
