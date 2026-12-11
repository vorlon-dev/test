package okhttp3.internal.http;

import androidx.media3.exoplayer.rtsp.RtspHeaders;
import java.io.IOException;
import java.net.ProtocolException;
import okhttp3.EventListener;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.internal.UnreadableResponseBodyKt;
import okhttp3.internal.connection.Exchange;
import okhttp3.internal.connection.RealCall;
import okhttp3.internal.http2.ConnectionShutdownException;
import p000.dc0;
import p000.kl3;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class CallServerInterceptor implements Interceptor {

    /* JADX INFO: renamed from: a */
    public final boolean f12430a;

    public CallServerInterceptor(boolean z) {
        this.f12430a = z;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x00cc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:116:0x010e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x00d5 A[Catch: IOException -> 0x00da, TryCatch #0 {IOException -> 0x00da, blocks: (B:57:0x00cc, B:59:0x00d5, B:62:0x00dd, B:70:0x0102, B:72:0x010b, B:73:0x010e, B:74:0x0127, B:78:0x0134, B:80:0x014e, B:82:0x015f, B:89:0x0178, B:92:0x0185, B:93:0x01a9, B:84:0x0169, B:79:0x0139), top: B:100:0x00cc }] */
    /* JADX WARN: Code duplicated, block: B:72:0x010b A[Catch: IOException -> 0x00da, TryCatch #0 {IOException -> 0x00da, blocks: (B:57:0x00cc, B:59:0x00d5, B:62:0x00dd, B:70:0x0102, B:72:0x010b, B:73:0x010e, B:74:0x0127, B:78:0x0134, B:80:0x014e, B:82:0x015f, B:89:0x0178, B:92:0x0185, B:93:0x01a9, B:84:0x0169, B:79:0x0139), top: B:100:0x00cc }] */
    /* JADX WARN: Code duplicated, block: B:79:0x0139 A[Catch: IOException -> 0x00da, TryCatch #0 {IOException -> 0x00da, blocks: (B:57:0x00cc, B:59:0x00d5, B:62:0x00dd, B:70:0x0102, B:72:0x010b, B:73:0x010e, B:74:0x0127, B:78:0x0134, B:80:0x014e, B:82:0x015f, B:89:0x0178, B:92:0x0185, B:93:0x01a9, B:84:0x0169, B:79:0x0139), top: B:100:0x00cc }] */
    /* JADX WARN: Code duplicated, block: B:84:0x0169 A[Catch: IOException -> 0x00da, TryCatch #0 {IOException -> 0x00da, blocks: (B:57:0x00cc, B:59:0x00d5, B:62:0x00dd, B:70:0x0102, B:72:0x010b, B:73:0x010e, B:74:0x0127, B:78:0x0134, B:80:0x014e, B:82:0x015f, B:89:0x0178, B:92:0x0185, B:93:0x01a9, B:84:0x0169, B:79:0x0139), top: B:100:0x00cc }] */
    @Override // okhttp3.Interceptor
    /* JADX INFO: renamed from: a */
    public final Response mo8226a(RealInterceptorChain realInterceptorChain) throws Throwable {
        Response.Builder builderM8363f;
        Response responseM8244a;
        int i;
        Response responseM8244a2;
        Request request;
        boolean z;
        Exchange exchange = realInterceptorChain.f12440d;
        exchange.getClass();
        RealCall realCall = exchange.f12318a;
        ExchangeCodec exchangeCodec = exchange.f12321d;
        EventListener eventListener = exchange.f12319b;
        Request request2 = realInterceptorChain.f12441e;
        RequestBody requestBody = request2.f12123d;
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z2 = true;
        IOException iOException = null;
        try {
            try {
                eventListener.getClass();
                exchangeCodec.mo8405e(request2);
                if (!HttpMethod.m8416b(request2.f12121b) || requestBody == null) {
                    realCall.m8383h(exchange, true, false, null);
                    builderM8363f = null;
                } else {
                    if ("100-continue".equalsIgnoreCase(request2.f12122c.m8203a("Expect"))) {
                        try {
                            exchangeCodec.mo8408h();
                            builderM8363f = exchange.m8363f(true);
                            try {
                                eventListener.getClass();
                                z = false;
                            } catch (IOException e) {
                                e = e;
                                iOException = e;
                                if ((iOException instanceof ConnectionShutdownException) || !exchange.f12323f) {
                                    throw iOException;
                                }
                                if (builderM8363f == null) {
                                    try {
                                        builderM8363f = exchange.m8363f(false);
                                        builderM8363f.getClass();
                                        if (z2) {
                                            eventListener.getClass();
                                            z2 = false;
                                        }
                                    } catch (IOException e2) {
                                        if (iOException == null) {
                                            throw e2;
                                        }
                                        dc0.m2966G(iOException, e2);
                                        throw iOException;
                                    }
                                }
                                builderM8363f.f12160a = request2;
                                builderM8363f.f12164e = exchange.m8361d().f12382v;
                                builderM8363f.f12170k = jCurrentTimeMillis;
                                builderM8363f.f12171l = System.currentTimeMillis();
                                responseM8244a = builderM8363f.m8244a();
                                i = responseM8244a.f12152d;
                                while (true) {
                                    if (i != 100) {
                                        break;
                                    }
                                    Response.Builder builderM8363f2 = exchange.m8363f(false);
                                    builderM8363f2.getClass();
                                    if (z2) {
                                        eventListener.getClass();
                                    }
                                    builderM8363f2.f12160a = request2;
                                    builderM8363f2.f12164e = exchange.m8361d().f12382v;
                                    builderM8363f2.f12170k = jCurrentTimeMillis;
                                    builderM8363f2.f12171l = System.currentTimeMillis();
                                    responseM8244a = builderM8363f2.m8244a();
                                    i = responseM8244a.f12152d;
                                }
                                eventListener.getClass();
                                if (this.f12430a) {
                                    RealResponseBody realResponseBodyM8362e = exchange.m8362e(responseM8244a);
                                    Response.Builder builderM8242o = responseM8244a.m8242o();
                                    builderM8242o.f12166g = realResponseBodyM8362e;
                                    builderM8242o.f12173n = new CallServerInterceptor$intercept$1();
                                    responseM8244a2 = builderM8242o.m8244a();
                                } else {
                                    RealResponseBody realResponseBodyM8362e2 = exchange.m8362e(responseM8244a);
                                    Response.Builder builderM8242o2 = responseM8244a.m8242o();
                                    builderM8242o2.f12166g = realResponseBodyM8362e2;
                                    builderM8242o2.f12173n = new CallServerInterceptor$intercept$1();
                                    responseM8244a2 = builderM8242o2.m8244a();
                                }
                                request = responseM8244a2.f12149a;
                                request.getClass();
                                if ("close".equalsIgnoreCase(request.f12122c.m8203a(RtspHeaders.CONNECTION))) {
                                    exchangeCodec.mo8409i().mo8347b();
                                } else {
                                    exchangeCodec.mo8409i().mo8347b();
                                }
                                if (i == 204) {
                                    throw new ProtocolException("HTTP " + i + " had non-zero Content-Length: " + responseM8244a2.f12155v.mo8168b());
                                }
                                throw new ProtocolException("HTTP " + i + " had non-zero Content-Length: " + responseM8244a2.f12155v.mo8168b());
                                return responseM8244a2;
                            }
                        } catch (IOException e3) {
                            eventListener.getClass();
                            exchange.m8364g(e3);
                            throw e3;
                        }
                    } else {
                        z = true;
                        builderM8363f = null;
                    }
                    try {
                        if (builderM8363f != null) {
                            realCall.m8383h(exchange, true, false, null);
                            if (exchange.m8361d().f12368B == null) {
                                z2 = false;
                            }
                            if (!z2) {
                                exchangeCodec.mo8409i().mo8347b();
                            }
                        } else if (requestBody.isDuplex()) {
                            try {
                                exchangeCodec.mo8408h();
                                requestBody.writeTo(new kl3(exchange.m8360c(request2, true)));
                            } catch (IOException e4) {
                                eventListener.getClass();
                                exchange.m8364g(e4);
                                throw e4;
                            }
                        } else {
                            kl3 kl3Var = new kl3(exchange.m8360c(request2, false));
                            requestBody.writeTo(kl3Var);
                            kl3Var.close();
                        }
                        z2 = z;
                    } catch (IOException e5) {
                        iOException = e5;
                        z2 = z;
                        if (iOException instanceof ConnectionShutdownException) {
                            throw iOException;
                        }
                        throw iOException;
                    }
                }
                if (requestBody == null || !requestBody.isDuplex()) {
                    try {
                        exchangeCodec.mo8401a();
                    } catch (IOException e6) {
                        exchange.m8364g(e6);
                        throw e6;
                    }
                }
                while (true) {
                    if (i != 100 && (102 > i || i >= 200)) {
                        break;
                    }
                    Response.Builder builderM8363f3 = exchange.m8363f(false);
                    builderM8363f3.getClass();
                    if (z2) {
                        eventListener.getClass();
                    }
                    builderM8363f3.f12160a = request2;
                    builderM8363f3.f12164e = exchange.m8361d().f12382v;
                    builderM8363f3.f12170k = jCurrentTimeMillis;
                    builderM8363f3.f12171l = System.currentTimeMillis();
                    responseM8244a = builderM8363f3.m8244a();
                    i = responseM8244a.f12152d;
                }
            } catch (IOException e7) {
                eventListener.getClass();
                exchange.m8364g(e7);
                throw e7;
            }
        } catch (IOException e8) {
            e = e8;
            builderM8363f = null;
        }
        if (builderM8363f == null) {
            builderM8363f = exchange.m8363f(false);
            builderM8363f.getClass();
            if (z2) {
                eventListener.getClass();
                z2 = false;
            }
        }
        builderM8363f.f12160a = request2;
        builderM8363f.f12164e = exchange.m8361d().f12382v;
        builderM8363f.f12170k = jCurrentTimeMillis;
        builderM8363f.f12171l = System.currentTimeMillis();
        responseM8244a = builderM8363f.m8244a();
        i = responseM8244a.f12152d;
        eventListener.getClass();
        if (this.f12430a || i != 101) {
            RealResponseBody realResponseBodyM8362e3 = exchange.m8362e(responseM8244a);
            Response.Builder builderM8242o3 = responseM8244a.m8242o();
            builderM8242o3.f12166g = realResponseBodyM8362e3;
            builderM8242o3.f12173n = new CallServerInterceptor$intercept$1();
            responseM8244a2 = builderM8242o3.m8244a();
        } else {
            responseM8244a2 = UnreadableResponseBodyKt.m8250a(responseM8244a);
        }
        request = responseM8244a2.f12149a;
        request.getClass();
        if ("close".equalsIgnoreCase(request.f12122c.m8203a(RtspHeaders.CONNECTION)) || "close".equalsIgnoreCase(Response.m8240i(RtspHeaders.CONNECTION, responseM8244a2))) {
            exchangeCodec.mo8409i().mo8347b();
        }
        if ((i == 204 && i != 205) || responseM8244a2.f12155v.mo8168b() <= 0) {
            return responseM8244a2;
        }
        throw new ProtocolException("HTTP " + i + " had non-zero Content-Length: " + responseM8244a2.f12155v.mo8168b());
    }
}
