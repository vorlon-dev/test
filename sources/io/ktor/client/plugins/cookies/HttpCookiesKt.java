package io.ktor.client.plugins.cookies;

import io.ktor.client.HttpClient;
import io.ktor.client.plugins.HttpClientPluginKt;
import io.ktor.http.Cookie;
import io.ktor.http.CookieKt;
import io.ktor.http.URLUtilsKt;
import io.ktor.http.Url;
import io.ktor.util.logging.KtorSimpleLoggerJvmKt;
import java.util.Iterator;
import java.util.List;
import kotlin.AbstractC2425a;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.h10;
import p000.kh0;
import p000.mr0;
import p000.n91;
import p000.nz1;
import p000.oa1;
import p000.vz1;
import p000.yc2;
import p000.z80;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class HttpCookiesKt {
    private static final yc2 LOGGER = KtorSimpleLoggerJvmKt.KtorSimpleLogger("io.ktor.client.plugins.HttpCookies");

    /* JADX INFO: renamed from: io.ktor.client.plugins.cookies.HttpCookiesKt$cookies$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.client.plugins.cookies.HttpCookiesKt", m6770f = "HttpCookies.kt", m6771l = {148}, m6772m = "cookies")
    public static final class C18711 extends z80 {
        int label;
        /* synthetic */ Object result;

        public C18711(Continuation<? super C18711> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HttpCookiesKt.cookies((HttpClient) null, (Url) null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.plugins.cookies.HttpCookiesKt$cookies$2 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.client.plugins.cookies.HttpCookiesKt", m6770f = "HttpCookies.kt", m6771l = {156}, m6772m = "cookies")
    public static final class C18722 extends z80 {
        int label;
        /* synthetic */ Object result;

        public C18722(Continuation<? super C18722> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HttpCookiesKt.cookies((HttpClient) null, (String) null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.plugins.cookies.HttpCookiesKt$renderClientCookies$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public /* synthetic */ class C18731 extends oa1 implements n91 {
        public static final C18731 INSTANCE = new C18731();

        public C18731() {
            super(1, CookieKt.class, "renderCookieHeader", "renderCookieHeader(Lio/ktor/http/Cookie;)Ljava/lang/String;", 1);
        }

        @Override // p000.n91
        public final String invoke(Cookie cookie) {
            cookie.getClass();
            return CookieKt.renderCookieHeader(cookie);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object cookies(HttpClient httpClient, String str, Continuation<? super List<Cookie>> continuation) {
        C18722 c18722;
        if (continuation instanceof C18722) {
            c18722 = (C18722) continuation;
            int i = c18722.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c18722.label = i - Integer.MIN_VALUE;
            } else {
                c18722 = new C18722(continuation);
            }
        } else {
            c18722 = new C18722(continuation);
        }
        Object obj = c18722.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c18722.label;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            HttpCookies httpCookies = (HttpCookies) HttpClientPluginKt.pluginOrNull(httpClient, HttpCookies.Companion);
            if (httpCookies != null) {
                Url Url = URLUtilsKt.Url(str);
                c18722.label = 1;
                obj = httpCookies.get(Url, c18722);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return mr0.f10746a;
        }
        if (i2 != 1) {
            C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC2425a.m6890b(obj);
        List list = (List) obj;
        if (list != null) {
            return list;
        }
        return mr0.f10746a;
    }

    public static final Cookie get(List<Cookie> list, String str) {
        Object next;
        list.getClass();
        str.getClass();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (nz1.m7903b(((Cookie) next).getName(), str)) {
                return (Cookie) next;
            }
        }
        next = null;
        return (Cookie) next;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String renderClientCookies(List<Cookie> list) {
        return h10.m4367I0(list, "; ", null, null, C18731.INSTANCE, 30);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object cookies(HttpClient httpClient, Url url, Continuation<? super List<Cookie>> continuation) {
        C18711 c18711;
        if (continuation instanceof C18711) {
            c18711 = (C18711) continuation;
            int i = c18711.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c18711.label = i - Integer.MIN_VALUE;
            } else {
                c18711 = new C18711(continuation);
            }
        } else {
            c18711 = new C18711(continuation);
        }
        Object obj = c18711.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c18711.label;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            HttpCookies httpCookies = (HttpCookies) HttpClientPluginKt.pluginOrNull(httpClient, HttpCookies.Companion);
            if (httpCookies != null) {
                c18711.label = 1;
                obj = httpCookies.get(url, c18711);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return mr0.f10746a;
        }
        if (i2 != 1) {
            C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC2425a.m6890b(obj);
        List list = (List) obj;
        if (list != null) {
            return list;
        }
        return mr0.f10746a;
    }
}
