package okhttp3.internal.connection;

import java.io.IOException;
import java.net.Socket;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Response;
import okhttp3.internal.http.ExchangeCodec;
import okhttp3.internal.http.RealInterceptorChain;
import okhttp3.internal.http1.Http1ExchangeCodec;
import okhttp3.internal.http2.Http2Connection;
import okhttp3.internal.http2.Http2ExchangeCodec;
import p000.InterfaceC0444at;
import p000.InterfaceC3105zs;
import p000.gu0;
import p000.ze4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ConnectInterceptor implements Interceptor {

    /* JADX INFO: renamed from: a */
    public static final ConnectInterceptor f12291a = new ConnectInterceptor();

    @Override // okhttp3.Interceptor
    /* JADX INFO: renamed from: a */
    public final Response mo8226a(RealInterceptorChain realInterceptorChain) throws IOException {
        ExchangeCodec http1ExchangeCodec;
        RealCall realCall = realInterceptorChain.f12437a;
        synchronized (realCall) {
            if (!realCall.f12347D) {
                throw new IllegalStateException("released");
            }
            if (realCall.f12346C) {
                throw new IllegalStateException("Check failed.");
            }
            if (realCall.f12345B) {
                throw new IllegalStateException("Check failed.");
            }
            Unit unit = Unit.INSTANCE;
        }
        ExchangeFinder exchangeFinder = realCall.f12359x;
        exchangeFinder.getClass();
        RealConnection realConnectionMo8367a = exchangeFinder.mo8367a();
        OkHttpClient okHttpClient = realCall.f12351a;
        realConnectionMo8367a.getClass();
        okHttpClient.getClass();
        int i = realInterceptorChain.f12443g;
        Socket socket = realConnectionMo8367a.f12381f;
        InterfaceC0444at interfaceC0444at = realConnectionMo8367a.f12384x;
        InterfaceC3105zs interfaceC3105zs = realConnectionMo8367a.f12385y;
        Http2Connection http2Connection = realConnectionMo8367a.f12368B;
        if (http2Connection != null) {
            http1ExchangeCodec = new Http2ExchangeCodec(okHttpClient, realConnectionMo8367a, realInterceptorChain, http2Connection);
        } else {
            socket.setSoTimeout(i);
            ze4 ze4VarMo4418c = interfaceC0444at.mo4418c();
            long j = i;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            ze4VarMo4418c.mo6320g(j, timeUnit);
            interfaceC3105zs.mo3070c().mo6320g(realInterceptorChain.f12444h, timeUnit);
            http1ExchangeCodec = new Http1ExchangeCodec(okHttpClient, realConnectionMo8367a, interfaceC0444at, interfaceC3105zs);
        }
        Exchange exchange = new Exchange(realCall, realCall.f12355e, exchangeFinder, http1ExchangeCodec);
        realCall.f12344A = exchange;
        realCall.f12349F = exchange;
        synchronized (realCall) {
            realCall.f12345B = true;
            realCall.f12346C = true;
        }
        if (!realCall.f12348E) {
            return RealInterceptorChain.m8417a(realInterceptorChain, 0, exchange, null, 61).m8418b(realInterceptorChain.f12441e);
        }
        gu0.m4318i("Canceled");
        return null;
    }
}
