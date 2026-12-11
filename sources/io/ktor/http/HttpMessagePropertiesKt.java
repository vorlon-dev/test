package io.ktor.http;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p000.h10;
import p000.j10;
import p000.jd1;
import p000.mr0;
import p000.o74;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class HttpMessagePropertiesKt {
    public static final List<HeaderValue> cacheControl(HttpMessage httpMessage) {
        List<HeaderValue> headerValue;
        httpMessage.getClass();
        String str = httpMessage.getHeaders().get(HttpHeaders.INSTANCE.getCacheControl());
        return (str == null || (headerValue = HttpHeaderValueParserKt.parseHeaderValue(str)) == null) ? mr0.f10746a : headerValue;
    }

    public static final Charset charset(HttpMessageBuilder httpMessageBuilder) {
        httpMessageBuilder.getClass();
        ContentType contentType = contentType(httpMessageBuilder);
        if (contentType != null) {
            return ContentTypesKt.charset(contentType);
        }
        return null;
    }

    public static final Long contentLength(HttpMessageBuilder httpMessageBuilder) {
        httpMessageBuilder.getClass();
        String str = httpMessageBuilder.getHeaders().get(HttpHeaders.INSTANCE.getContentLength());
        if (str != null) {
            return Long.valueOf(Long.parseLong(str));
        }
        return null;
    }

    public static final ContentType contentType(HttpMessageBuilder httpMessageBuilder) {
        httpMessageBuilder.getClass();
        String str = httpMessageBuilder.getHeaders().get(HttpHeaders.INSTANCE.getContentType());
        if (str != null) {
            return ContentType.Companion.parse(str);
        }
        return null;
    }

    public static final List<Cookie> cookies(HttpMessageBuilder httpMessageBuilder) {
        httpMessageBuilder.getClass();
        List<String> all = httpMessageBuilder.getHeaders().getAll(HttpHeaders.INSTANCE.getSetCookie());
        if (all == null) {
            return mr0.f10746a;
        }
        ArrayList arrayList = new ArrayList(j10.m6215t0(all, 10));
        Iterator<T> it = all.iterator();
        while (it.hasNext()) {
            arrayList.add(CookieKt.parseServerSetCookieHeader((String) it.next()));
        }
        return arrayList;
    }

    public static final String etag(HttpMessageBuilder httpMessageBuilder) {
        httpMessageBuilder.getClass();
        return httpMessageBuilder.getHeaders().get(HttpHeaders.INSTANCE.getETag());
    }

    public static final void ifNoneMatch(HttpMessageBuilder httpMessageBuilder, String str) {
        httpMessageBuilder.getClass();
        str.getClass();
        httpMessageBuilder.getHeaders().set(HttpHeaders.INSTANCE.getIfNoneMatch(), str);
    }

    public static final void maxAge(HttpMessageBuilder httpMessageBuilder, int i) {
        httpMessageBuilder.getClass();
        httpMessageBuilder.getHeaders().append(HttpHeaders.INSTANCE.getCacheControl(), "max-age=" + i);
    }

    public static final List<Cookie> setCookie(HttpMessage httpMessage) {
        httpMessage.getClass();
        List<String> all = httpMessage.getHeaders().getAll(HttpHeaders.INSTANCE.getSetCookie());
        if (all == null) {
            return mr0.f10746a;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = all.iterator();
        while (it.hasNext()) {
            h10.m4392v0(splitSetCookieHeader((String) it.next()), arrayList);
        }
        ArrayList arrayList2 = new ArrayList(j10.m6215t0(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(CookieKt.parseServerSetCookieHeader((String) it2.next()));
        }
        return arrayList2;
    }

    public static final List<String> splitSetCookieHeader(String str) {
        int i;
        str.getClass();
        int i2 = 0;
        int iM7983d1 = o74.m7983d1(str, ',', 0, 6);
        if (iM7983d1 == -1) {
            return jd1.m6413S(str);
        }
        ArrayList arrayList = new ArrayList();
        int iM7983d2 = o74.m7983d1(str, '=', iM7983d1, 4);
        int iM7983d3 = o74.m7983d1(str, ';', iM7983d1, 4);
        while (i2 < str.length() && iM7983d1 > 0) {
            if (iM7983d2 < iM7983d1) {
                iM7983d2 = o74.m7983d1(str, '=', iM7983d1, 4);
            }
            int iM7983d4 = o74.m7983d1(str, ',', iM7983d1 + 1, 4);
            while (true) {
                int i3 = iM7983d4;
                i = iM7983d1;
                iM7983d1 = i3;
                if (iM7983d1 < 0 || iM7983d1 >= iM7983d2) {
                    break;
                }
                iM7983d4 = o74.m7983d1(str, ',', iM7983d1 + 1, 4);
            }
            if (iM7983d3 < i) {
                iM7983d3 = o74.m7983d1(str, ';', i, 4);
            }
            if (iM7983d2 < 0) {
                arrayList.add(str.substring(i2));
                return arrayList;
            }
            if (iM7983d3 == -1 || iM7983d3 > iM7983d2) {
                arrayList.add(str.substring(i2, i));
                i2 = i + 1;
            }
        }
        if (i2 < str.length()) {
            arrayList.add(str.substring(i2));
        }
        return arrayList;
    }

    public static final void userAgent(HttpMessageBuilder httpMessageBuilder, String str) {
        httpMessageBuilder.getClass();
        str.getClass();
        httpMessageBuilder.getHeaders().set(HttpHeaders.INSTANCE.getUserAgent(), str);
    }

    public static final List<String> vary(HttpMessageBuilder httpMessageBuilder) {
        httpMessageBuilder.getClass();
        List<String> all = httpMessageBuilder.getHeaders().getAll(HttpHeaders.INSTANCE.getVary());
        if (all == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = all.iterator();
        while (it.hasNext()) {
            List listM8001v1 = o74.m8001v1((String) it.next(), new String[]{","}, 0, 6);
            ArrayList arrayList2 = new ArrayList(j10.m6215t0(listM8001v1, 10));
            Iterator it2 = listM8001v1.iterator();
            while (it2.hasNext()) {
                arrayList2.add(o74.m7974G1((String) it2.next()).toString());
            }
            h10.m4392v0(arrayList2, arrayList);
        }
        return arrayList;
    }

    public static final Charset charset(HttpMessage httpMessage) {
        httpMessage.getClass();
        ContentType contentType = contentType(httpMessage);
        if (contentType != null) {
            return ContentTypesKt.charset(contentType);
        }
        return null;
    }

    public static final String etag(HttpMessage httpMessage) {
        httpMessage.getClass();
        return httpMessage.getHeaders().get(HttpHeaders.INSTANCE.getETag());
    }

    public static final void contentType(HttpMessageBuilder httpMessageBuilder, ContentType contentType) {
        httpMessageBuilder.getClass();
        contentType.getClass();
        httpMessageBuilder.getHeaders().set(HttpHeaders.INSTANCE.getContentType(), contentType.toString());
    }

    public static final ContentType contentType(HttpMessage httpMessage) {
        httpMessage.getClass();
        String str = httpMessage.getHeaders().get(HttpHeaders.INSTANCE.getContentType());
        if (str != null) {
            return ContentType.Companion.parse(str);
        }
        return null;
    }

    public static final Long contentLength(HttpMessage httpMessage) {
        httpMessage.getClass();
        String str = httpMessage.getHeaders().get(HttpHeaders.INSTANCE.getContentLength());
        if (str != null) {
            return Long.valueOf(Long.parseLong(str));
        }
        return null;
    }

    public static final List<String> vary(HttpMessage httpMessage) {
        httpMessage.getClass();
        List<String> all = httpMessage.getHeaders().getAll(HttpHeaders.INSTANCE.getVary());
        if (all == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = all.iterator();
        while (it.hasNext()) {
            List listM8001v1 = o74.m8001v1((String) it.next(), new String[]{","}, 0, 6);
            ArrayList arrayList2 = new ArrayList(j10.m6215t0(listM8001v1, 10));
            Iterator it2 = listM8001v1.iterator();
            while (it2.hasNext()) {
                arrayList2.add(o74.m7974G1((String) it2.next()).toString());
            }
            h10.m4392v0(arrayList2, arrayList);
        }
        return arrayList;
    }
}
