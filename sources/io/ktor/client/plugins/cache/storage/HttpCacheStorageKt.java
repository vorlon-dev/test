package io.ktor.client.plugins.cache.storage;

import androidx.media3.extractor.p003ts.TsExtractor;
import io.ktor.client.HttpClient;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.call.SavedHttpCall;
import io.ktor.client.plugins.cache.HttpCacheEntry;
import io.ktor.client.plugins.cache.HttpCacheEntryKt;
import io.ktor.client.request.HttpRequest;
import io.ktor.client.statement.HttpResponse;
import io.ktor.http.Headers;
import io.ktor.http.HttpProtocolVersion;
import io.ktor.http.HttpStatusCode;
import io.ktor.http.Url;
import io.ktor.util.date.GMTDate;
import io.ktor.utils.p007io.ByteReadChannel;
import io.ktor.utils.p007io.ByteReadChannelOperationsKt;
import io.ktor.utils.p007io.InternalAPI;
import io.ktor.utils.p007io.core.StringsKt;
import java.util.Map;
import kotlin.AbstractC2425a;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.fa0;
import p000.i44;
import p000.kh0;
import p000.vz1;
import p000.z80;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class HttpCacheStorageKt {

    /* JADX INFO: renamed from: io.ktor.client.plugins.cache.storage.HttpCacheStorageKt$store$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.client.plugins.cache.storage.HttpCacheStorageKt", m6770f = "HttpCacheStorage.kt", m6771l = {TsExtractor.TS_SYNC_BYTE}, m6772m = "store")
    public static final class C18611 extends z80 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C18611(Continuation<? super C18611> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HttpCacheStorageKt.store((HttpCacheStorage) null, (Url) null, (HttpResponse) null, false, (Continuation<? super HttpCacheEntry>) this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.plugins.cache.storage.HttpCacheStorageKt$store$3 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.client.plugins.cache.storage.HttpCacheStorageKt", m6770f = "HttpCacheStorage.kt", m6771l = {147, 159}, m6772m = "store")
    public static final class C18623 extends z80 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C18623(Continuation<? super C18623> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HttpCacheStorageKt.store((CacheStorage) null, (HttpResponse) null, (Map<String, String>) null, false, (Continuation<? super CachedResponseData>) this);
        }
    }

    public static final HttpResponse createResponse(final CachedResponseData cachedResponseData, HttpClient httpClient, HttpRequest httpRequest, final fa0 fa0Var) {
        cachedResponseData.getClass();
        httpClient.getClass();
        httpRequest.getClass();
        fa0Var.getClass();
        return new SavedHttpCall(httpClient, httpRequest, new HttpResponse(cachedResponseData, fa0Var) { // from class: io.ktor.client.plugins.cache.storage.HttpCacheStorageKt$createResponse$response$1
            private final fa0 coroutineContext;
            private final Headers headers;
            private final GMTDate requestTime;
            private final GMTDate responseTime;
            private final HttpStatusCode status;
            private final HttpProtocolVersion version;

            {
                this.status = cachedResponseData.getStatusCode();
                this.version = cachedResponseData.getVersion();
                this.requestTime = cachedResponseData.getRequestTime();
                this.responseTime = cachedResponseData.getResponseTime();
                this.headers = cachedResponseData.getHeaders();
                this.coroutineContext = fa0Var;
            }

            @Override // io.ktor.client.statement.HttpResponse
            public HttpClientCall getCall() {
                throw new IllegalStateException("This is a fake response");
            }

            @Override // io.ktor.client.statement.HttpResponse, p000.qa0
            public fa0 getCoroutineContext() {
                return this.coroutineContext;
            }

            @Override // io.ktor.http.HttpMessage
            public Headers getHeaders() {
                return this.headers;
            }

            @Override // io.ktor.client.statement.HttpResponse
            public ByteReadChannel getRawContent() {
                throw new IllegalStateException("This is a fake response");
            }

            @Override // io.ktor.client.statement.HttpResponse
            public GMTDate getRequestTime() {
                return this.requestTime;
            }

            @Override // io.ktor.client.statement.HttpResponse
            public GMTDate getResponseTime() {
                return this.responseTime;
            }

            @Override // io.ktor.client.statement.HttpResponse
            public HttpStatusCode getStatus() {
                return this.status;
            }

            @Override // io.ktor.client.statement.HttpResponse
            public HttpProtocolVersion getVersion() {
                return this.version;
            }

            @InternalAPI
            public static /* synthetic */ void getRawContent$annotations() {
            }
        }, cachedResponseData.getBody()).getResponse();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public static final Object store(CacheStorage cacheStorage, HttpResponse httpResponse, Map<String, String> map, boolean z, Continuation<? super CachedResponseData> continuation) throws Throwable {
        C18623 c18623;
        CacheStorage cacheStorage2;
        HttpResponse httpResponse2;
        Url url;
        Map<String, String> map2;
        boolean z2;
        if (continuation instanceof C18623) {
            c18623 = (C18623) continuation;
            int i = c18623.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c18623.label = i - Integer.MIN_VALUE;
            } else {
                c18623 = new C18623(continuation);
            }
        } else {
            c18623 = new C18623(continuation);
        }
        Object obj = c18623.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c18623.label;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            Url url2 = httpResponse.getCall().getRequest().getUrl();
            ByteReadChannel rawContent = httpResponse.getRawContent();
            cacheStorage2 = cacheStorage;
            c18623.L$0 = cacheStorage2;
            httpResponse2 = httpResponse;
            c18623.L$1 = httpResponse2;
            c18623.L$2 = map;
            c18623.L$3 = url2;
            c18623.Z$0 = z;
            c18623.label = 1;
            Object remaining = ByteReadChannelOperationsKt.readRemaining(rawContent, c18623);
            if (remaining != coroutine_suspended) {
                url = url2;
                obj = remaining;
                map2 = map;
                z2 = z;
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            CachedResponseData cachedResponseData = (CachedResponseData) c18623.L$0;
            AbstractC2425a.m6890b(obj);
            return cachedResponseData;
        }
        z2 = c18623.Z$0;
        url = (Url) c18623.L$3;
        Map<String, String> map3 = (Map) c18623.L$2;
        httpResponse2 = (HttpResponse) c18623.L$1;
        CacheStorage cacheStorage3 = (CacheStorage) c18623.L$0;
        AbstractC2425a.m6890b(obj);
        map2 = map3;
        cacheStorage2 = cacheStorage3;
        byte[] bytes = StringsKt.readBytes((i44) obj);
        CachedResponseData cachedResponseData2 = new CachedResponseData(httpResponse2.getCall().getRequest().getUrl(), httpResponse2.getStatus(), httpResponse2.getRequestTime(), httpResponse2.getResponseTime(), httpResponse2.getVersion(), HttpCacheEntryKt.cacheExpires$default(httpResponse2, z2, null, 2, null), httpResponse2.getHeaders(), map2, bytes);
        c18623.L$0 = cachedResponseData2;
        c18623.L$1 = null;
        c18623.L$2 = null;
        c18623.L$3 = null;
        c18623.label = 2;
        return cacheStorage2.store(url, cachedResponseData2, c18623) == coroutine_suspended ? coroutine_suspended : cachedResponseData2;
    }

    public static /* synthetic */ Object store$default(CacheStorage cacheStorage, HttpResponse httpResponse, Map map, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return store(cacheStorage, httpResponse, (Map<String, String>) map, z, (Continuation<? super CachedResponseData>) continuation);
    }

    public static final Object store(CacheStorage cacheStorage, HttpResponse httpResponse, Continuation<? super CachedResponseData> continuation) {
        return store$default(cacheStorage, httpResponse, HttpCacheEntryKt.varyKeys(httpResponse), false, continuation, 4, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object store(HttpCacheStorage httpCacheStorage, Url url, HttpResponse httpResponse, boolean z, Continuation<? super HttpCacheEntry> continuation) throws Throwable {
        C18611 c18611;
        if (continuation instanceof C18611) {
            c18611 = (C18611) continuation;
            int i = c18611.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c18611.label = i - Integer.MIN_VALUE;
            } else {
                c18611 = new C18611(continuation);
            }
        } else {
            c18611 = new C18611(continuation);
        }
        Object objHttpCacheEntry = c18611.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c18611.label;
        if (i2 == 0) {
            AbstractC2425a.m6890b(objHttpCacheEntry);
            c18611.L$0 = httpCacheStorage;
            c18611.L$1 = url;
            c18611.label = 1;
            objHttpCacheEntry = HttpCacheEntryKt.HttpCacheEntry(z, httpResponse, c18611);
            if (objHttpCacheEntry == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            url = (Url) c18611.L$1;
            httpCacheStorage = (HttpCacheStorage) c18611.L$0;
            AbstractC2425a.m6890b(objHttpCacheEntry);
        }
        HttpCacheEntry httpCacheEntry = (HttpCacheEntry) objHttpCacheEntry;
        httpCacheStorage.store(url, httpCacheEntry);
        return httpCacheEntry;
    }
}
