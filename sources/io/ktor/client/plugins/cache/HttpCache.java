package io.ktor.client.plugins.cache;

import io.ktor.client.HttpClient;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.plugins.HttpClientPlugin;
import io.ktor.client.plugins.cache.storage.CacheStorage;
import io.ktor.client.plugins.cache.storage.CachedResponseData;
import io.ktor.client.plugins.cache.storage.HttpCacheStorage;
import io.ktor.client.plugins.cache.storage.HttpCacheStorageKt;
import io.ktor.client.request.HttpRequest;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.HttpRequestData;
import io.ktor.client.request.HttpResponseData;
import io.ktor.client.request.HttpSendPipeline;
import io.ktor.client.statement.HttpReceivePipeline;
import io.ktor.client.statement.HttpResponse;
import io.ktor.events.EventDefinition;
import io.ktor.http.HeaderValue;
import io.ktor.http.Headers;
import io.ktor.http.HeadersBuilder;
import io.ktor.http.HttpHeaders;
import io.ktor.http.HttpMessagePropertiesKt;
import io.ktor.http.HttpProtocolVersion;
import io.ktor.http.HttpStatusCode;
import io.ktor.http.URLUtilsKt;
import io.ktor.http.Url;
import io.ktor.http.content.OutgoingContent;
import io.ktor.util.AttributeKey;
import io.ktor.util.date.DateJvmKt;
import io.ktor.util.date.GMTDate;
import io.ktor.util.pipeline.InvalidPhaseException;
import io.ktor.util.pipeline.PipelineContext;
import io.ktor.util.pipeline.PipelinePhase;
import io.ktor.util.reflect.TypeInfo;
import io.ktor.utils.p007io.ByteChannelCtorKt;
import io.ktor.utils.p007io.KtorDsl;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.C1337dz;
import p000.fa0;
import p000.fm3;
import p000.h10;
import p000.i15;
import p000.kh0;
import p000.mm4;
import p000.n91;
import p000.nz1;
import p000.si0;
import p000.vz1;
import p000.yk3;
import p000.z80;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class HttpCache {
    public static final Companion Companion = new Companion(0 == true ? 1 : 0);
    private static final EventDefinition<HttpResponse> HttpResponseFromCache;
    private static final AttributeKey<HttpCache> key;
    private final boolean isSharedClient;
    private final HttpCacheStorage privateStorage;
    private final CacheStorage privateStorageNew;
    private final HttpCacheStorage publicStorage;
    private final CacheStorage publicStorageNew;
    private final boolean useOldStorage;

    /* JADX INFO: renamed from: io.ktor.client.plugins.cache.HttpCache$findAndRefresh$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.client.plugins.cache.HttpCache", m6770f = "HttpCache.kt", m6771l = {333, 335}, m6772m = "findAndRefresh")
    public static final class C18451 extends z80 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C18451(Continuation<? super C18451> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HttpCache.this.findAndRefresh(null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.plugins.cache.HttpCache$findResponse$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.client.plugins.cache.HttpCache", m6770f = "HttpCache.kt", m6771l = {346, 351}, m6772m = "findResponse")
    public static final class C18461 extends z80 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C18461(Continuation<? super C18461> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HttpCache.this.findResponse(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.plugins.cache.HttpCache$findResponse$4 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.client.plugins.cache.HttpCache", m6770f = "HttpCache.kt", m6771l = {361, 361}, m6772m = "findResponse")
    public static final class C18474 extends z80 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C18474(Continuation<? super C18474> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HttpCache.this.findResponse(null, null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        mm4 mm4VarM3702b = null;
        C1337dz c1337dzM3701a = fm3.m3701a(HttpCache.class);
        try {
            mm4VarM3702b = fm3.m3702b(HttpCache.class);
        } catch (Throwable unused) {
        }
        key = new AttributeKey<>("HttpCache", new TypeInfo(c1337dzM3701a, mm4VarM3702b));
        HttpResponseFromCache = new EventDefinition<>();
    }

    private HttpCache(HttpCacheStorage httpCacheStorage, HttpCacheStorage httpCacheStorage2, CacheStorage cacheStorage, CacheStorage cacheStorage2, boolean z, boolean z2) {
        this.publicStorage = httpCacheStorage;
        this.privateStorage = httpCacheStorage2;
        this.publicStorageNew = cacheStorage;
        this.privateStorageNew = cacheStorage2;
        this.useOldStorage = z;
        this.isSharedClient = z2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object cacheResponse(HttpResponse httpResponse, Continuation<? super CachedResponseData> continuation) {
        HttpRequest request = httpResponse.getCall().getRequest();
        List<HeaderValue> listCacheControl = HttpMessagePropertiesKt.cacheControl(httpResponse);
        List<HeaderValue> listCacheControl2 = HttpMessagePropertiesKt.cacheControl(request);
        CacheControl cacheControl = CacheControl.INSTANCE;
        boolean zContains = listCacheControl.contains(cacheControl.getPRIVATE$ktor_client_core());
        if (zContains && this.isSharedClient) {
            return null;
        }
        CacheStorage cacheStorage = zContains ? this.privateStorageNew : this.publicStorageNew;
        if (listCacheControl.contains(cacheControl.getNO_STORE$ktor_client_core()) || listCacheControl2.contains(cacheControl.getNO_STORE$ktor_client_core())) {
            return null;
        }
        return HttpCacheStorageKt.store(cacheStorage, httpResponse, HttpCacheEntryKt.varyKeys(httpResponse), this.isSharedClient, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object findAndRefresh(HttpRequest httpRequest, HttpResponse httpResponse, Continuation<? super HttpResponse> continuation) {
        C18451 c18451;
        HttpCache httpCache;
        HttpResponse httpResponse2;
        CacheStorage cacheStorage;
        Map<String, String> varyKeys;
        HttpRequest httpRequest2;
        HttpResponse httpResponse3;
        CachedResponseData cachedResponseData;
        HttpRequest httpRequest3;
        if (continuation instanceof C18451) {
            c18451 = (C18451) continuation;
            int i = c18451.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c18451.label = i - Integer.MIN_VALUE;
            } else {
                c18451 = new C18451(continuation);
            }
        } else {
            c18451 = new C18451(continuation);
        }
        C18451 c18452 = c18451;
        Object objFindResponse = c18452.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c18452.label;
        if (i2 != 0) {
            if (i2 == 1) {
                varyKeys = (Map) c18452.L$3;
                cacheStorage = (CacheStorage) c18452.L$2;
                HttpResponse httpResponse4 = (HttpResponse) c18452.L$1;
                httpRequest2 = (HttpRequest) c18452.L$0;
                AbstractC2425a.m6890b(objFindResponse);
                httpCache = this;
                httpResponse2 = httpResponse4;
            } else {
                if (i2 != 2) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                cachedResponseData = (CachedResponseData) c18452.L$2;
                httpResponse3 = (HttpResponse) c18452.L$1;
                httpRequest3 = (HttpRequest) c18452.L$0;
                AbstractC2425a.m6890b(objFindResponse);
            }
            return HttpCacheStorageKt.createResponse(cachedResponseData, httpRequest3.getCall().getClient(), httpRequest3, httpResponse3.getCoroutineContext());
        }
        AbstractC2425a.m6890b(objFindResponse);
        Url url = httpResponse.getCall().getRequest().getUrl();
        boolean zContains = HttpMessagePropertiesKt.cacheControl(httpResponse).contains(CacheControl.INSTANCE.getPRIVATE$ktor_client_core());
        if (zContains && this.isSharedClient) {
            return null;
        }
        CacheStorage cacheStorage2 = zContains ? this.privateStorageNew : this.publicStorageNew;
        Map<String, String> mapVaryKeys = HttpCacheEntryKt.varyKeys(httpResponse);
        c18452.L$0 = httpRequest;
        c18452.L$1 = httpResponse;
        c18452.L$2 = cacheStorage2;
        c18452.L$3 = mapVaryKeys;
        c18452.label = 1;
        httpCache = this;
        CacheStorage cacheStorage3 = cacheStorage2;
        objFindResponse = httpCache.findResponse(cacheStorage3, mapVaryKeys, url, httpRequest, c18452);
        if (objFindResponse != coroutine_suspended) {
            httpResponse2 = httpResponse;
            cacheStorage = cacheStorage3;
            varyKeys = mapVaryKeys;
            httpRequest2 = httpRequest;
        }
        return coroutine_suspended;
        CachedResponseData cachedResponseData2 = (CachedResponseData) objFindResponse;
        if (cachedResponseData2 == null) {
            return null;
        }
        if (varyKeys.isEmpty()) {
            varyKeys = cachedResponseData2.getVaryKeys();
        }
        Url url2 = httpRequest2.getUrl();
        CachedResponseData cachedResponseDataCopy$ktor_client_core = cachedResponseData2.copy$ktor_client_core(varyKeys, HttpCacheEntryKt.cacheExpires$default(httpResponse2, httpCache.isSharedClient, null, 2, null));
        c18452.L$0 = httpRequest2;
        c18452.L$1 = httpResponse2;
        c18452.L$2 = cachedResponseData2;
        c18452.L$3 = null;
        c18452.label = 2;
        if (cacheStorage.store(url2, cachedResponseDataCopy$ktor_client_core, c18452) != coroutine_suspended) {
            httpResponse3 = httpResponse2;
            cachedResponseData = cachedResponseData2;
            httpRequest3 = httpRequest2;
            return HttpCacheStorageKt.createResponse(cachedResponseData, httpRequest3.getCall().getClient(), httpRequest3, httpResponse3.getCoroutineContext());
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:27:0x009e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object findResponse(HttpRequestBuilder httpRequestBuilder, OutgoingContent outgoingContent, Continuation<? super CachedResponseData> continuation) {
        C18474 c18474;
        n91 n91VarMergedHeadersLookup;
        Url url;
        Set set;
        Map<String, String> varyKeys;
        if (continuation instanceof C18474) {
            c18474 = (C18474) continuation;
            int i = c18474.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c18474.label = i - Integer.MIN_VALUE;
            } else {
                c18474 = new C18474(continuation);
            }
        } else {
            c18474 = new C18474(continuation);
        }
        Object obj = c18474.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c18474.label;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            Url Url = URLUtilsKt.Url(httpRequestBuilder.getUrl());
            n91VarMergedHeadersLookup = HttpCacheKt.mergedHeadersLookup(outgoingContent, new HttpCache$findResponse$lookup$1(httpRequestBuilder.getHeaders()), new HttpCache$findResponse$lookup$2(httpRequestBuilder.getHeaders()));
            CacheStorage cacheStorage = this.privateStorageNew;
            c18474.L$0 = Url;
            c18474.L$1 = n91VarMergedHeadersLookup;
            c18474.label = 1;
            Object objFindAll = cacheStorage.findAll(Url, c18474);
            if (objFindAll != coroutine_suspended) {
                obj = objFindAll;
                url = Url;
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            n91VarMergedHeadersLookup = (n91) c18474.L$1;
            url = (Url) c18474.L$0;
            AbstractC2425a.m6890b(obj);
        } else {
            if (i2 != 2) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            set = (Set) c18474.L$1;
            n91VarMergedHeadersLookup = (n91) c18474.L$0;
            AbstractC2425a.m6890b(obj);
        }
        for (CachedResponseData cachedResponseData : i15.m4784p(set, (Iterable) obj)) {
            varyKeys = cachedResponseData.getVaryKeys();
            if (varyKeys.isEmpty() && !varyKeys.isEmpty()) {
                for (Map.Entry<String, String> entry : varyKeys.entrySet()) {
                    String key2 = entry.getKey();
                    if (!nz1.m7903b(n91VarMergedHeadersLookup.invoke(key2), entry.getValue())) {
                    }
                }
            }
            return cachedResponseData;
        }
        return null;
        Set set2 = (Set) obj;
        CacheStorage cacheStorage2 = this.publicStorageNew;
        c18474.L$0 = n91VarMergedHeadersLookup;
        c18474.L$1 = set2;
        c18474.label = 2;
        Object objFindAll2 = cacheStorage2.findAll(url, c18474);
        if (objFindAll2 != coroutine_suspended) {
            obj = objFindAll2;
            set = set2;
            while (r8.hasNext()) {
                varyKeys = cachedResponseData.getVaryKeys();
                if (varyKeys.isEmpty()) {
                }
                return cachedResponseData;
            }
            return null;
        }
        return coroutine_suspended;
    }

    public final HttpCacheStorage getPrivateStorage$ktor_client_core() {
        return this.privateStorage;
    }

    public final HttpCacheStorage getPublicStorage$ktor_client_core() {
        return this.publicStorage;
    }

    public final boolean isSharedClient$ktor_client_core() {
        return this.isSharedClient;
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion implements HttpClientPlugin<Config, HttpCache> {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Object proceedWithWarning(PipelineContext<Object, HttpRequestBuilder> pipelineContext, CachedResponseData cachedResponseData, HttpClient httpClient, fa0 fa0Var, Continuation<? super Unit> continuation) {
            HttpRequestData httpRequestDataBuild = pipelineContext.getContext().build();
            HttpStatusCode statusCode = cachedResponseData.getStatusCode();
            GMTDate requestTime = cachedResponseData.getRequestTime();
            Headers.Companion companion = Headers.Companion;
            HeadersBuilder headersBuilder = new HeadersBuilder(0, 1, null);
            headersBuilder.appendAll(cachedResponseData.getHeaders());
            headersBuilder.append(HttpHeaders.INSTANCE.getWarning(), "110");
            Unit unit = Unit.INSTANCE;
            HttpClientCall httpClientCall = new HttpClientCall(httpClient, httpRequestDataBuild, new HttpResponseData(statusCode, requestTime, headersBuilder.build(), cachedResponseData.getVersion(), ByteChannelCtorKt.ByteReadChannel$default(cachedResponseData.getBody(), 0, 0, 6, null), fa0Var));
            pipelineContext.finish();
            httpClient.getMonitor().raise(getHttpResponseFromCache(), httpClientCall.getResponse());
            Object objProceedWith = pipelineContext.proceedWith(httpClientCall, continuation);
            return objProceedWith == vz1.getCOROUTINE_SUSPENDED() ? objProceedWith : Unit.INSTANCE;
        }

        public final EventDefinition<HttpResponse> getHttpResponseFromCache() {
            return HttpCache.HttpResponseFromCache;
        }

        @Override // io.ktor.client.plugins.HttpClientPlugin
        public AttributeKey<HttpCache> getKey() {
            return HttpCache.key;
        }

        @Override // io.ktor.client.plugins.HttpClientPlugin
        public void install(HttpCache httpCache, HttpClient httpClient) throws InvalidPhaseException {
            httpCache.getClass();
            httpClient.getClass();
            PipelinePhase pipelinePhase = new PipelinePhase("Cache");
            httpClient.getSendPipeline().insertPhaseAfter(HttpSendPipeline.Phases.getState(), pipelinePhase);
            httpClient.getSendPipeline().intercept(pipelinePhase, new HttpCache$Companion$install$1(httpCache, httpClient, null));
            PipelinePhase pipelinePhase2 = new PipelinePhase("Cache");
            httpClient.getReceivePipeline().insertPhaseAfter(HttpReceivePipeline.Phases.getState(), pipelinePhase2);
            httpClient.getReceivePipeline().intercept(pipelinePhase2, new HttpCache$Companion$install$2(httpCache, httpClient, null));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // io.ktor.client.plugins.HttpClientPlugin
        public HttpCache prepare(n91 n91Var) {
            n91Var.getClass();
            Config config = new Config();
            n91Var.invoke(config);
            return new HttpCache(config.getPublicStorage(), config.getPrivateStorage(), config.getPublicStorageNew$ktor_client_core(), config.getPrivateStorageNew$ktor_client_core(), config.getUseOldStorage$ktor_client_core(), config.isShared(), null);
        }

        public final Object proceedWithCache$ktor_client_core(PipelineContext<Object, HttpRequestBuilder> pipelineContext, HttpClient httpClient, HttpClientCall httpClientCall, Continuation<? super Unit> continuation) {
            pipelineContext.finish();
            httpClient.getMonitor().raise(getHttpResponseFromCache(), httpClientCall.getResponse());
            Object objProceedWith = pipelineContext.proceedWith(httpClientCall, continuation);
            return objProceedWith == vz1.getCOROUTINE_SUSPENDED() ? objProceedWith : Unit.INSTANCE;
        }

        public final Object proceedWithMissingCache$ktor_client_core(PipelineContext<Object, HttpRequestBuilder> pipelineContext, HttpClient httpClient, Continuation<? super Unit> continuation) {
            pipelineContext.finish();
            HttpRequestData httpRequestDataBuild = pipelineContext.getContext().build();
            Object objProceedWith = pipelineContext.proceedWith(new HttpClientCall(httpClient, httpRequestDataBuild, new HttpResponseData(HttpStatusCode.Companion.getGatewayTimeout(), DateJvmKt.GMTDate$default(null, 1, null), Headers.Companion.getEmpty(), HttpProtocolVersion.Companion.getHTTP_1_1(), ByteChannelCtorKt.ByteReadChannel$default(new byte[0], 0, 0, 6, null), httpRequestDataBuild.getExecutionContext())), continuation);
            return objProceedWith == vz1.getCOROUTINE_SUSPENDED() ? objProceedWith : Unit.INSTANCE;
        }

        private Companion() {
        }
    }

    public /* synthetic */ HttpCache(HttpCacheStorage httpCacheStorage, HttpCacheStorage httpCacheStorage2, CacheStorage cacheStorage, CacheStorage cacheStorage2, boolean z, boolean z2, si0 si0Var) {
        this(httpCacheStorage, httpCacheStorage2, cacheStorage, cacheStorage2, z, z2);
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @KtorDsl
    public static final class Config {
        private boolean isShared;
        private HttpCacheStorage privateStorage;
        private CacheStorage privateStorageNew;
        private HttpCacheStorage publicStorage;
        private CacheStorage publicStorageNew;
        private boolean useOldStorage;

        public Config() {
            CacheStorage.Companion companion = CacheStorage.Companion;
            this.publicStorageNew = (CacheStorage) companion.getUnlimited().invoke();
            this.privateStorageNew = (CacheStorage) companion.getUnlimited().invoke();
            HttpCacheStorage.Companion companion2 = HttpCacheStorage.Companion;
            this.publicStorage = (HttpCacheStorage) companion2.getUnlimited().invoke();
            this.privateStorage = (HttpCacheStorage) companion2.getUnlimited().invoke();
        }

        public final HttpCacheStorage getPrivateStorage() {
            return this.privateStorage;
        }

        public final CacheStorage getPrivateStorageNew$ktor_client_core() {
            return this.privateStorageNew;
        }

        public final HttpCacheStorage getPublicStorage() {
            return this.publicStorage;
        }

        public final CacheStorage getPublicStorageNew$ktor_client_core() {
            return this.publicStorageNew;
        }

        public final boolean getUseOldStorage$ktor_client_core() {
            return this.useOldStorage;
        }

        public final boolean isShared() {
            return this.isShared;
        }

        public final void privateStorage(CacheStorage cacheStorage) {
            cacheStorage.getClass();
            this.privateStorageNew = cacheStorage;
        }

        public final void publicStorage(CacheStorage cacheStorage) {
            cacheStorage.getClass();
            this.publicStorageNew = cacheStorage;
        }

        public final void setPrivateStorage(HttpCacheStorage httpCacheStorage) {
            httpCacheStorage.getClass();
            this.useOldStorage = true;
            this.privateStorage = httpCacheStorage;
        }

        public final void setPrivateStorageNew$ktor_client_core(CacheStorage cacheStorage) {
            cacheStorage.getClass();
            this.privateStorageNew = cacheStorage;
        }

        public final void setPublicStorage(HttpCacheStorage httpCacheStorage) {
            httpCacheStorage.getClass();
            this.useOldStorage = true;
            this.publicStorage = httpCacheStorage;
        }

        public final void setPublicStorageNew$ktor_client_core(CacheStorage cacheStorage) {
            cacheStorage.getClass();
            this.publicStorageNew = cacheStorage;
        }

        public final void setShared(boolean z) {
            this.isShared = z;
        }

        public final void setUseOldStorage$ktor_client_core(boolean z) {
            this.useOldStorage = z;
        }

        public static /* synthetic */ void getPrivateStorage$annotations() {
        }

        public static /* synthetic */ void getPublicStorage$annotations() {
        }
    }

    public static /* synthetic */ void getPrivateStorage$ktor_client_core$annotations() {
    }

    public static /* synthetic */ void getPublicStorage$ktor_client_core$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object findResponse(CacheStorage cacheStorage, Map<String, String> map, Url url, HttpRequest httpRequest, Continuation<? super CachedResponseData> continuation) {
        C18461 c18461;
        n91 n91Var;
        if (continuation instanceof C18461) {
            c18461 = (C18461) continuation;
            int i = c18461.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c18461.label = i - Integer.MIN_VALUE;
            } else {
                c18461 = new C18461(continuation);
            }
        } else {
            c18461 = new C18461(continuation);
        }
        Object obj = c18461.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c18461.label;
        Object obj2 = null;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            if (!map.isEmpty()) {
                c18461.label = 1;
                Object objFind = cacheStorage.find(url, map, c18461);
                if (objFind != coroutine_suspended) {
                    return objFind;
                }
            } else {
                n91 n91VarMergedHeadersLookup = HttpCacheKt.mergedHeadersLookup(httpRequest.getContent(), new HttpCache$findResponse$requestHeaders$1(httpRequest.getHeaders()), new HttpCache$findResponse$requestHeaders$2(httpRequest.getHeaders()));
                c18461.L$0 = n91VarMergedHeadersLookup;
                c18461.label = 2;
                Object objFindAll = cacheStorage.findAll(url, c18461);
                if (objFindAll != coroutine_suspended) {
                    n91Var = n91VarMergedHeadersLookup;
                    obj = objFindAll;
                }
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            AbstractC2425a.m6890b(obj);
            return obj;
        }
        if (i2 != 2) {
            C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        n91Var = (n91) c18461.L$0;
        AbstractC2425a.m6890b(obj);
        loop0: for (Object obj3 : h10.m4381W0((Iterable) obj, new Comparator() { // from class: io.ktor.client.plugins.cache.HttpCache$findResponse$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return yk3.m11647h(((CachedResponseData) t2).getResponseTime(), ((CachedResponseData) t).getResponseTime());
            }
        })) {
            Map<String, String> varyKeys = ((CachedResponseData) obj3).getVaryKeys();
            if (!varyKeys.isEmpty()) {
                Iterator<Map.Entry<String, String>> it = varyKeys.entrySet().iterator();
                while (true) {
                    if (it.hasNext()) {
                        Map.Entry<String, String> next = it.next();
                        String key2 = next.getKey();
                        if (!nz1.m7903b(n91Var.invoke(key2), next.getValue())) {
                        }
                    }
                }
            }
            obj2 = obj3;
        }
        return (CachedResponseData) obj2;
    }
}
