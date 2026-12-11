package okhttp3.internal.http;

import androidx.media3.exoplayer.rtsp.RtspHeaders;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocketFactory;
import kotlin.Unit;
import okhttp3.Address;
import okhttp3.CertificatePinner;
import okhttp3.EventListener;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.Route;
import okhttp3.internal.UnreadableResponseBodyKt;
import okhttp3.internal._UtilCommonKt;
import okhttp3.internal._UtilJvmKt;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.connection.CallConnectionUser;
import okhttp3.internal.connection.Exchange;
import okhttp3.internal.connection.ExchangeFinder;
import okhttp3.internal.connection.FastFallbackExchangeFinder;
import okhttp3.internal.connection.RealCall;
import okhttp3.internal.connection.RealConnection;
import okhttp3.internal.connection.RealConnectionPool;
import okhttp3.internal.connection.RealRoutePlanner;
import okhttp3.internal.connection.RoutePlanner;
import okhttp3.internal.connection.SequentialExchangeFinder;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.internal.tls.OkHostnameVerifier;
import p000.C0522cg;
import p000.dc0;
import p000.h10;
import p000.mr0;
import p000.nz1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class RetryAndFollowUpInterceptor implements Interceptor {
    public static final Companion Companion = new Companion();

    /* JADX INFO: renamed from: a */
    public final OkHttpClient f12449a;

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
    }

    public RetryAndFollowUpInterceptor(OkHttpClient okHttpClient) {
        okHttpClient.getClass();
        this.f12449a = okHttpClient;
    }

    /* JADX INFO: renamed from: d */
    public static int m8420d(Response response, int i) {
        String strM8240i = Response.m8240i("Retry-After", response);
        if (strM8240i == null) {
            return i;
        }
        Pattern patternCompile = Pattern.compile("\\d+");
        patternCompile.getClass();
        if (!patternCompile.matcher(strM8240i).matches()) {
            return Integer.MAX_VALUE;
        }
        Integer numValueOf = Integer.valueOf(strM8240i);
        numValueOf.getClass();
        return numValueOf.intValue();
    }

    @Override // okhttp3.Interceptor
    /* JADX INFO: renamed from: a */
    public final Response mo8226a(RealInterceptorChain realInterceptorChain) throws Throwable {
        Response response;
        boolean z;
        boolean z2;
        SSLSocketFactory sSLSocketFactory;
        OkHostnameVerifier okHostnameVerifier;
        CertificatePinner certificatePinner;
        Request request = realInterceptorChain.f12441e;
        RealCall realCall = realInterceptorChain.f12437a;
        List listM4373O0 = mr0.f10746a;
        Response responseM8244a = null;
        int i = 0;
        Request requestM8421b = request;
        while (true) {
            boolean z3 = true;
            while (true) {
                requestM8421b.getClass();
                if (realCall.f12344A != null) {
                    C0522cg.m1953m("Check failed.");
                    return null;
                }
                synchronized (realCall) {
                    if (realCall.f12346C) {
                        throw new IllegalStateException("cannot make a new request because the previous response is still open: please call response.close()");
                    }
                    if (realCall.f12345B) {
                        throw new IllegalStateException("Check failed.");
                    }
                    Unit unit = Unit.INSTANCE;
                }
                if (z3) {
                    OkHttpClient okHttpClient = realCall.f12351a;
                    TaskRunner taskRunner = okHttpClient.f12052D;
                    RealConnectionPool realConnectionPool = realCall.f12354d;
                    int i2 = okHttpClient.f12078y;
                    int i3 = okHttpClient.f12079z;
                    int i4 = realInterceptorChain.f12442f;
                    response = null;
                    int i5 = realInterceptorChain.f12443g;
                    boolean z4 = okHttpClient.f12058e;
                    boolean z5 = okHttpClient.f12059f;
                    HttpUrl httpUrl = requestM8421b.f12120a;
                    httpUrl.getClass();
                    if (httpUrl.m8218f()) {
                        SSLSocketFactory sSLSocketFactory2 = okHttpClient.f12070q;
                        if (sSLSocketFactory2 == null) {
                            C0522cg.m1953m("CLEARTEXT-only client");
                            return null;
                        }
                        OkHostnameVerifier okHostnameVerifier2 = okHttpClient.f12074u;
                        certificatePinner = okHttpClient.f12075v;
                        sSLSocketFactory = sSLSocketFactory2;
                        okHostnameVerifier = okHostnameVerifier2;
                    } else {
                        sSLSocketFactory = null;
                        okHostnameVerifier = null;
                        certificatePinner = null;
                    }
                    RealRoutePlanner realRoutePlanner = new RealRoutePlanner(taskRunner, realConnectionPool, i2, i3, i4, i5, 0, z4, z5, new Address(httpUrl.f12027d, httpUrl.f12028e, okHttpClient.f12065l, okHttpClient.f12069p, sSLSocketFactory, okHostnameVerifier, certificatePinner, okHttpClient.f12068o, okHttpClient.f12066m, okHttpClient.f12073t, okHttpClient.f12072s, okHttpClient.f12067n), realCall.f12351a.f12051C, new CallConnectionUser(realCall, realCall.f12354d.f12389b, realInterceptorChain));
                    OkHttpClient okHttpClient2 = realCall.f12351a;
                    realCall.f12359x = okHttpClient2.f12059f ? new FastFallbackExchangeFinder(realRoutePlanner, okHttpClient2.f12052D) : new SequentialExchangeFinder(realRoutePlanner);
                } else {
                    response = null;
                }
                try {
                    if (realCall.f12348E) {
                        z = true;
                        try {
                            throw new IOException("Canceled");
                        } catch (Throwable th) {
                            th = th;
                            z2 = z;
                            realCall.m8381f(z2);
                            throw th;
                        }
                    }
                    try {
                        try {
                        } catch (IOException e) {
                            boolean zM8422c = m8422c(e, realCall, requestM8421b);
                            realCall.f12355e.getClass();
                            if (!zM8422c) {
                                byte[] bArr = _UtilCommonKt.f12192a;
                                Iterator it = listM4373O0.iterator();
                                while (it.hasNext()) {
                                    dc0.m2966G(e, (Exception) it.next());
                                }
                                throw e;
                            }
                            listM4373O0 = h10.m4373O0(listM4373O0, e);
                            realCall.m8381f(true);
                            z3 = false;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        z2 = true;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    z = true;
                    z2 = z;
                }
                realCall.m8381f(z2);
                throw th;
            }
            Response.Builder builderM8242o = realInterceptorChain.m8418b(requestM8421b).m8242o();
            builderM8242o.f12160a = requestM8421b;
            builderM8242o.f12169j = responseM8244a != null ? UnreadableResponseBodyKt.m8250a(responseM8244a) : response;
            responseM8244a = builderM8242o.m8244a();
            Exchange exchange = realCall.f12344A;
            requestM8421b = m8421b(responseM8244a, exchange);
            try {
                if (requestM8421b == null) {
                    if (exchange != null && exchange.f12322e) {
                        realCall.m8386k();
                    }
                    realCall.f12355e.getClass();
                    realCall.m8381f(false);
                    return responseM8244a;
                }
                RequestBody requestBody = requestM8421b.f12123d;
                if (requestBody != null && requestBody.isOneShot()) {
                    realCall.f12355e.getClass();
                    realCall.m8381f(false);
                    return responseM8244a;
                }
                _UtilCommonKt.m8257b(responseM8244a.f12155v);
                i++;
                EventListener eventListener = realCall.f12355e;
                if (i > 20) {
                    eventListener.getClass();
                    throw new ProtocolException("Too many follow-up requests: " + i);
                }
                eventListener.getClass();
                realCall.m8381f(true);
            } catch (Throwable th4) {
                th = th4;
                z2 = false;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0131  */
    /* JADX WARN: Code duplicated, block: B:106:0x0142 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:107:0x0144  */
    /* JADX WARN: Code duplicated, block: B:110:0x014b  */
    /* JADX WARN: Code duplicated, block: B:113:0x0168  */
    /* JADX WARN: Code duplicated, block: B:74:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:80:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:85:0x0101  */
    /* JADX WARN: Code duplicated, block: B:86:0x0106  */
    /* JADX WARN: Code duplicated, block: B:96:0x0125  */
    /* JADX INFO: renamed from: b */
    public final Request m8421b(Response response, Exchange exchange) throws ProtocolException {
        OkHttpClient okHttpClient;
        String strM8240i;
        Request request;
        HttpUrl.Builder builder;
        HttpUrl httpUrlM8222a;
        Request.Builder builderM8233a;
        boolean z;
        RequestBody requestBody;
        Response response2;
        Route route = exchange != null ? exchange.m8361d().f12379d : null;
        int i = response.f12152d;
        Request request2 = response.f12149a;
        String str = request2.f12121b;
        if (i == 307 || i == 308) {
            okHttpClient = this.f12449a;
            if (okHttpClient.f12061h) {
                strM8240i = Response.m8240i(RtspHeaders.LOCATION, response);
                request = response.f12149a;
                if (strM8240i != null) {
                    HttpUrl httpUrl = request.f12120a;
                    httpUrl.getClass();
                    try {
                        builder = new HttpUrl.Builder();
                        builder.m8223b(httpUrl, strM8240i);
                    } catch (IllegalArgumentException unused) {
                        builder = null;
                    }
                    if (builder != null) {
                        httpUrlM8222a = builder.m8222a();
                    } else {
                        httpUrlM8222a = null;
                    }
                    if (httpUrlM8222a != null && (nz1.m7903b(httpUrlM8222a.f12024a, request.f12120a.f12024a) || okHttpClient.f12062i)) {
                        builderM8233a = request.m8233a();
                        if (HttpMethod.m8416b(str)) {
                            int i2 = response.f12152d;
                            z = !str.equals("PROPFIND") || i2 == 308 || i2 == 307;
                            if (!str.equals("PROPFIND") || i2 == 308 || i2 == 307) {
                                builderM8233a.m8235b(str, z ? request.f12123d : null);
                            } else {
                                builderM8233a.m8235b("GET", null);
                            }
                            if (!z) {
                                builderM8233a.f12128c.m8212d("Transfer-Encoding");
                                builderM8233a.f12128c.m8212d(RtspHeaders.CONTENT_LENGTH);
                                builderM8233a.f12128c.m8212d(RtspHeaders.CONTENT_TYPE);
                            }
                        }
                        if (!_UtilJvmKt.m8273a(request.f12120a, httpUrlM8222a)) {
                            builderM8233a.f12128c.m8212d(RtspHeaders.AUTHORIZATION);
                        }
                        builderM8233a.f12126a = httpUrlM8222a;
                        return new Request(builderM8233a);
                    }
                }
            }
        } else {
            if (i == 401) {
                this.f12449a.f12060g.getClass();
                return null;
            }
            if (i == 421) {
                RequestBody requestBody2 = request2.f12123d;
                if ((requestBody2 == null || !requestBody2.isOneShot()) && exchange != null && !nz1.m7903b(exchange.f12320c.mo8368b().mo8373c().f11911i.f12027d, exchange.f12321d.mo8409i().mo8349d().f12177a.f11911i.f12027d)) {
                    RealConnection realConnectionM8361d = exchange.m8361d();
                    synchronized (realConnectionM8361d) {
                        realConnectionM8361d.f12370D = true;
                        Unit unit = Unit.INSTANCE;
                    }
                    return response.f12149a;
                }
            } else if (i == 503) {
                Response response3 = response.f12158y;
                if ((response3 == null || response3.f12152d != 503) && m8420d(response, Integer.MAX_VALUE) == 0) {
                    return response.f12149a;
                }
            } else {
                if (i == 407) {
                    route.getClass();
                    if (route.f12178b.type() == Proxy.Type.HTTP) {
                        return this.f12449a.f12068o.mo8163c(route, response);
                    }
                    throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
                }
                if (i != 408) {
                    switch (i) {
                        case 300:
                        case 301:
                        case 302:
                        case 303:
                            okHttpClient = this.f12449a;
                            if (okHttpClient.f12061h) {
                                strM8240i = Response.m8240i(RtspHeaders.LOCATION, response);
                                request = response.f12149a;
                                if (strM8240i != null) {
                                    HttpUrl httpUrl2 = request.f12120a;
                                    httpUrl2.getClass();
                                    builder = new HttpUrl.Builder();
                                    builder.m8223b(httpUrl2, strM8240i);
                                    if (builder != null) {
                                        httpUrlM8222a = builder.m8222a();
                                    } else {
                                        httpUrlM8222a = null;
                                    }
                                    if (httpUrlM8222a != null) {
                                        builderM8233a = request.m8233a();
                                        if (HttpMethod.m8416b(str)) {
                                            int i3 = response.f12152d;
                                            if (str.equals("PROPFIND")) {
                                            }
                                            if (str.equals("PROPFIND")) {
                                                builderM8233a.m8235b(str, z ? request.f12123d : null);
                                            } else {
                                                builderM8233a.m8235b(str, z ? request.f12123d : null);
                                            }
                                            if (!z) {
                                                builderM8233a.f12128c.m8212d("Transfer-Encoding");
                                                builderM8233a.f12128c.m8212d(RtspHeaders.CONTENT_LENGTH);
                                                builderM8233a.f12128c.m8212d(RtspHeaders.CONTENT_TYPE);
                                            }
                                        }
                                        if (!_UtilJvmKt.m8273a(request.f12120a, httpUrlM8222a)) {
                                            builderM8233a.f12128c.m8212d(RtspHeaders.AUTHORIZATION);
                                        }
                                        builderM8233a.f12126a = httpUrlM8222a;
                                        return new Request(builderM8233a);
                                    }
                                }
                            }
                        default:
                            return null;
                    }
                } else if (this.f12449a.f12058e && (((requestBody = request2.f12123d) == null || !requestBody.isOneShot()) && (((response2 = response.f12158y) == null || response2.f12152d != 408) && m8420d(response, 0) <= 0))) {
                    return response.f12149a;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m8422c(IOException iOException, RealCall realCall, Request request) {
        RequestBody requestBody;
        boolean z = iOException instanceof ConnectionShutdownException;
        if (!this.f12449a.f12058e) {
            return false;
        }
        if ((!z && (((requestBody = request.f12123d) != null && requestBody.isOneShot()) || (iOException instanceof FileNotFoundException))) || (iOException instanceof ProtocolException)) {
            return false;
        }
        if (iOException instanceof InterruptedIOException) {
            if (!(iOException instanceof SocketTimeoutException) || !z) {
                return false;
            }
        } else if (((iOException instanceof SSLHandshakeException) && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException)) {
            return false;
        }
        Exchange exchange = realCall.f12349F;
        if (exchange == null || !exchange.f12323f) {
            return false;
        }
        ExchangeFinder exchangeFinder = realCall.f12359x;
        exchangeFinder.getClass();
        RoutePlanner routePlannerMo8368b = exchangeFinder.mo8368b();
        Exchange exchange2 = realCall.f12349F;
        return routePlannerMo8368b.mo8371a(exchange2 != null ? exchange2.m8361d() : null);
    }
}
