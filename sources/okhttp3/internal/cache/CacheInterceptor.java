package okhttp3.internal.cache;

import androidx.media3.exoplayer.rtsp.RtspHeaders;
import androidx.media3.extractor.metadata.icy.IcyHeaders;
import java.io.IOException;
import java.util.Date;
import java.util.List;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import okhttp3.Cache;
import okhttp3.CacheControl;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.UnreadableResponseBodyKt;
import okhttp3.internal._HeadersCommonKt;
import okhttp3.internal._UtilCommonKt;
import okhttp3.internal._UtilJvmKt;
import okhttp3.internal.http.DateFormattingKt;
import okhttp3.internal.http.HttpHeaders;
import okhttp3.internal.http.HttpMethod;
import okhttp3.internal.http.RealInterceptorChain;
import okhttp3.internal.http.RealResponseBody;
import p000.C2714qs;
import p000.InterfaceC0444at;
import p000.h44;
import p000.kl3;
import p000.ll3;
import p000.v74;
import p000.ze4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class CacheInterceptor implements Interceptor {
    public static final Companion Companion = new Companion();

    /* JADX INFO: renamed from: a */
    public final Cache f12198a;

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        /* JADX INFO: renamed from: a */
        public static boolean m8285a(String str) {
            return (RtspHeaders.CONNECTION.equalsIgnoreCase(str) || "Keep-Alive".equalsIgnoreCase(str) || RtspHeaders.PROXY_AUTHENTICATE.equalsIgnoreCase(str) || "Proxy-Authorization".equalsIgnoreCase(str) || "TE".equalsIgnoreCase(str) || "Trailers".equalsIgnoreCase(str) || "Transfer-Encoding".equalsIgnoreCase(str) || "Upgrade".equalsIgnoreCase(str)) ? false : true;
        }
    }

    public CacheInterceptor(Cache cache) {
        this.f12198a = cache;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:109:0x022b  */
    /* JADX WARN: Code duplicated, block: B:111:0x022f  */
    /* JADX WARN: Code duplicated, block: B:112:0x0231 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:113:0x0233  */
    /* JADX WARN: Code duplicated, block: B:115:0x0238 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:116:0x023a  */
    /* JADX WARN: Code duplicated, block: B:118:0x0260  */
    /* JADX WARN: Code duplicated, block: B:128:0x028d  */
    /* JADX WARN: Code duplicated, block: B:202:0x044d  */
    /* JADX WARN: Code duplicated, block: B:211:0x0455 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:83:0x01af  */
    /* JADX WARN: Code duplicated, block: B:86:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:87:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:93:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:96:0x01da  */
    /* JADX WARN: Code duplicated, block: B:98:0x01e1  */
    @Override // okhttp3.Interceptor
    /* JADX INFO: renamed from: a */
    public final Response mo8226a(RealInterceptorChain realInterceptorChain) throws Throwable {
        Response responseM8165b;
        CacheStrategy cacheStrategy;
        long j;
        long jMax;
        long j2;
        long time;
        String string;
        int i;
        int i2;
        long millis;
        long millis2;
        String str;
        String str2;
        CacheStrategy cacheStrategy2;
        long j3;
        Response.Builder builderM8242o;
        int i3;
        Response response;
        Cache cache = this.f12198a;
        if (cache != null) {
            Request request = realInterceptorChain.f12441e;
            request.getClass();
            responseM8165b = cache.m8165b(request);
        } else {
            responseM8165b = null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Request request2 = realInterceptorChain.f12441e;
        request2.getClass();
        CacheStrategy.Factory factory = new CacheStrategy.Factory();
        factory.f12213i = -1;
        if (responseM8165b != null) {
            factory.f12210f = responseM8165b.f12159z;
            factory.f12211g = responseM8165b.f12144A;
            Headers headers = responseM8165b.f12154f;
            int size = headers.size();
            for (int i4 = 0; i4 < size; i4++) {
                String strM8204b = headers.m8204b(i4);
                String strM8207e = headers.m8207e(i4);
                if (strM8204b.equalsIgnoreCase(RtspHeaders.DATE)) {
                    factory.f12205a = DateFormattingKt.m8400a(strM8207e);
                    factory.f12206b = strM8207e;
                } else if (strM8204b.equalsIgnoreCase(RtspHeaders.EXPIRES)) {
                    factory.f12209e = DateFormattingKt.m8400a(strM8207e);
                } else if (strM8204b.equalsIgnoreCase("Last-Modified")) {
                    factory.f12207c = DateFormattingKt.m8400a(strM8207e);
                    factory.f12208d = strM8207e;
                } else if (strM8204b.equalsIgnoreCase("ETag")) {
                    factory.f12212h = strM8207e;
                } else if (strM8204b.equalsIgnoreCase("Age")) {
                    factory.f12213i = _UtilCommonKt.m8272q(-1, strM8207e);
                }
            }
        }
        Date date = factory.f12209e;
        Date date2 = factory.f12207c;
        long j4 = factory.f12210f;
        long j5 = factory.f12211g;
        Date date3 = factory.f12205a;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        if (responseM8165b == null) {
            cacheStrategy = new CacheStrategy(request2, null);
        } else {
            HttpUrl httpUrl = request2.f12120a;
            Headers headers2 = request2.f12122c;
            if (httpUrl.m8218f() && responseM8165b.f12153e == null) {
                cacheStrategy = new CacheStrategy(request2, null);
            } else {
                CacheStrategy.Companion.getClass();
                if (CacheStrategy.Companion.m8286a(request2, responseM8165b)) {
                    CacheControl cacheControlM8179a = request2.f12125f;
                    if (cacheControlM8179a == null) {
                        CacheControl.Companion companion = CacheControl.Companion;
                        Headers headers3 = request2.f12122c;
                        companion.getClass();
                        cacheControlM8179a = CacheControl.Companion.m8179a(headers3);
                        request2.f12125f = cacheControlM8179a;
                    }
                    if (!cacheControlM8179a.f11942a && headers2.m8203a("If-Modified-Since") == null && headers2.m8203a("If-None-Match") == null) {
                        CacheControl cacheControlM8241b = responseM8165b.m8241b();
                        long time2 = j4;
                        if (date3 != 0) {
                            j = j5;
                            jMax = Math.max(0L, j - date3.getTime());
                        } else {
                            j = j5;
                            jMax = 0;
                        }
                        int i5 = factory.f12213i;
                        if (i5 != -1) {
                            jMax = Math.max(jMax, timeUnit.toMillis(i5));
                        }
                        long jMax2 = jMax + Math.max(0L, j - time2) + Math.max(0L, jCurrentTimeMillis - j);
                        int i6 = responseM8165b.m8241b().f11944c;
                        if (i6 != -1) {
                            time = timeUnit.toMillis(i6);
                        } else {
                            if (date != null) {
                                time = date.getTime() - (date3 != 0 ? date3.getTime() : j);
                                if (time <= 0) {
                                    time = 0;
                                }
                            } else if (date2 == null) {
                                j2 = 0;
                                time = j2;
                            } else {
                                List list = responseM8165b.f12149a.f12120a.f12029f;
                                if (list == null) {
                                    string = null;
                                } else {
                                    StringBuilder sb = new StringBuilder();
                                    HttpUrl.Companion.m8224a(HttpUrl.Companion, list, sb);
                                    string = sb.toString();
                                }
                                if (string == null) {
                                    if (date3 != 0) {
                                        time2 = date3.getTime();
                                    }
                                    long time3 = time2 - date2.getTime();
                                    j2 = 0;
                                    if (time3 > 0) {
                                        time = time3 / 10;
                                    }
                                } else {
                                    j2 = 0;
                                }
                                time = j2;
                            }
                            i = cacheControlM8179a.f11944c;
                            if (i != -1) {
                                time = Math.min(time, timeUnit.toMillis(i));
                            }
                            i2 = cacheControlM8179a.f11950i;
                            if (i2 != -1) {
                                millis = timeUnit.toMillis(i2);
                            } else {
                                millis = j2;
                            }
                            if (!cacheControlM8241b.f11948g || (i3 = cacheControlM8179a.f11949h) == -1) {
                                millis2 = j2;
                            } else {
                                millis2 = timeUnit.toMillis(i3);
                            }
                            if (cacheControlM8241b.f11942a) {
                                str = factory.f12212h;
                                if (str != null) {
                                    str2 = "If-None-Match";
                                } else {
                                    if (date2 != null) {
                                        str = factory.f12208d;
                                    } else if (date3 != 0) {
                                        str = factory.f12206b;
                                    } else {
                                        cacheStrategy = new CacheStrategy(request2, null);
                                    }
                                    str2 = "If-Modified-Since";
                                }
                                Headers.Builder builderM8205c = headers2.m8205c();
                                str.getClass();
                                _HeadersCommonKt.m8251a(builderM8205c, str2, str);
                                Request.Builder builderM8233a = request2.m8233a();
                                builderM8233a.f12128c = builderM8205c.m8210b().m8205c();
                                cacheStrategy2 = new CacheStrategy(new Request(builderM8233a), responseM8165b);
                                cacheStrategy = cacheStrategy2;
                            } else {
                                j3 = jMax2 + millis;
                                if (j3 < millis2 + time) {
                                    builderM8242o = responseM8165b.m8242o();
                                    if (j3 >= time) {
                                        Headers.Builder builder = builderM8242o.f12165f;
                                        builder.getClass();
                                        _HeadersCommonKt.m8252b("Warning");
                                        _HeadersCommonKt.m8253c("110 HttpURLConnection \"Response is stale\"", "Warning");
                                        _HeadersCommonKt.m8251a(builder, "Warning", "110 HttpURLConnection \"Response is stale\"");
                                    }
                                    if (jMax2 > 86400000 && responseM8165b.m8241b().f11944c == -1 && date == null) {
                                        Headers.Builder builder2 = builderM8242o.f12165f;
                                        builder2.getClass();
                                        _HeadersCommonKt.m8252b("Warning");
                                        _HeadersCommonKt.m8253c("113 HttpURLConnection \"Heuristic expiration\"", "Warning");
                                        _HeadersCommonKt.m8251a(builder2, "Warning", "113 HttpURLConnection \"Heuristic expiration\"");
                                    }
                                    cacheStrategy2 = new CacheStrategy(null, builderM8242o.m8244a());
                                } else {
                                    str = factory.f12212h;
                                    if (str != null) {
                                        str2 = "If-None-Match";
                                    } else {
                                        if (date2 != null) {
                                            str = factory.f12208d;
                                        } else if (date3 != 0) {
                                            str = factory.f12206b;
                                        } else {
                                            cacheStrategy = new CacheStrategy(request2, null);
                                        }
                                        str2 = "If-Modified-Since";
                                    }
                                    Headers.Builder builderM8205c2 = headers2.m8205c();
                                    str.getClass();
                                    _HeadersCommonKt.m8251a(builderM8205c2, str2, str);
                                    Request.Builder builderM8233a2 = request2.m8233a();
                                    builderM8233a2.f12128c = builderM8205c2.m8210b().m8205c();
                                    cacheStrategy2 = new CacheStrategy(new Request(builderM8233a2), responseM8165b);
                                }
                                cacheStrategy = cacheStrategy2;
                            }
                        }
                        j2 = 0;
                        i = cacheControlM8179a.f11944c;
                        if (i != -1) {
                            time = Math.min(time, timeUnit.toMillis(i));
                        }
                        i2 = cacheControlM8179a.f11950i;
                        if (i2 != -1) {
                            millis = timeUnit.toMillis(i2);
                        } else {
                            millis = j2;
                        }
                        if (cacheControlM8241b.f11948g) {
                            millis2 = j2;
                        } else {
                            millis2 = j2;
                        }
                        if (cacheControlM8241b.f11942a) {
                            j3 = jMax2 + millis;
                            if (j3 < millis2 + time) {
                                builderM8242o = responseM8165b.m8242o();
                                if (j3 >= time) {
                                    Headers.Builder builder3 = builderM8242o.f12165f;
                                    builder3.getClass();
                                    _HeadersCommonKt.m8252b("Warning");
                                    _HeadersCommonKt.m8253c("110 HttpURLConnection \"Response is stale\"", "Warning");
                                    _HeadersCommonKt.m8251a(builder3, "Warning", "110 HttpURLConnection \"Response is stale\"");
                                }
                                if (jMax2 > 86400000) {
                                    Headers.Builder builder4 = builderM8242o.f12165f;
                                    builder4.getClass();
                                    _HeadersCommonKt.m8252b("Warning");
                                    _HeadersCommonKt.m8253c("113 HttpURLConnection \"Heuristic expiration\"", "Warning");
                                    _HeadersCommonKt.m8251a(builder4, "Warning", "113 HttpURLConnection \"Heuristic expiration\"");
                                }
                                cacheStrategy2 = new CacheStrategy(null, builderM8242o.m8244a());
                            } else {
                                str = factory.f12212h;
                                if (str != null) {
                                    str2 = "If-None-Match";
                                } else {
                                    if (date2 != null) {
                                        str = factory.f12208d;
                                    } else if (date3 != 0) {
                                        str = factory.f12206b;
                                    } else {
                                        cacheStrategy = new CacheStrategy(request2, null);
                                    }
                                    str2 = "If-Modified-Since";
                                }
                                Headers.Builder builderM8205c3 = headers2.m8205c();
                                str.getClass();
                                _HeadersCommonKt.m8251a(builderM8205c3, str2, str);
                                Request.Builder builderM8233a3 = request2.m8233a();
                                builderM8233a3.f12128c = builderM8205c3.m8210b().m8205c();
                                cacheStrategy2 = new CacheStrategy(new Request(builderM8233a3), responseM8165b);
                            }
                            cacheStrategy = cacheStrategy2;
                        } else {
                            str = factory.f12212h;
                            if (str != null) {
                                str2 = "If-None-Match";
                            } else {
                                if (date2 != null) {
                                    str = factory.f12208d;
                                } else if (date3 != 0) {
                                    str = factory.f12206b;
                                } else {
                                    cacheStrategy = new CacheStrategy(request2, null);
                                }
                                str2 = "If-Modified-Since";
                            }
                            Headers.Builder builderM8205c4 = headers2.m8205c();
                            str.getClass();
                            _HeadersCommonKt.m8251a(builderM8205c4, str2, str);
                            Request.Builder builderM8233a4 = request2.m8233a();
                            builderM8233a4.f12128c = builderM8205c4.m8210b().m8205c();
                            cacheStrategy2 = new CacheStrategy(new Request(builderM8233a4), responseM8165b);
                            cacheStrategy = cacheStrategy2;
                        }
                    } else {
                        cacheStrategy = new CacheStrategy(request2, null);
                    }
                } else {
                    cacheStrategy = new CacheStrategy(request2, null);
                }
            }
        }
        if (cacheStrategy.f12203a == null) {
            response = null;
        } else {
            CacheControl cacheControlM8179a2 = request2.f12125f;
            if (cacheControlM8179a2 == null) {
                CacheControl.Companion companion2 = CacheControl.Companion;
                Headers headers4 = request2.f12122c;
                companion2.getClass();
                cacheControlM8179a2 = CacheControl.Companion.m8179a(headers4);
                request2.f12125f = cacheControlM8179a2;
            }
            if (cacheControlM8179a2.f11951j) {
                response = null;
                cacheStrategy = new CacheStrategy(null, null);
            } else {
                response = null;
            }
        }
        Request request3 = cacheStrategy.f12203a;
        Response response2 = cacheStrategy.f12204b;
        Cache cache2 = this.f12198a;
        if (cache2 != null) {
            synchronized (cache2) {
            }
        }
        if (responseM8165b != null && response2 == null) {
            _UtilCommonKt.m8257b(responseM8165b.f12155v);
        }
        if (request3 == null && response2 == null) {
            Response.Builder builder5 = new Response.Builder();
            Request request4 = realInterceptorChain.f12441e;
            request4.getClass();
            builder5.f12160a = request4;
            builder5.f12161b = Protocol.HTTP_1_1;
            builder5.f12162c = 504;
            builder5.f12163d = "Unsatisfiable Request (only-if-cached)";
            builder5.f12170k = -1L;
            builder5.f12171l = System.currentTimeMillis();
            return builder5.m8244a();
        }
        if (request3 == null) {
            response2.getClass();
            Response.Builder builderM8242o2 = response2.m8242o();
            Response responseM8250a = UnreadableResponseBodyKt.m8250a(response2);
            Response.Builder.m8243b("cacheResponse", responseM8250a);
            builderM8242o2.f12168i = responseM8250a;
            return builderM8242o2.m8244a();
        }
        try {
            Response responseM8418b = realInterceptorChain.m8418b(request3);
            if (response2 != null) {
                if (responseM8418b.f12152d == 304) {
                    Response.Builder builderM8242o3 = response2.m8242o();
                    Companion companion3 = Companion;
                    Headers headers5 = response2.f12154f;
                    Headers headers6 = responseM8418b.f12154f;
                    companion3.getClass();
                    Headers.Builder builder6 = new Headers.Builder();
                    int size2 = headers5.size();
                    for (int i7 = 0; i7 < size2; i7++) {
                        String strM8204b2 = headers5.m8204b(i7);
                        String strM8207e2 = headers5.m8207e(i7);
                        if (!"Warning".equalsIgnoreCase(strM8204b2) || !v74.m10604R0(strM8207e2, IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE, false)) {
                            if (RtspHeaders.CONTENT_LENGTH.equalsIgnoreCase(strM8204b2) || RtspHeaders.CONTENT_ENCODING.equalsIgnoreCase(strM8204b2) || RtspHeaders.CONTENT_TYPE.equalsIgnoreCase(strM8204b2) || !Companion.m8285a(strM8204b2) || headers6.m8203a(strM8204b2) == null) {
                                _HeadersCommonKt.m8251a(builder6, strM8204b2, strM8207e2);
                            }
                        }
                    }
                    int size3 = headers6.size();
                    for (int i8 = 0; i8 < size3; i8++) {
                        String strM8204b3 = headers6.m8204b(i8);
                        if (!RtspHeaders.CONTENT_LENGTH.equalsIgnoreCase(strM8204b3) && !RtspHeaders.CONTENT_ENCODING.equalsIgnoreCase(strM8204b3) && !RtspHeaders.CONTENT_TYPE.equalsIgnoreCase(strM8204b3) && Companion.m8285a(strM8204b3)) {
                            _HeadersCommonKt.m8251a(builder6, strM8204b3, headers6.m8207e(i8));
                        }
                    }
                    builderM8242o3.f12165f = builder6.m8210b().m8205c();
                    builderM8242o3.f12170k = responseM8418b.f12159z;
                    builderM8242o3.f12171l = responseM8418b.f12144A;
                    Response responseM8250a2 = UnreadableResponseBodyKt.m8250a(response2);
                    Response.Builder.m8243b("cacheResponse", responseM8250a2);
                    builderM8242o3.f12168i = responseM8250a2;
                    Response responseM8250a3 = UnreadableResponseBodyKt.m8250a(responseM8418b);
                    Response.Builder.m8243b("networkResponse", responseM8250a3);
                    builderM8242o3.f12167h = responseM8250a3;
                    Response responseM8244a = builderM8242o3.m8244a();
                    responseM8418b.f12155v.close();
                    Cache cache3 = this.f12198a;
                    cache3.getClass();
                    synchronized (cache3) {
                    }
                    this.f12198a.getClass();
                    Cache.m8164p(response2, responseM8244a);
                    return responseM8244a;
                }
                _UtilCommonKt.m8257b(response2.f12155v);
            }
            Response.Builder builderM8242o4 = responseM8418b.m8242o();
            Response responseM8250a4 = response2 != null ? UnreadableResponseBodyKt.m8250a(response2) : response;
            Response.Builder.m8243b("cacheResponse", responseM8250a4);
            builderM8242o4.f12168i = responseM8250a4;
            Response responseM8250a5 = UnreadableResponseBodyKt.m8250a(responseM8418b);
            Response.Builder.m8243b("networkResponse", responseM8250a5);
            builderM8242o4.f12167h = responseM8250a5;
            Response responseM8244a2 = builderM8242o4.m8244a();
            if (this.f12198a != null) {
                if (HttpHeaders.m8410a(responseM8244a2)) {
                    CacheStrategy.Companion.getClass();
                    if (CacheStrategy.Companion.m8286a(request3, responseM8244a2)) {
                        Cache cache4 = this.f12198a;
                        Response.Builder builderM8242o5 = responseM8244a2.m8242o();
                        builderM8242o5.f12160a = request3;
                        final CacheRequest cacheRequestM8166i = cache4.m8166i(builderM8242o5.m8244a());
                        if (cacheRequestM8166i != null) {
                            Cache.RealCacheRequest.C26141 c26141Mo8178b = cacheRequestM8166i.mo8178b();
                            final InterfaceC0444at interfaceC0444atMo8170o = responseM8244a2.f12155v.mo8170o();
                            c26141Mo8178b.getClass();
                            final kl3 kl3Var = new kl3(c26141Mo8178b);
                            h44 h44Var = new h44() { // from class: okhttp3.internal.cache.CacheInterceptor$cacheWritingResponse$cacheWritingSource$1

                                /* JADX INFO: renamed from: a */
                                public boolean f12199a;

                                @Override // p000.h44
                                /* JADX INFO: renamed from: c */
                                public final ze4 mo4418c() {
                                    return interfaceC0444atMo8170o.mo4418c();
                                }

                                @Override // java.io.Closeable, java.lang.AutoCloseable
                                public final void close() throws IOException {
                                    boolean zM8279g;
                                    if (!this.f12199a) {
                                        TimeZone timeZone = _UtilJvmKt.f12194a;
                                        TimeUnit.MILLISECONDS.getClass();
                                        try {
                                            zM8279g = _UtilJvmKt.m8279g(this, 100);
                                        } catch (IOException unused) {
                                            zM8279g = false;
                                        }
                                        if (!zM8279g) {
                                            this.f12199a = true;
                                            cacheRequestM8166i.mo8177a();
                                        }
                                    }
                                    interfaceC0444atMo8170o.close();
                                }

                                @Override // p000.h44
                                /* JADX INFO: renamed from: u */
                                public final long mo4419u(long j6, C2714qs c2714qs) throws Throwable {
                                    c2714qs.getClass();
                                    try {
                                        long jMo4419u = interfaceC0444atMo8170o.mo4419u(j6, c2714qs);
                                        kl3 kl3Var2 = kl3Var;
                                        if (jMo4419u != -1) {
                                            c2714qs.m9346p(kl3Var2.f9333b, c2714qs.f14365b - jMo4419u, jMo4419u);
                                            kl3Var2.m6859b();
                                            return jMo4419u;
                                        }
                                        if (!this.f12199a) {
                                            this.f12199a = true;
                                            kl3Var2.close();
                                        }
                                        return -1L;
                                    } catch (IOException e) {
                                        if (this.f12199a) {
                                            throw e;
                                        }
                                        this.f12199a = true;
                                        cacheRequestM8166i.mo8177a();
                                        throw e;
                                    }
                                }
                            };
                            String strM8240i = Response.m8240i(RtspHeaders.CONTENT_TYPE, responseM8244a2);
                            long jMo8168b = responseM8244a2.f12155v.mo8168b();
                            Response.Builder builderM8242o6 = responseM8244a2.m8242o();
                            builderM8242o6.f12166g = new RealResponseBody(strM8240i, jMo8168b, new ll3(h44Var));
                            return builderM8242o6.m8244a();
                        }
                    } else if (HttpMethod.m8415a(request3.f12121b)) {
                        try {
                            this.f12198a.m8167o(request3);
                        } catch (IOException unused) {
                        }
                    }
                } else if (HttpMethod.m8415a(request3.f12121b)) {
                    this.f12198a.m8167o(request3);
                }
            }
            return responseM8244a2;
        } catch (Throwable th) {
            if (responseM8165b != null) {
                _UtilCommonKt.m8257b(responseM8165b.f12155v);
            }
            throw th;
        }
    }
}
