package okhttp3.internal.http2;

import com.pichillilorenzo.flutter_inappwebview_android.credential_database.URLProtectionSpaceContract;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal._HeadersCommonKt;
import okhttp3.internal._UtilJvmKt;
import okhttp3.internal.connection.RealConnection;
import okhttp3.internal.http.ExchangeCodec;
import okhttp3.internal.http.HttpHeaders;
import okhttp3.internal.http.RealInterceptorChain;
import okhttp3.internal.http.RequestLine;
import okhttp3.internal.http.StatusLine;
import p000.C1545hu;
import p000.gu0;
import p000.h44;
import p000.x34;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class Http2ExchangeCodec implements ExchangeCodec {
    public static final Companion Companion = new Companion();

    /* JADX INFO: renamed from: g */
    public static final List f12556g = _UtilJvmKt.m8283k(new String[]{"connection", URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_HOST, "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade", ":method", ":path", ":scheme", ":authority"});

    /* JADX INFO: renamed from: h */
    public static final List f12557h = _UtilJvmKt.m8283k(new String[]{"connection", URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_HOST, "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade"});

    /* JADX INFO: renamed from: a */
    public final RealConnection f12558a;

    /* JADX INFO: renamed from: b */
    public final RealInterceptorChain f12559b;

    /* JADX INFO: renamed from: c */
    public final Http2Connection f12560c;

    /* JADX INFO: renamed from: d */
    public volatile Http2Stream f12561d;

    /* JADX INFO: renamed from: e */
    public final Protocol f12562e;

    /* JADX INFO: renamed from: f */
    public volatile boolean f12563f;

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
    }

    public Http2ExchangeCodec(OkHttpClient okHttpClient, RealConnection realConnection, RealInterceptorChain realInterceptorChain, Http2Connection http2Connection) {
        okHttpClient.getClass();
        http2Connection.getClass();
        this.f12558a = realConnection;
        this.f12559b = realInterceptorChain;
        this.f12560c = http2Connection;
        List list = okHttpClient.f12073t;
        Protocol protocol = Protocol.H2_PRIOR_KNOWLEDGE;
        this.f12562e = list.contains(protocol) ? protocol : Protocol.HTTP_2;
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    /* JADX INFO: renamed from: a */
    public final void mo8401a() throws SocketTimeoutException {
        Http2Stream http2Stream = this.f12561d;
        http2Stream.getClass();
        http2Stream.f12584x.close();
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    /* JADX INFO: renamed from: b */
    public final h44 mo8402b(Response response) {
        Http2Stream http2Stream = this.f12561d;
        http2Stream.getClass();
        return http2Stream.f12583w;
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    /* JADX INFO: renamed from: c */
    public final long mo8403c(Response response) {
        if (HttpHeaders.m8410a(response)) {
            return _UtilJvmKt.m8277e(response);
        }
        return 0L;
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public final void cancel() {
        this.f12563f = true;
        Http2Stream http2Stream = this.f12561d;
        if (http2Stream != null) {
            http2Stream.m8465e(ErrorCode.CANCEL);
        }
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    /* JADX INFO: renamed from: d */
    public final x34 mo8404d(Request request, long j) {
        request.getClass();
        Http2Stream http2Stream = this.f12561d;
        http2Stream.getClass();
        return http2Stream.f12584x;
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    /* JADX INFO: renamed from: e */
    public final void mo8405e(Request request) throws IOException {
        int i;
        Http2Stream http2Stream;
        boolean z;
        request.getClass();
        if (this.f12561d != null) {
            return;
        }
        boolean z2 = request.f12123d != null;
        Companion.getClass();
        Headers headers = request.f12122c;
        ArrayList arrayList = new ArrayList(headers.size() + 4);
        arrayList.add(new Header(Header.f12489f, request.f12121b));
        C1545hu c1545hu = Header.f12490g;
        HttpUrl httpUrl = request.f12120a;
        arrayList.add(new Header(c1545hu, RequestLine.m8419a(httpUrl)));
        String strM8203a = headers.m8203a("Host");
        if (strM8203a != null) {
            arrayList.add(new Header(Header.f12492i, strM8203a));
        }
        arrayList.add(new Header(Header.f12491h, httpUrl.f12024a));
        int size = headers.size();
        for (int i2 = 0; i2 < size; i2++) {
            String strM8204b = headers.m8204b(i2);
            Locale locale = Locale.US;
            locale.getClass();
            String lowerCase = strM8204b.toLowerCase(locale);
            lowerCase.getClass();
            if (!f12556g.contains(lowerCase) || (lowerCase.equals("te") && headers.m8207e(i2).equals("trailers"))) {
                arrayList.add(new Header(lowerCase, headers.m8207e(i2)));
            }
        }
        Http2Connection http2Connection = this.f12560c;
        http2Connection.getClass();
        boolean z3 = !z2;
        synchronized (http2Connection.f12530M) {
            synchronized (http2Connection) {
                try {
                    if (http2Connection.f12537e > 1073741823) {
                        http2Connection.m8450p(ErrorCode.REFUSED_STREAM);
                    }
                    if (http2Connection.f12538f) {
                        throw new ConnectionShutdownException();
                    }
                    i = http2Connection.f12537e;
                    http2Connection.f12537e = i + 2;
                    http2Stream = new Http2Stream(i, http2Connection, z3, false, null);
                    z = !z2 || http2Connection.f12527J >= http2Connection.f12528K || http2Stream.f12579d >= http2Stream.f12580e;
                    if (http2Stream.m8468h()) {
                        http2Connection.f12534b.put(Integer.valueOf(i), http2Stream);
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    throw th;
                }
            }
            http2Connection.f12530M.m8479z(z3, i, arrayList);
        }
        if (z) {
            http2Connection.f12530M.flush();
        }
        this.f12561d = http2Stream;
        boolean z4 = this.f12563f;
        Http2Stream http2Stream2 = this.f12561d;
        if (z4) {
            http2Stream2.getClass();
            http2Stream2.m8465e(ErrorCode.CANCEL);
            gu0.m4318i("Canceled");
            return;
        }
        http2Stream2.getClass();
        Http2Stream.StreamTimeout streamTimeout = http2Stream2.f12585y;
        long j = this.f12559b.f12443g;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        streamTimeout.mo6320g(j, timeUnit);
        Http2Stream http2Stream3 = this.f12561d;
        http2Stream3.getClass();
        http2Stream3.f12586z.mo6320g(this.f12559b.f12444h, timeUnit);
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    /* JADX INFO: renamed from: f */
    public final boolean mo8406f() {
        boolean z;
        Http2Stream http2Stream = this.f12561d;
        if (http2Stream != null) {
            synchronized (http2Stream) {
                Http2Stream.FramingSource framingSource = http2Stream.f12583w;
                z = framingSource.f12592b && framingSource.f12594d.mo1224e();
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x002d  */
    @Override // okhttp3.internal.http.ExchangeCodec
    /* JADX INFO: renamed from: g */
    public final Response.Builder mo8407g(boolean z) throws IOException {
        int i;
        Headers headers;
        Http2Stream http2Stream = this.f12561d;
        if (http2Stream == null) {
            gu0.m4318i("stream wasn't created");
            return null;
        }
        synchronized (http2Stream) {
            while (true) {
                if (!http2Stream.f12581f.isEmpty() || http2Stream.m8466f() != null) {
                    break;
                }
                if (!z) {
                    http2Stream.f12577b.getClass();
                    Http2Stream.FramingSink framingSink = http2Stream.f12584x;
                    i = framingSink.f12589c || framingSink.f12587a ? 1 : 0;
                }
                if (i != 0) {
                    http2Stream.f12585y.m6751j();
                }
                try {
                    try {
                        http2Stream.wait();
                        if (i != 0) {
                            http2Stream.f12585y.m8471m();
                        }
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        throw new InterruptedIOException();
                    }
                } catch (Throwable th) {
                    if (i != 0) {
                        http2Stream.f12585y.m8471m();
                    }
                    throw th;
                }
            }
            if (http2Stream.f12581f.isEmpty()) {
                IOException iOException = http2Stream.f12575B;
                if (iOException != null) {
                    throw iOException;
                }
                ErrorCode errorCodeM8466f = http2Stream.m8466f();
                errorCodeM8466f.getClass();
                throw new StreamResetException(errorCodeM8466f);
            }
            Object objRemoveFirst = http2Stream.f12581f.removeFirst();
            objRemoveFirst.getClass();
            headers = (Headers) objRemoveFirst;
        }
        Companion companion = Companion;
        Protocol protocol = this.f12562e;
        companion.getClass();
        protocol.getClass();
        Headers.Builder builder = new Headers.Builder();
        int size = headers.size();
        StatusLine statusLineM8423a = null;
        for (i = 0; i < size; i++) {
            String strM8204b = headers.m8204b(i);
            String strM8207e = headers.m8207e(i);
            if (strM8204b.equals(":status")) {
                StatusLine.Companion companion2 = StatusLine.Companion;
                String strConcat = "HTTP/1.1 ".concat(strM8207e);
                companion2.getClass();
                statusLineM8423a = StatusLine.Companion.m8423a(strConcat);
            } else if (!f12557h.contains(strM8204b)) {
                _HeadersCommonKt.m8251a(builder, strM8204b, strM8207e);
            }
        }
        if (statusLineM8423a == null) {
            throw new ProtocolException("Expected ':status' header not present");
        }
        Response.Builder builder2 = new Response.Builder();
        builder2.f12161b = protocol;
        builder2.f12162c = statusLineM8423a.f12451b;
        String str = statusLineM8423a.f12452c;
        str.getClass();
        builder2.f12163d = str;
        builder2.f12165f = builder.m8210b().m8205c();
        if (z && builder2.f12162c == 100) {
            return null;
        }
        return builder2;
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    /* JADX INFO: renamed from: h */
    public final void mo8408h() {
        this.f12560c.f12530M.flush();
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    /* JADX INFO: renamed from: i */
    public final ExchangeCodec.Carrier mo8409i() {
        return this.f12558a;
    }
}
