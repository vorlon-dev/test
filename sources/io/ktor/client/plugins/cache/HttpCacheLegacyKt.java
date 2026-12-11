package io.ktor.client.plugins.cache;

import androidx.media3.extractor.p003ts.TsExtractor;
import io.ktor.client.HttpClient;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.plugins.cache.storage.HttpCacheStorage;
import io.ktor.client.plugins.cache.storage.HttpCacheStorageKt;
import io.ktor.client.request.HttpRequest;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.HttpRequestData;
import io.ktor.client.request.HttpResponseData;
import io.ktor.client.request.UtilsKt;
import io.ktor.client.statement.HttpResponse;
import io.ktor.http.HeaderValue;
import io.ktor.http.Headers;
import io.ktor.http.HeadersBuilder;
import io.ktor.http.HttpHeaderValueParserKt;
import io.ktor.http.HttpHeaders;
import io.ktor.http.HttpMessagePropertiesKt;
import io.ktor.http.HttpStatusCode;
import io.ktor.http.URLUtilsKt;
import io.ktor.http.Url;
import io.ktor.http.content.OutgoingContent;
import io.ktor.util.date.GMTDate;
import io.ktor.util.pipeline.PipelineContext;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.h10;
import p000.i15;
import p000.kh0;
import p000.n91;
import p000.nz1;
import p000.vz1;
import p000.yk3;
import p000.z80;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class HttpCacheLegacyKt {

    /* JADX INFO: renamed from: io.ktor.client.plugins.cache.HttpCacheLegacyKt$cacheResponse$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.client.plugins.cache.HttpCacheLegacyKt", m6770f = "HttpCacheLegacy.kt", m6771l = {109}, m6772m = "cacheResponse")
    public static final class C18491 extends z80 {
        int label;
        /* synthetic */ Object result;

        public C18491(Continuation<? super C18491> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HttpCacheLegacyKt.cacheResponse(null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.plugins.cache.HttpCacheLegacyKt$interceptReceiveLegacy$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.client.plugins.cache.HttpCacheLegacyKt", m6770f = "HttpCacheLegacy.kt", m6771l = {61, 62, TsExtractor.TS_SYNC_BYTE}, m6772m = "interceptReceiveLegacy")
    public static final class C18501 extends z80 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C18501(Continuation<? super C18501> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HttpCacheLegacyKt.interceptReceiveLegacy(null, null, null, null, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object cacheResponse(HttpCache httpCache, HttpResponse httpResponse, Continuation<? super HttpResponse> continuation) throws Throwable {
        C18491 c18491;
        if (continuation instanceof C18491) {
            c18491 = (C18491) continuation;
            int i = c18491.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c18491.label = i - Integer.MIN_VALUE;
            } else {
                c18491 = new C18491(continuation);
            }
        } else {
            c18491 = new C18491(continuation);
        }
        Object objStore = c18491.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c18491.label;
        if (i2 == 0) {
            AbstractC2425a.m6890b(objStore);
            HttpRequest request = httpResponse.getCall().getRequest();
            List<HeaderValue> listCacheControl = HttpMessagePropertiesKt.cacheControl(httpResponse);
            List<HeaderValue> listCacheControl2 = HttpMessagePropertiesKt.cacheControl(request);
            CacheControl cacheControl = CacheControl.INSTANCE;
            HttpCacheStorage privateStorage$ktor_client_core = listCacheControl.contains(cacheControl.getPRIVATE$ktor_client_core()) ? httpCache.getPrivateStorage$ktor_client_core() : httpCache.getPublicStorage$ktor_client_core();
            if (listCacheControl.contains(cacheControl.getNO_STORE$ktor_client_core()) || listCacheControl2.contains(cacheControl.getNO_STORE$ktor_client_core())) {
                return httpResponse;
            }
            Url url = request.getUrl();
            boolean zIsSharedClient$ktor_client_core = httpCache.isSharedClient$ktor_client_core();
            c18491.label = 1;
            objStore = HttpCacheStorageKt.store(privateStorage$ktor_client_core, url, httpResponse, zIsSharedClient$ktor_client_core, c18491);
            if (objStore == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC2425a.m6890b(objStore);
        }
        return ((HttpCacheEntry) objStore).produceResponse$ktor_client_core();
    }

    private static final HttpResponse findAndRefresh(HttpCache httpCache, HttpRequest httpRequest, HttpResponse httpResponse) {
        Url url = httpResponse.getCall().getRequest().getUrl();
        HttpCacheStorage privateStorage$ktor_client_core = HttpMessagePropertiesKt.cacheControl(httpResponse).contains(CacheControl.INSTANCE.getPRIVATE$ktor_client_core()) ? httpCache.getPrivateStorage$ktor_client_core() : httpCache.getPublicStorage$ktor_client_core();
        Map<String, String> mapVaryKeys = HttpCacheEntryKt.varyKeys(httpResponse);
        HttpCacheEntry httpCacheEntryFindResponse = findResponse(httpCache, privateStorage$ktor_client_core, mapVaryKeys, url, httpRequest);
        if (httpCacheEntryFindResponse == null) {
            return null;
        }
        if (mapVaryKeys.isEmpty()) {
            mapVaryKeys = httpCacheEntryFindResponse.getVaryKeys();
        }
        privateStorage$ktor_client_core.store(url, new HttpCacheEntry(HttpCacheEntryKt.cacheExpires$default(httpResponse, httpCache.isSharedClient$ktor_client_core(), null, 2, null), mapVaryKeys, httpCacheEntryFindResponse.getResponse(), httpCacheEntryFindResponse.getBody()));
        return httpCacheEntryFindResponse.produceResponse$ktor_client_core();
    }

    private static final HttpCacheEntry findResponse(HttpCache httpCache, HttpRequestBuilder httpRequestBuilder, OutgoingContent outgoingContent) {
        Url Url = URLUtilsKt.Url(httpRequestBuilder.getUrl());
        n91 n91VarMergedHeadersLookup = HttpCacheKt.mergedHeadersLookup(outgoingContent, new HttpCacheLegacyKt$findResponse$lookup$1(httpRequestBuilder.getHeaders()), new HttpCacheLegacyKt$findResponse$lookup$2(httpRequestBuilder.getHeaders()));
        for (HttpCacheEntry httpCacheEntry : i15.m4784p(httpCache.getPrivateStorage$ktor_client_core().findByUrl(Url), httpCache.getPublicStorage$ktor_client_core().findByUrl(Url))) {
            Map<String, String> varyKeys = httpCacheEntry.getVaryKeys();
            if (!varyKeys.isEmpty() && !varyKeys.isEmpty()) {
                for (Map.Entry<String, String> entry : varyKeys.entrySet()) {
                    String key = entry.getKey();
                    if (!nz1.m7903b(n91VarMergedHeadersLookup.invoke(key), entry.getValue())) {
                    }
                }
            }
            return httpCacheEntry;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0064, code lost:
    
        if (r7.proceedWith((io.ktor.client.statement.HttpResponse) r11, r0) == r1) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x009b, code lost:
    
        if (r7.proceedWith(r9, r0) == r1) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object interceptReceiveLegacy(io.ktor.util.pipeline.PipelineContext<io.ktor.client.statement.HttpResponse, kotlin.Unit> r7, io.ktor.client.statement.HttpResponse r8, io.ktor.client.plugins.cache.HttpCache r9, io.ktor.client.HttpClient r10, kotlin.coroutines.Continuation<? super kotlin.Unit> r11) throws java.lang.Throwable {
        /*
            boolean r0 = r11 instanceof io.ktor.client.plugins.cache.HttpCacheLegacyKt.C18501
            if (r0 == 0) goto L13
            r0 = r11
            io.ktor.client.plugins.cache.HttpCacheLegacyKt$interceptReceiveLegacy$1 r0 = (io.ktor.client.plugins.cache.HttpCacheLegacyKt.C18501) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.ktor.client.plugins.cache.HttpCacheLegacyKt$interceptReceiveLegacy$1 r0 = new io.ktor.client.plugins.cache.HttpCacheLegacyKt$interceptReceiveLegacy$1
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.result
            java.lang.Object r1 = p000.vz1.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 3
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L42
            if (r2 == r6) goto L3a
            if (r2 == r5) goto L36
            if (r2 != r4) goto L30
            kotlin.AbstractC2425a.m6890b(r11)
            goto L9e
        L30:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            p000.C0522cg.m1953m(r7)
            return r3
        L36:
            kotlin.AbstractC2425a.m6890b(r11)
            goto L67
        L3a:
            java.lang.Object r7 = r0.L$0
            io.ktor.util.pipeline.PipelineContext r7 = (io.ktor.util.pipeline.PipelineContext) r7
            kotlin.AbstractC2425a.m6890b(r11)
            goto L5a
        L42:
            kotlin.AbstractC2425a.m6890b(r11)
            io.ktor.http.HttpStatusCode r11 = r8.getStatus()
            boolean r11 = io.ktor.http.HttpStatusCodeKt.isSuccess(r11)
            if (r11 == 0) goto L6a
            r0.L$0 = r7
            r0.label = r6
            java.lang.Object r11 = cacheResponse(r9, r8, r0)
            if (r11 != r1) goto L5a
            goto L9d
        L5a:
            io.ktor.client.statement.HttpResponse r11 = (io.ktor.client.statement.HttpResponse) r11
            r0.L$0 = r3
            r0.label = r5
            java.lang.Object r7 = r7.proceedWith(r11, r0)
            if (r7 != r1) goto L67
            goto L9d
        L67:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        L6a:
            io.ktor.http.HttpStatusCode r11 = r8.getStatus()
            io.ktor.http.HttpStatusCode$Companion r2 = io.ktor.http.HttpStatusCode.Companion
            io.ktor.http.HttpStatusCode r2 = r2.getNotModified()
            boolean r11 = p000.nz1.m7903b(r11, r2)
            if (r11 == 0) goto Lb3
            io.ktor.client.call.HttpClientCall r11 = r8.getCall()
            io.ktor.client.request.HttpRequest r11 = r11.getRequest()
            io.ktor.client.statement.HttpResponse r9 = findAndRefresh(r9, r11, r8)
            if (r9 == 0) goto La1
            io.ktor.events.Events r8 = r10.getMonitor()
            io.ktor.client.plugins.cache.HttpCache$Companion r10 = io.ktor.client.plugins.cache.HttpCache.Companion
            io.ktor.events.EventDefinition r10 = r10.getHttpResponseFromCache()
            r8.raise(r10, r9)
            r0.label = r4
            java.lang.Object r7 = r7.proceedWith(r9, r0)
            if (r7 != r1) goto L9e
        L9d:
            return r1
        L9e:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        La1:
            io.ktor.client.plugins.cache.InvalidCacheStateException r7 = new io.ktor.client.plugins.cache.InvalidCacheStateException
            io.ktor.client.call.HttpClientCall r8 = r8.getCall()
            io.ktor.client.request.HttpRequest r8 = r8.getRequest()
            io.ktor.http.Url r8 = r8.getUrl()
            r7.<init>(r8)
            throw r7
        Lb3:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.cache.HttpCacheLegacyKt.interceptReceiveLegacy(io.ktor.util.pipeline.PipelineContext, io.ktor.client.statement.HttpResponse, io.ktor.client.plugins.cache.HttpCache, io.ktor.client.HttpClient, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final Object interceptSendLegacy(PipelineContext<Object, HttpRequestBuilder> pipelineContext, HttpCache httpCache, OutgoingContent outgoingContent, HttpClient httpClient, Continuation<? super Unit> continuation) {
        Object objProceedWithMissingCache$ktor_client_core;
        HttpCacheEntry httpCacheEntryFindResponse = findResponse(httpCache, pipelineContext.getContext(), outgoingContent);
        if (httpCacheEntryFindResponse == null) {
            return (HttpHeaderValueParserKt.parseHeaderValue(pipelineContext.getContext().getHeaders().get(HttpHeaders.INSTANCE.getCacheControl())).contains(CacheControl.INSTANCE.getONLY_IF_CACHED$ktor_client_core()) && (objProceedWithMissingCache$ktor_client_core = HttpCache.Companion.proceedWithMissingCache$ktor_client_core(pipelineContext, httpClient, continuation)) == vz1.getCOROUTINE_SUSPENDED()) ? objProceedWithMissingCache$ktor_client_core : Unit.INSTANCE;
        }
        HttpClientCall call = httpCacheEntryFindResponse.produceResponse$ktor_client_core().getCall();
        ValidateStatus validateStatusShouldValidate = HttpCacheEntryKt.shouldValidate(httpCacheEntryFindResponse.getExpires(), httpCacheEntryFindResponse.getResponse().getHeaders(), pipelineContext.getContext());
        if (validateStatusShouldValidate == ValidateStatus.ShouldNotValidate) {
            Object objProceedWithCache$ktor_client_core = HttpCache.Companion.proceedWithCache$ktor_client_core(pipelineContext, httpClient, call, continuation);
            return objProceedWithCache$ktor_client_core == vz1.getCOROUTINE_SUSPENDED() ? objProceedWithCache$ktor_client_core : Unit.INSTANCE;
        }
        if (validateStatusShouldValidate == ValidateStatus.ShouldWarn) {
            Object objProceedWithWarning = proceedWithWarning(pipelineContext, call, httpClient, continuation);
            return objProceedWithWarning == vz1.getCOROUTINE_SUSPENDED() ? objProceedWithWarning : Unit.INSTANCE;
        }
        Headers responseHeaders$ktor_client_core = httpCacheEntryFindResponse.getResponseHeaders$ktor_client_core();
        HttpHeaders httpHeaders = HttpHeaders.INSTANCE;
        String str = responseHeaders$ktor_client_core.get(httpHeaders.getETag());
        if (str != null) {
            UtilsKt.header(pipelineContext.getContext(), httpHeaders.getIfNoneMatch(), str);
        }
        String str2 = httpCacheEntryFindResponse.getResponseHeaders$ktor_client_core().get(httpHeaders.getLastModified());
        if (str2 != null) {
            UtilsKt.header(pipelineContext.getContext(), httpHeaders.getIfModifiedSince(), str2);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object proceedWithWarning(PipelineContext<Object, HttpRequestBuilder> pipelineContext, HttpClientCall httpClientCall, HttpClient httpClient, Continuation<? super Unit> continuation) {
        HttpRequestData httpRequestDataBuild = pipelineContext.getContext().build();
        HttpStatusCode status = httpClientCall.getResponse().getStatus();
        GMTDate requestTime = httpClientCall.getResponse().getRequestTime();
        Headers.Companion companion = Headers.Companion;
        HeadersBuilder headersBuilder = new HeadersBuilder(0, 1, null);
        headersBuilder.appendAll(httpClientCall.getResponse().getHeaders());
        headersBuilder.append(HttpHeaders.INSTANCE.getWarning(), "110");
        Unit unit = Unit.INSTANCE;
        HttpClientCall httpClientCall2 = new HttpClientCall(httpClient, httpRequestDataBuild, new HttpResponseData(status, requestTime, headersBuilder.build(), httpClientCall.getResponse().getVersion(), httpClientCall.getResponse().getRawContent(), httpClientCall.getResponse().getCoroutineContext()));
        pipelineContext.finish();
        httpClient.getMonitor().raise(HttpCache.Companion.getHttpResponseFromCache(), httpClientCall2.getResponse());
        Object objProceedWith = pipelineContext.proceedWith(httpClientCall2, continuation);
        return objProceedWith == vz1.getCOROUTINE_SUSPENDED() ? objProceedWith : Unit.INSTANCE;
    }

    private static final HttpCacheEntry findResponse(HttpCache httpCache, HttpCacheStorage httpCacheStorage, Map<String, String> map, Url url, HttpRequest httpRequest) {
        Object next;
        Map.Entry<String, String> next2;
        String key;
        if (!map.isEmpty()) {
            return httpCacheStorage.find(url, map);
        }
        n91 n91VarMergedHeadersLookup = HttpCacheKt.mergedHeadersLookup(httpRequest.getContent(), new HttpCacheLegacyKt$findResponse$requestHeaders$1(httpRequest.getHeaders()), new HttpCacheLegacyKt$findResponse$requestHeaders$2(httpRequest.getHeaders()));
        Iterator it = h10.m4381W0(httpCacheStorage.findByUrl(url), new Comparator() { // from class: io.ktor.client.plugins.cache.HttpCacheLegacyKt$findResponse$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return yk3.m11647h(((HttpCacheEntry) t2).getResponse().getResponseTime(), ((HttpCacheEntry) t).getResponse().getResponseTime());
            }
        }).iterator();
        while (it.hasNext()) {
            next = it.next();
            Map<String, String> varyKeys = ((HttpCacheEntry) next).getVaryKeys();
            if (!varyKeys.isEmpty()) {
                Iterator<Map.Entry<String, String>> it2 = varyKeys.entrySet().iterator();
                do {
                    if (it2.hasNext()) {
                        next2 = it2.next();
                        key = next2.getKey();
                    }
                } while (nz1.m7903b(n91VarMergedHeadersLookup.invoke(key), next2.getValue()));
            }
            return (HttpCacheEntry) next;
        }
        next = null;
        return (HttpCacheEntry) next;
    }
}
