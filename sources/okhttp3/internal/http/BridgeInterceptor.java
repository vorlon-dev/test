package okhttp3.internal.http;

import androidx.media3.exoplayer.rtsp.RtspHeaders;
import okhttp3.CookieJar;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal._UtilJvmKt;
import p000.ll3;
import p000.nf1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class BridgeInterceptor implements Interceptor {

    /* JADX INFO: renamed from: a */
    public final CookieJar f12429a;

    public BridgeInterceptor(CookieJar cookieJar) {
        cookieJar.getClass();
        this.f12429a = cookieJar;
    }

    @Override // okhttp3.Interceptor
    /* JADX INFO: renamed from: a */
    public final Response mo8226a(RealInterceptorChain realInterceptorChain) {
        ResponseBody responseBody;
        Request request = realInterceptorChain.f12441e;
        Request.Builder builderM8233a = request.m8233a();
        HttpUrl httpUrl = request.f12120a;
        Headers headers = request.f12122c;
        RequestBody requestBody = request.f12123d;
        if (requestBody != null) {
            MediaType mediaTypeContentType = requestBody.contentType();
            if (mediaTypeContentType != null) {
                builderM8233a.m8234a(RtspHeaders.CONTENT_TYPE, mediaTypeContentType.f12043a);
            }
            long jContentLength = requestBody.contentLength();
            if (jContentLength != -1) {
                builderM8233a.m8234a(RtspHeaders.CONTENT_LENGTH, String.valueOf(jContentLength));
                builderM8233a.f12128c.m8212d("Transfer-Encoding");
            } else {
                builderM8233a.m8234a("Transfer-Encoding", "chunked");
                builderM8233a.f12128c.m8212d(RtspHeaders.CONTENT_LENGTH);
            }
        }
        boolean z = false;
        if (headers.m8203a("Host") == null) {
            builderM8233a.m8234a("Host", _UtilJvmKt.m8281i(httpUrl, false));
        }
        if (headers.m8203a(RtspHeaders.CONNECTION) == null) {
            builderM8233a.m8234a(RtspHeaders.CONNECTION, "Keep-Alive");
        }
        if (headers.m8203a("Accept-Encoding") == null && headers.m8203a(RtspHeaders.RANGE) == null) {
            builderM8233a.m8234a("Accept-Encoding", "gzip");
            z = true;
        }
        CookieJar cookieJar = this.f12429a;
        cookieJar.mo8194a(httpUrl);
        if (headers.m8203a(RtspHeaders.USER_AGENT) == null) {
            builderM8233a.m8234a(RtspHeaders.USER_AGENT, "okhttp/5.1.0");
        }
        Request request2 = new Request(builderM8233a);
        Response responseM8418b = realInterceptorChain.m8418b(request2);
        Headers headers2 = responseM8418b.f12154f;
        HttpHeaders.m8413d(cookieJar, request2.f12120a, headers2);
        Response.Builder builderM8242o = responseM8418b.m8242o();
        builderM8242o.f12160a = request2;
        if (z && "gzip".equalsIgnoreCase(Response.m8240i(RtspHeaders.CONTENT_ENCODING, responseM8418b)) && HttpHeaders.m8410a(responseM8418b) && (responseBody = responseM8418b.f12155v) != null) {
            nf1 nf1Var = new nf1(responseBody.mo8170o());
            Headers.Builder builderM8205c = headers2.m8205c();
            builderM8205c.m8212d(RtspHeaders.CONTENT_ENCODING);
            builderM8205c.m8212d(RtspHeaders.CONTENT_LENGTH);
            builderM8242o.f12165f = builderM8205c.m8210b().m8205c();
            builderM8242o.f12166g = new RealResponseBody(Response.m8240i(RtspHeaders.CONTENT_TYPE, responseM8418b), -1L, new ll3(nf1Var));
        }
        return builderM8242o.m8244a();
    }
}
