package io.ktor.client.plugins.cache;

import androidx.media3.exoplayer.rtsp.SessionDescription;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.statement.HttpResponse;
import io.ktor.http.DateUtilsKt;
import io.ktor.http.HeaderValue;
import io.ktor.http.Headers;
import io.ktor.http.HeadersBuilder;
import io.ktor.http.HttpHeaderValueParserKt;
import io.ktor.http.HttpHeaders;
import io.ktor.http.HttpMessagePropertiesKt;
import io.ktor.util.date.DateJvmKt;
import io.ktor.util.date.DateKt;
import io.ktor.util.date.GMTDate;
import io.ktor.utils.p007io.ByteReadChannel;
import io.ktor.utils.p007io.ByteReadChannelOperationsKt;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.AbstractC2425a;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.cb1;
import p000.g36;
import p000.h10;
import p000.i44;
import p000.kh0;
import p000.l91;
import p000.nr0;
import p000.o74;
import p000.v74;
import p000.vz1;
import p000.z80;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class HttpCacheEntryKt {

    /* JADX INFO: renamed from: io.ktor.client.plugins.cache.HttpCacheEntryKt$HttpCacheEntry$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.client.plugins.cache.HttpCacheEntryKt", m6770f = "HttpCacheEntry.kt", m6771l = {18}, m6772m = "HttpCacheEntry")
    public static final class C18481 extends z80 {
        Object L$0;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C18481(Continuation<? super C18481> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HttpCacheEntryKt.HttpCacheEntry(false, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object HttpCacheEntry(boolean z, HttpResponse httpResponse, Continuation<? super HttpCacheEntry> continuation) throws Throwable {
        C18481 c18481;
        if (continuation instanceof C18481) {
            c18481 = (C18481) continuation;
            int i = c18481.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c18481.label = i - Integer.MIN_VALUE;
            } else {
                c18481 = new C18481(continuation);
            }
        } else {
            c18481 = new C18481(continuation);
        }
        Object remaining = c18481.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c18481.label;
        if (i2 == 0) {
            AbstractC2425a.m6890b(remaining);
            ByteReadChannel rawContent = httpResponse.getRawContent();
            c18481.L$0 = httpResponse;
            c18481.Z$0 = z;
            c18481.label = 1;
            remaining = ByteReadChannelOperationsKt.readRemaining(rawContent, c18481);
            if (remaining == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = c18481.Z$0;
            httpResponse = (HttpResponse) c18481.L$0;
            AbstractC2425a.m6890b(remaining);
        }
        return new HttpCacheEntry(cacheExpires$default(httpResponse, z, null, 2, null), varyKeys(httpResponse), httpResponse, g36.m4028n((i44) remaining));
    }

    public static final GMTDate cacheExpires(HttpResponse httpResponse, boolean z, l91 l91Var) {
        String str;
        Long lM10607U0;
        Object next;
        String value;
        String str2;
        String value2;
        httpResponse.getClass();
        l91Var.getClass();
        List<HeaderValue> listCacheControl = HttpMessagePropertiesKt.cacheControl(httpResponse);
        if (z && (listCacheControl == null || !listCacheControl.isEmpty())) {
            Iterator<T> it = listCacheControl.iterator();
            do {
                if (!it.hasNext()) {
                    str = io.ktor.client.utils.CacheControl.MAX_AGE;
                    break;
                }
                value2 = ((HeaderValue) it.next()).getValue();
                str = io.ktor.client.utils.CacheControl.S_MAX_AGE;
            } while (!v74.m10604R0(value2, io.ktor.client.utils.CacheControl.S_MAX_AGE, false));
        } else {
            str = io.ktor.client.utils.CacheControl.MAX_AGE;
            break;
        }
        Iterator<T> it2 = listCacheControl.iterator();
        do {
            lM10607U0 = null;
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!v74.m10604R0(((HeaderValue) next).getValue(), str, false));
        HeaderValue headerValue = (HeaderValue) next;
        if (headerValue != null && (value = headerValue.getValue()) != null && (str2 = (String) h10.m4364F0(1, o74.m8001v1(value, new String[]{"="}, 0, 6))) != null) {
            lM10607U0 = v74.m10607U0(str2);
        }
        if (lM10607U0 != null) {
            return DateKt.plus(httpResponse.getRequestTime(), lM10607U0.longValue() * 1000);
        }
        String str3 = httpResponse.getHeaders().get(HttpHeaders.INSTANCE.getExpires());
        if (str3 == null) {
            return (GMTDate) l91Var.invoke();
        }
        if (str3.equals(SessionDescription.SUPPORTED_SDP_VERSION) || o74.m7986g1(str3)) {
            return (GMTDate) l91Var.invoke();
        }
        try {
            return DateUtilsKt.fromHttpToGmtDate(str3);
        } catch (Throwable unused) {
            return (GMTDate) l91Var.invoke();
        }
    }

    public static /* synthetic */ GMTDate cacheExpires$default(HttpResponse httpResponse, boolean z, l91 l91Var, int i, Object obj) {
        if ((i & 2) != 0) {
            l91Var = new cb1(10);
        }
        return cacheExpires(httpResponse, z, l91Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GMTDate cacheExpires$lambda$0() {
        return DateJvmKt.GMTDate$default(null, 1, null);
    }

    public static final ValidateStatus shouldValidate(GMTDate gMTDate, Headers headers, HttpRequestBuilder httpRequestBuilder) {
        int iIntValue;
        Object next;
        Integer numValueOf;
        String value;
        Integer numM10606T0;
        String value2;
        String str;
        gMTDate.getClass();
        headers.getClass();
        httpRequestBuilder.getClass();
        HeadersBuilder headers2 = httpRequestBuilder.getHeaders();
        HttpHeaders httpHeaders = HttpHeaders.INSTANCE;
        List<String> all = headers.getAll(httpHeaders.getCacheControl());
        Object obj = null;
        List<HeaderValue> headerValue = HttpHeaderValueParserKt.parseHeaderValue(all != null ? h10.m4367I0(all, ",", null, null, null, 62) : null);
        List<String> all2 = headers2.getAll(httpHeaders.getCacheControl());
        List<HeaderValue> headerValue2 = HttpHeaderValueParserKt.parseHeaderValue(all2 != null ? h10.m4367I0(all2, ",", null, null, null, 62) : null);
        if (headerValue2.contains(CacheControl.INSTANCE.getNO_CACHE$ktor_client_core())) {
            HttpCacheKt.getLOGGER().mo4279h("\"no-cache\" is set for " + httpRequestBuilder.getUrl() + ", should validate cached response");
            return ValidateStatus.ShouldValidate;
        }
        Iterator<T> it = headerValue2.iterator();
        do {
            iIntValue = 0;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!v74.m10604R0(((HeaderValue) next).getValue(), "max-age=", false));
        HeaderValue headerValue3 = (HeaderValue) next;
        if (headerValue3 == null || (value2 = headerValue3.getValue()) == null || (str = (String) o74.m8001v1(value2, new String[]{"="}, 0, 6).get(1)) == null) {
            numValueOf = null;
        } else {
            Integer numM10606T1 = v74.m10606T0(str);
            numValueOf = Integer.valueOf(numM10606T1 != null ? numM10606T1.intValue() : 0);
        }
        if (numValueOf != null && numValueOf.intValue() == 0) {
            HttpCacheKt.getLOGGER().mo4279h("\"max-age\" is not set for " + httpRequestBuilder.getUrl() + ", should validate cached response");
            return ValidateStatus.ShouldValidate;
        }
        CacheControl cacheControl = CacheControl.INSTANCE;
        if (headerValue.contains(cacheControl.getNO_CACHE$ktor_client_core())) {
            HttpCacheKt.getLOGGER().mo4279h("\"no-cache\" is set for " + httpRequestBuilder.getUrl() + ", should validate cached response");
            return ValidateStatus.ShouldValidate;
        }
        long timestamp = gMTDate.getTimestamp() - DateJvmKt.getTimeMillis();
        if (timestamp > 0) {
            HttpCacheKt.getLOGGER().mo4279h("Cached response is valid for " + httpRequestBuilder.getUrl() + ", should not validate");
            return ValidateStatus.ShouldNotValidate;
        }
        if (headerValue.contains(cacheControl.getMUST_REVALIDATE$ktor_client_core())) {
            HttpCacheKt.getLOGGER().mo4279h("\"must-revalidate\" is set for " + httpRequestBuilder.getUrl() + ", should validate cached response");
            return ValidateStatus.ShouldValidate;
        }
        for (Object obj2 : headerValue2) {
            if (v74.m10604R0(((HeaderValue) obj2).getValue(), "max-stale=", false)) {
                obj = obj2;
                break;
            }
        }
        HeaderValue headerValue4 = (HeaderValue) obj;
        if (headerValue4 != null && (value = headerValue4.getValue()) != null && (numM10606T0 = v74.m10606T0(value.substring(10))) != null) {
            iIntValue = numM10606T0.intValue();
        }
        if ((((long) iIntValue) * 1000) + timestamp > 0) {
            HttpCacheKt.getLOGGER().mo4279h("Cached response is stale for " + httpRequestBuilder.getUrl() + " but less than max-stale, should warn");
            return ValidateStatus.ShouldWarn;
        }
        HttpCacheKt.getLOGGER().mo4279h("Cached response is stale for " + httpRequestBuilder.getUrl() + ", should validate cached response");
        return ValidateStatus.ShouldValidate;
    }

    public static final Map<String, String> varyKeys(HttpResponse httpResponse) {
        httpResponse.getClass();
        List<String> listVary = HttpMessagePropertiesKt.vary(httpResponse);
        if (listVary == null) {
            return nr0.f11321a;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Headers headers = httpResponse.getCall().getRequest().getHeaders();
        for (String str : listVary) {
            String str2 = headers.get(str);
            if (str2 == null) {
                str2 = "";
            }
            linkedHashMap.put(str, str2);
        }
        return linkedHashMap;
    }
}
