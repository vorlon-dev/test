package io.ktor.client.plugins.cookies;

import androidx.media3.exoplayer.analytics.AnalyticsListener;
import com.google.protobuf.DescriptorProtos;
import io.ktor.client.HttpClient;
import io.ktor.client.plugins.HttpClientPlugin;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.HttpRequestPipeline;
import io.ktor.client.request.HttpSendPipeline;
import io.ktor.client.statement.HttpReceivePipeline;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpResponseKt;
import io.ktor.http.Cookie;
import io.ktor.http.CookieEncoding;
import io.ktor.http.CookieKt;
import io.ktor.http.HttpHeaders;
import io.ktor.http.HttpMessagePropertiesKt;
import io.ktor.http.URLBuilderKt;
import io.ktor.http.Url;
import io.ktor.util.AttributeKey;
import io.ktor.util.date.GMTDate;
import io.ktor.util.reflect.TypeInfo;
import io.ktor.utils.p007io.KtorDsl;
import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.C1337dz;
import p000.ba1;
import p000.f12;
import p000.fm3;
import p000.in0;
import p000.kh0;
import p000.mm4;
import p000.n32;
import p000.n91;
import p000.nd1;
import p000.si0;
import p000.vz1;
import p000.yc2;
import p000.ym4;
import p000.z80;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class HttpCookies implements Closeable {
    public static final Companion Companion = new Companion(0 == true ? 1 : 0);
    private static final AttributeKey<HttpCookies> key;
    private final List<ba1> defaults;
    private final f12 initializer;
    private final CookiesStorage storage;

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @KtorDsl
    public static final class Config {
        private final List<ba1> defaults = new ArrayList();
        private CookiesStorage storage = new AcceptAllCookiesStorage(null, 1, 0 == true ? 1 : 0);

        public final HttpCookies build$ktor_client_core() {
            return new HttpCookies(this.storage, this.defaults);
        }

        /* JADX INFO: renamed from: default, reason: not valid java name */
        public final void m12159default(ba1 ba1Var) {
            ba1Var.getClass();
            this.defaults.add(ba1Var);
        }

        public final CookiesStorage getStorage() {
            return this.storage;
        }

        public final void setStorage(CookiesStorage cookiesStorage) {
            cookiesStorage.getClass();
            this.storage = cookiesStorage;
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.plugins.cookies.HttpCookies$get$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.client.plugins.cookies.HttpCookies", m6770f = "HttpCookies.kt", m6771l = {43, DescriptorProtos.FileOptions.PHP_METADATA_NAMESPACE_FIELD_NUMBER}, m6772m = "get")
    public static final class C18701 extends z80 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C18701(Continuation<? super C18701> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HttpCookies.this.get(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        mm4 mm4VarM3702b = null;
        C1337dz c1337dzM3701a = fm3.m3701a(HttpCookies.class);
        try {
            mm4VarM3702b = fm3.m3702b(HttpCookies.class);
        } catch (Throwable unused) {
        }
        key = new AttributeKey<>("HttpCookies", new TypeInfo(c1337dzM3701a, mm4VarM3702b));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public HttpCookies(CookiesStorage cookiesStorage, List<? extends ba1> list) {
        cookiesStorage.getClass();
        list.getClass();
        this.storage = cookiesStorage;
        this.defaults = list;
        this.initializer = ym4.m11704s(nd1.f11104a, in0.f7321b, new HttpCookies$initializer$1(this, null), 2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object captureHeaderCookies$ktor_client_core(HttpRequestBuilder httpRequestBuilder, Continuation<? super Unit> continuation) {
        HttpCookies$captureHeaderCookies$1 httpCookies$captureHeaderCookies$1;
        Iterator it;
        Url url;
        if (continuation instanceof HttpCookies$captureHeaderCookies$1) {
            httpCookies$captureHeaderCookies$1 = (HttpCookies$captureHeaderCookies$1) continuation;
            int i = httpCookies$captureHeaderCookies$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                httpCookies$captureHeaderCookies$1.label = i - Integer.MIN_VALUE;
            } else {
                httpCookies$captureHeaderCookies$1 = new HttpCookies$captureHeaderCookies$1(this, continuation);
            }
        } else {
            httpCookies$captureHeaderCookies$1 = new HttpCookies$captureHeaderCookies$1(this, continuation);
        }
        Object obj = httpCookies$captureHeaderCookies$1.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = httpCookies$captureHeaderCookies$1.label;
        ArrayList arrayList = null;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            Url urlBuild = URLBuilderKt.clone(httpRequestBuilder.getUrl()).build();
            String str = httpRequestBuilder.getHeaders().get(HttpHeaders.INSTANCE.getCookie());
            if (str != null) {
                yc2 yc2Var = HttpCookiesKt.LOGGER;
                StringBuilder sbM7642r = n32.m7642r("Saving cookie ", str, " for ");
                sbM7642r.append(httpRequestBuilder.getUrl());
                yc2Var.mo4279h(sbM7642r.toString());
                Map clientCookiesHeader$default = CookieKt.parseClientCookiesHeader$default(str, false, 2, null);
                arrayList = new ArrayList(clientCookiesHeader$default.size());
                for (Map.Entry entry : clientCookiesHeader$default.entrySet()) {
                    arrayList.add(new Cookie((String) entry.getKey(), (String) entry.getValue(), (CookieEncoding) null, (Integer) null, (GMTDate) null, (String) null, (String) null, false, false, (Map) null, AnalyticsListener.EVENT_VIDEO_DISABLED, (si0) null));
                }
            }
            if (arrayList != null) {
                it = arrayList.iterator();
                url = urlBuild;
            }
            return Unit.INSTANCE;
        }
        if (i2 != 1) {
            C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        it = (Iterator) httpCookies$captureHeaderCookies$1.L$1;
        url = (Url) httpCookies$captureHeaderCookies$1.L$0;
        AbstractC2425a.m6890b(obj);
        while (it.hasNext()) {
            Cookie cookie = (Cookie) it.next();
            CookiesStorage cookiesStorage = this.storage;
            httpCookies$captureHeaderCookies$1.L$0 = url;
            httpCookies$captureHeaderCookies$1.L$1 = it;
            httpCookies$captureHeaderCookies$1.label = 1;
            if (cookiesStorage.addCookie(url, cookie, httpCookies$captureHeaderCookies$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.storage.close();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object get(Url url, Continuation<? super List<Cookie>> continuation) {
        C18701 c18701;
        if (continuation instanceof C18701) {
            c18701 = (C18701) continuation;
            int i = c18701.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c18701.label = i - Integer.MIN_VALUE;
            } else {
                c18701 = new C18701(continuation);
            }
        } else {
            c18701 = new C18701(continuation);
        }
        Object obj = c18701.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c18701.label;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            f12 f12Var = this.initializer;
            c18701.L$0 = url;
            c18701.label = 1;
            if (f12Var.join(c18701) != coroutine_suspended) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                AbstractC2425a.m6890b(obj);
                return obj;
            }
            C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        url = (Url) c18701.L$0;
        AbstractC2425a.m6890b(obj);
        CookiesStorage cookiesStorage = this.storage;
        c18701.L$0 = null;
        c18701.label = 2;
        Object obj2 = cookiesStorage.get(url, c18701);
        return obj2 == coroutine_suspended ? coroutine_suspended : obj2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object saveCookiesFrom$ktor_client_core(HttpResponse httpResponse, Continuation<? super Unit> continuation) {
        HttpCookies$saveCookiesFrom$1 httpCookies$saveCookiesFrom$1;
        Iterator it;
        Url url;
        if (continuation instanceof HttpCookies$saveCookiesFrom$1) {
            httpCookies$saveCookiesFrom$1 = (HttpCookies$saveCookiesFrom$1) continuation;
            int i = httpCookies$saveCookiesFrom$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                httpCookies$saveCookiesFrom$1.label = i - Integer.MIN_VALUE;
            } else {
                httpCookies$saveCookiesFrom$1 = new HttpCookies$saveCookiesFrom$1(this, continuation);
            }
        } else {
            httpCookies$saveCookiesFrom$1 = new HttpCookies$saveCookiesFrom$1(this, continuation);
        }
        Object obj = httpCookies$saveCookiesFrom$1.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = httpCookies$saveCookiesFrom$1.label;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            Url url2 = HttpResponseKt.getRequest(httpResponse).getUrl();
            List<String> all = httpResponse.getHeaders().getAll(HttpHeaders.INSTANCE.getSetCookie());
            if (all != null) {
                for (String str : all) {
                    yc2 yc2Var = HttpCookiesKt.LOGGER;
                    StringBuilder sbM7642r = n32.m7642r("Received cookie ", str, " in response for ");
                    sbM7642r.append(httpResponse.getCall().getRequest().getUrl());
                    yc2Var.mo4279h(sbM7642r.toString());
                }
            }
            it = HttpMessagePropertiesKt.setCookie(httpResponse).iterator();
            url = url2;
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = (Iterator) httpCookies$saveCookiesFrom$1.L$1;
            url = (Url) httpCookies$saveCookiesFrom$1.L$0;
            AbstractC2425a.m6890b(obj);
        }
        while (it.hasNext()) {
            Cookie cookie = (Cookie) it.next();
            CookiesStorage cookiesStorage = this.storage;
            httpCookies$saveCookiesFrom$1.L$0 = url;
            httpCookies$saveCookiesFrom$1.L$1 = it;
            httpCookies$saveCookiesFrom$1.label = 1;
            if (cookiesStorage.addCookie(url, cookie, httpCookies$saveCookiesFrom$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object sendCookiesWith$ktor_client_core(HttpRequestBuilder httpRequestBuilder, Continuation<? super Unit> continuation) {
        HttpCookies$sendCookiesWith$1 httpCookies$sendCookiesWith$1;
        if (continuation instanceof HttpCookies$sendCookiesWith$1) {
            httpCookies$sendCookiesWith$1 = (HttpCookies$sendCookiesWith$1) continuation;
            int i = httpCookies$sendCookiesWith$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                httpCookies$sendCookiesWith$1.label = i - Integer.MIN_VALUE;
            } else {
                httpCookies$sendCookiesWith$1 = new HttpCookies$sendCookiesWith$1(this, continuation);
            }
        } else {
            httpCookies$sendCookiesWith$1 = new HttpCookies$sendCookiesWith$1(this, continuation);
        }
        Object obj = httpCookies$sendCookiesWith$1.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = httpCookies$sendCookiesWith$1.label;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            Url urlBuild = URLBuilderKt.clone(httpRequestBuilder.getUrl()).build();
            httpCookies$sendCookiesWith$1.L$0 = httpRequestBuilder;
            httpCookies$sendCookiesWith$1.label = 1;
            obj = get(urlBuild, httpCookies$sendCookiesWith$1);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            httpRequestBuilder = (HttpRequestBuilder) httpCookies$sendCookiesWith$1.L$0;
            AbstractC2425a.m6890b(obj);
        }
        List list = (List) obj;
        if (list.isEmpty()) {
            httpRequestBuilder.getHeaders().remove(HttpHeaders.INSTANCE.getCookie());
        } else {
            String strRenderClientCookies = HttpCookiesKt.renderClientCookies(list);
            httpRequestBuilder.getHeaders().set(HttpHeaders.INSTANCE.getCookie(), strRenderClientCookies);
            yc2 yc2Var = HttpCookiesKt.LOGGER;
            StringBuilder sbM7642r = n32.m7642r("Sending cookie ", strRenderClientCookies, " for ");
            sbM7642r.append(httpRequestBuilder.getUrl());
            yc2Var.mo4279h(sbM7642r.toString());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion implements HttpClientPlugin<Config, HttpCookies> {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        @Override // io.ktor.client.plugins.HttpClientPlugin
        public AttributeKey<HttpCookies> getKey() {
            return HttpCookies.key;
        }

        @Override // io.ktor.client.plugins.HttpClientPlugin
        public void install(HttpCookies httpCookies, HttpClient httpClient) {
            httpCookies.getClass();
            httpClient.getClass();
            httpClient.getRequestPipeline().intercept(HttpRequestPipeline.Phases.getState(), new HttpCookies$Companion$install$1(httpCookies, null));
            httpClient.getSendPipeline().intercept(HttpSendPipeline.Phases.getState(), new HttpCookies$Companion$install$2(httpCookies, null));
            httpClient.getReceivePipeline().intercept(HttpReceivePipeline.Phases.getState(), new HttpCookies$Companion$install$3(httpCookies, null));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // io.ktor.client.plugins.HttpClientPlugin
        public HttpCookies prepare(n91 n91Var) {
            n91Var.getClass();
            Config config = new Config();
            n91Var.invoke(config);
            return config.build$ktor_client_core();
        }

        private Companion() {
        }
    }

    private static /* synthetic */ void getInitializer$annotations() {
    }
}
