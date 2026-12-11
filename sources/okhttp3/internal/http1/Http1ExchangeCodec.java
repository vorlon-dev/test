package okhttp3.internal.http1;

import io.ktor.sse.ServerSentEventKt;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.util.Arrays;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import okhttp3.CookieJar;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.internal._HeadersCommonKt;
import okhttp3.internal._UtilCommonKt;
import okhttp3.internal._UtilJvmKt;
import okhttp3.internal.http.ExchangeCodec;
import okhttp3.internal.http.HttpHeaders;
import okhttp3.internal.http.RequestLine;
import okhttp3.internal.http.StatusLine;
import p000.C0522cg;
import p000.C2714qs;
import p000.InterfaceC0444at;
import p000.InterfaceC3105zs;
import p000.a73;
import p000.ba0;
import p000.h44;
import p000.j61;
import p000.o74;
import p000.x34;
import p000.ym4;
import p000.ze4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class Http1ExchangeCodec implements ExchangeCodec {
    public static final Companion Companion = new Companion();

    /* JADX INFO: renamed from: g */
    public static final Headers f12455g;

    /* JADX INFO: renamed from: a */
    public final OkHttpClient f12456a;

    /* JADX INFO: renamed from: b */
    public final ExchangeCodec.Carrier f12457b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC0444at f12458c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC3105zs f12459d;

    /* JADX INFO: renamed from: e */
    public int f12460e;

    /* JADX INFO: renamed from: f */
    public final HeadersReader f12461f;

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public abstract class AbstractSource implements h44 {

        /* JADX INFO: renamed from: a */
        public final HttpUrl f12462a;

        /* JADX INFO: renamed from: b */
        public final j61 f12463b;

        /* JADX INFO: renamed from: c */
        public boolean f12464c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ Http1ExchangeCodec f12465d;

        public AbstractSource(Http1ExchangeCodec http1ExchangeCodec, HttpUrl httpUrl) {
            httpUrl.getClass();
            this.f12465d = http1ExchangeCodec;
            this.f12462a = httpUrl;
            this.f12463b = new j61(http1ExchangeCodec.f12458c.mo4418c());
        }

        /* JADX INFO: renamed from: b */
        public final void m8427b(Headers headers) {
            OkHttpClient okHttpClient;
            CookieJar cookieJar;
            headers.getClass();
            Http1ExchangeCodec http1ExchangeCodec = this.f12465d;
            int i = http1ExchangeCodec.f12460e;
            if (i == 6) {
                return;
            }
            if (i != 5) {
                a73.m194e(http1ExchangeCodec.f12460e, "state: ");
                return;
            }
            j61 j61Var = this.f12463b;
            ze4 ze4Var = j61Var.f8213e;
            j61Var.f8213e = ze4.f20463d;
            ze4Var.mo6314a();
            ze4Var.mo6315b();
            http1ExchangeCodec.f12460e = 6;
            if (headers.size() <= 0 || (okHttpClient = http1ExchangeCodec.f12456a) == null || (cookieJar = okHttpClient.f12063j) == null) {
                return;
            }
            HttpHeaders.m8413d(cookieJar, this.f12462a, headers);
        }

        @Override // p000.h44
        /* JADX INFO: renamed from: c */
        public final ze4 mo4418c() {
            return this.f12463b;
        }

        @Override // p000.h44
        /* JADX INFO: renamed from: u */
        public long mo4419u(long j, C2714qs c2714qs) throws IOException {
            Http1ExchangeCodec http1ExchangeCodec = this.f12465d;
            c2714qs.getClass();
            try {
                return http1ExchangeCodec.f12458c.mo4419u(j, c2714qs);
            } catch (IOException e) {
                http1ExchangeCodec.f12457b.mo8347b();
                m8427b(Http1ExchangeCodec.f12455g);
                throw e;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public final class ChunkedSink implements x34 {

        /* JADX INFO: renamed from: a */
        public final j61 f12466a;

        /* JADX INFO: renamed from: b */
        public boolean f12467b;

        public ChunkedSink() {
            this.f12466a = new j61(Http1ExchangeCodec.this.f12459d.mo3070c());
        }

        @Override // p000.x34
        /* JADX INFO: renamed from: c */
        public final ze4 mo3070c() {
            return this.f12466a;
        }

        @Override // p000.x34, java.io.Closeable, java.lang.AutoCloseable
        public final synchronized void close() {
            if (this.f12467b) {
                return;
            }
            this.f12467b = true;
            Http1ExchangeCodec.this.f12459d.mo6862m("0\r\n\r\n");
            j61 j61Var = this.f12466a;
            ze4 ze4Var = j61Var.f8213e;
            j61Var.f8213e = ze4.f20463d;
            ze4Var.mo6314a();
            ze4Var.mo6315b();
            Http1ExchangeCodec.this.f12460e = 3;
        }

        @Override // p000.x34, java.io.Flushable
        public final synchronized void flush() {
            if (this.f12467b) {
                return;
            }
            Http1ExchangeCodec.this.f12459d.flush();
        }

        @Override // p000.x34
        /* JADX INFO: renamed from: v */
        public final void mo3071v(long j, C2714qs c2714qs) {
            InterfaceC3105zs interfaceC3105zs = Http1ExchangeCodec.this.f12459d;
            if (this.f12467b) {
                C0522cg.m1953m("closed");
            } else {
                if (j == 0) {
                    return;
                }
                interfaceC3105zs.mo6857K(j);
                interfaceC3105zs.mo6862m(ServerSentEventKt.END_OF_LINE);
                interfaceC3105zs.mo3071v(j, c2714qs);
                interfaceC3105zs.mo6862m(ServerSentEventKt.END_OF_LINE);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public final class ChunkedSource extends AbstractSource {

        /* JADX INFO: renamed from: e */
        public long f12469e;

        /* JADX INFO: renamed from: f */
        public boolean f12470f;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ Http1ExchangeCodec f12471v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ChunkedSource(Http1ExchangeCodec http1ExchangeCodec, HttpUrl httpUrl) {
            super(http1ExchangeCodec, httpUrl);
            httpUrl.getClass();
            this.f12471v = http1ExchangeCodec;
            this.f12469e = -1L;
            this.f12470f = true;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            boolean zM8279g;
            if (this.f12464c) {
                return;
            }
            if (this.f12470f) {
                TimeZone timeZone = _UtilJvmKt.f12194a;
                TimeUnit.MILLISECONDS.getClass();
                try {
                    zM8279g = _UtilJvmKt.m8279g(this, 100);
                } catch (IOException unused) {
                    zM8279g = false;
                }
                if (!zM8279g) {
                    this.f12471v.f12457b.mo8347b();
                    m8427b(Http1ExchangeCodec.f12455g);
                }
            }
            this.f12464c = true;
        }

        /* JADX WARN: Code restructure failed: missing block: B:30:0x008b, code lost:
        
            if (r11.f12470f == false) goto L31;
         */
        @Override // okhttp3.internal.http1.Http1ExchangeCodec.AbstractSource, p000.h44
        /* JADX INFO: renamed from: u */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final long mo4419u(long r12, p000.C2714qs r14) throws java.io.IOException {
            /*
                Method dump skipped, instruction units count: 235
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http1.Http1ExchangeCodec.ChunkedSource.mo4419u(long, qs):long");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public final class FixedLengthSource extends AbstractSource {

        /* JADX INFO: renamed from: e */
        public long f12472e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ Http1ExchangeCodec f12473f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FixedLengthSource(Http1ExchangeCodec http1ExchangeCodec, HttpUrl httpUrl, long j) {
            super(http1ExchangeCodec, httpUrl);
            httpUrl.getClass();
            this.f12473f = http1ExchangeCodec;
            this.f12472e = j;
            if (j == 0) {
                m8427b(Headers.f12021b);
            }
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            boolean zM8279g;
            if (this.f12464c) {
                return;
            }
            if (this.f12472e != 0) {
                TimeZone timeZone = _UtilJvmKt.f12194a;
                TimeUnit.MILLISECONDS.getClass();
                try {
                    zM8279g = _UtilJvmKt.m8279g(this, 100);
                } catch (IOException unused) {
                    zM8279g = false;
                }
                if (!zM8279g) {
                    this.f12473f.f12457b.mo8347b();
                    m8427b(Http1ExchangeCodec.f12455g);
                }
            }
            this.f12464c = true;
        }

        @Override // okhttp3.internal.http1.Http1ExchangeCodec.AbstractSource, p000.h44
        /* JADX INFO: renamed from: u */
        public final long mo4419u(long j, C2714qs c2714qs) throws IOException {
            c2714qs.getClass();
            if (j < 0) {
                C0522cg.m1951k(ba0.m1372k(j, "byteCount < 0: "));
                return 0L;
            }
            if (this.f12464c) {
                C0522cg.m1953m("closed");
                return 0L;
            }
            long j2 = this.f12472e;
            if (j2 == 0) {
                return -1L;
            }
            long jMo4419u = super.mo4419u(Math.min(j2, j), c2714qs);
            if (jMo4419u == -1) {
                this.f12473f.f12457b.mo8347b();
                ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                m8427b(Http1ExchangeCodec.f12455g);
                throw protocolException;
            }
            long j3 = this.f12472e - jMo4419u;
            this.f12472e = j3;
            if (j3 == 0) {
                m8427b(Headers.f12021b);
            }
            return jMo4419u;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public final class KnownLengthSink implements x34 {

        /* JADX INFO: renamed from: a */
        public final j61 f12474a;

        /* JADX INFO: renamed from: b */
        public boolean f12475b;

        public KnownLengthSink() {
            this.f12474a = new j61(Http1ExchangeCodec.this.f12459d.mo3070c());
        }

        @Override // p000.x34
        /* JADX INFO: renamed from: c */
        public final ze4 mo3070c() {
            return this.f12474a;
        }

        @Override // p000.x34, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            if (this.f12475b) {
                return;
            }
            this.f12475b = true;
            Companion companion = Http1ExchangeCodec.Companion;
            j61 j61Var = this.f12474a;
            ze4 ze4Var = j61Var.f8213e;
            j61Var.f8213e = ze4.f20463d;
            ze4Var.mo6314a();
            ze4Var.mo6315b();
            Http1ExchangeCodec.this.f12460e = 3;
        }

        @Override // p000.x34, java.io.Flushable
        public final void flush() {
            if (this.f12475b) {
                return;
            }
            Http1ExchangeCodec.this.f12459d.flush();
        }

        @Override // p000.x34
        /* JADX INFO: renamed from: v */
        public final void mo3071v(long j, C2714qs c2714qs) {
            if (this.f12475b) {
                C0522cg.m1953m("closed");
            } else {
                _UtilCommonKt.m8256a(c2714qs.f14365b, 0L, j);
                Http1ExchangeCodec.this.f12459d.mo3071v(j, c2714qs);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public final class UnknownLengthSource extends AbstractSource {

        /* JADX INFO: renamed from: e */
        public boolean f12477e;

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            if (this.f12464c) {
                return;
            }
            if (!this.f12477e) {
                m8427b(Http1ExchangeCodec.f12455g);
            }
            this.f12464c = true;
        }

        @Override // okhttp3.internal.http1.Http1ExchangeCodec.AbstractSource, p000.h44
        /* JADX INFO: renamed from: u */
        public final long mo4419u(long j, C2714qs c2714qs) throws IOException {
            c2714qs.getClass();
            if (j < 0) {
                C0522cg.m1951k(ba0.m1372k(j, "byteCount < 0: "));
                return 0L;
            }
            if (this.f12464c) {
                C0522cg.m1953m("closed");
                return 0L;
            }
            if (this.f12477e) {
                return -1L;
            }
            long jMo4419u = super.mo4419u(j, c2714qs);
            if (jMo4419u != -1) {
                return jMo4419u;
            }
            this.f12477e = true;
            m8427b(Headers.f12021b);
            return -1L;
        }
    }

    static {
        Headers.Companion.getClass();
        String[] strArr = (String[]) Arrays.copyOf(new String[]{"OkHttp-Response-Body", "Truncated"}, 2);
        if (strArr.length % 2 != 0) {
            C0522cg.m1952l("Expected alternating header names and values");
            return;
        }
        String[] strArr2 = (String[]) Arrays.copyOf(strArr, strArr.length);
        int length = strArr2.length;
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            if (strArr2[i2] == null) {
                C0522cg.m1952l("Headers cannot be null");
                return;
            }
            strArr2[i2] = o74.m7974G1(strArr[i2]).toString();
        }
        int iM11701p = ym4.m11701p(0, strArr2.length - 1, 2);
        if (iM11701p >= 0) {
            while (true) {
                String str = strArr2[i];
                String str2 = strArr2[i + 1];
                _HeadersCommonKt.m8252b(str);
                _HeadersCommonKt.m8253c(str2, str);
                if (i == iM11701p) {
                    break;
                } else {
                    i += 2;
                }
            }
        }
        f12455g = new Headers(strArr2);
    }

    public Http1ExchangeCodec(OkHttpClient okHttpClient, ExchangeCodec.Carrier carrier, InterfaceC0444at interfaceC0444at, InterfaceC3105zs interfaceC3105zs) {
        interfaceC0444at.getClass();
        interfaceC3105zs.getClass();
        this.f12456a = okHttpClient;
        this.f12457b = carrier;
        this.f12458c = interfaceC0444at;
        this.f12459d = interfaceC3105zs;
        this.f12461f = new HeadersReader(interfaceC0444at);
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    /* JADX INFO: renamed from: a */
    public final void mo8401a() {
        this.f12459d.flush();
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    /* JADX INFO: renamed from: b */
    public final h44 mo8402b(Response response) {
        Request request = response.f12149a;
        if (!HttpHeaders.m8410a(response)) {
            return m8424j(request.f12120a, 0L);
        }
        if ("chunked".equalsIgnoreCase(Response.m8240i("Transfer-Encoding", response))) {
            HttpUrl httpUrl = request.f12120a;
            if (this.f12460e == 4) {
                this.f12460e = 5;
                return new ChunkedSource(this, httpUrl);
            }
            a73.m200k(this.f12460e, "state: ");
            return null;
        }
        long jM8277e = _UtilJvmKt.m8277e(response);
        if (jM8277e != -1) {
            return m8424j(request.f12120a, jM8277e);
        }
        HttpUrl httpUrl2 = request.f12120a;
        if (this.f12460e != 4) {
            a73.m200k(this.f12460e, "state: ");
            return null;
        }
        this.f12460e = 5;
        this.f12457b.mo8347b();
        httpUrl2.getClass();
        return new UnknownLengthSource(this, httpUrl2);
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    /* JADX INFO: renamed from: c */
    public final long mo8403c(Response response) {
        if (!HttpHeaders.m8410a(response)) {
            return 0L;
        }
        if ("chunked".equalsIgnoreCase(Response.m8240i("Transfer-Encoding", response))) {
            return -1L;
        }
        return _UtilJvmKt.m8277e(response);
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public final void cancel() {
        this.f12457b.cancel();
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    /* JADX INFO: renamed from: d */
    public final x34 mo8404d(Request request, long j) throws ProtocolException {
        request.getClass();
        RequestBody requestBody = request.f12123d;
        if (requestBody != null && requestBody.isDuplex()) {
            throw new ProtocolException("Duplex connections are not supported for HTTP/1");
        }
        if ("chunked".equalsIgnoreCase(request.f12122c.m8203a("Transfer-Encoding"))) {
            if (this.f12460e == 1) {
                this.f12460e = 2;
                return new ChunkedSink();
            }
            a73.m200k(this.f12460e, "state: ");
            return null;
        }
        if (j == -1) {
            C0522cg.m1953m("Cannot stream a request body without chunked encoding or a known content length!");
            return null;
        }
        if (this.f12460e == 1) {
            this.f12460e = 2;
            return new KnownLengthSink();
        }
        a73.m200k(this.f12460e, "state: ");
        return null;
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    /* JADX INFO: renamed from: e */
    public final void mo8405e(Request request) {
        request.getClass();
        Proxy.Type type = this.f12457b.mo8349d().f12178b.type();
        type.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append(request.f12121b);
        sb.append(' ');
        HttpUrl httpUrl = request.f12120a;
        if (httpUrl.m8218f() || type != Proxy.Type.HTTP) {
            sb.append(RequestLine.m8419a(httpUrl));
        } else {
            sb.append(httpUrl);
        }
        sb.append(" HTTP/1.1");
        m8426l(request.f12122c, sb.toString());
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    /* JADX INFO: renamed from: f */
    public final boolean mo8406f() {
        return this.f12460e == 6;
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    /* JADX INFO: renamed from: g */
    public final Response.Builder mo8407g(boolean z) throws IOException {
        HeadersReader headersReader = this.f12461f;
        int i = this.f12460e;
        if (i != 0 && i != 1 && i != 2 && i != 3) {
            a73.m200k(this.f12460e, "state: ");
            return null;
        }
        try {
            StatusLine.Companion companion = StatusLine.Companion;
            String strMo1225j = headersReader.f12453a.mo1225j(headersReader.f12454b);
            headersReader.f12454b -= (long) strMo1225j.length();
            companion.getClass();
            StatusLine statusLineM8423a = StatusLine.Companion.m8423a(strMo1225j);
            int i2 = statusLineM8423a.f12451b;
            Response.Builder builder = new Response.Builder();
            Protocol protocol = statusLineM8423a.f12450a;
            protocol.getClass();
            builder.f12161b = protocol;
            builder.f12162c = i2;
            String str = statusLineM8423a.f12452c;
            str.getClass();
            builder.f12163d = str;
            Headers.Builder builder2 = new Headers.Builder();
            while (true) {
                String strMo1225j2 = headersReader.f12453a.mo1225j(headersReader.f12454b);
                headersReader.f12454b -= (long) strMo1225j2.length();
                if (strMo1225j2.length() == 0) {
                    break;
                }
                builder2.m8209a(strMo1225j2);
            }
            builder.f12165f = builder2.m8210b().m8205c();
            if (z && i2 == 100) {
                return null;
            }
            if (i2 == 100) {
                this.f12460e = 3;
                return builder;
            }
            if (102 > i2 || i2 >= 200) {
                this.f12460e = 4;
                return builder;
            }
            this.f12460e = 3;
            return builder;
        } catch (EOFException e) {
            throw new IOException("unexpected end of stream on ".concat(this.f12457b.mo8349d().f12177a.f11911i.m8219g()), e);
        }
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    /* JADX INFO: renamed from: h */
    public final void mo8408h() {
        this.f12459d.flush();
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    /* JADX INFO: renamed from: i */
    public final ExchangeCodec.Carrier mo8409i() {
        return this.f12457b;
    }

    /* JADX INFO: renamed from: j */
    public final h44 m8424j(HttpUrl httpUrl, long j) {
        if (this.f12460e == 4) {
            this.f12460e = 5;
            return new FixedLengthSource(this, httpUrl, j);
        }
        a73.m200k(this.f12460e, "state: ");
        return null;
    }

    /* JADX INFO: renamed from: k */
    public final void m8425k(Response response) {
        long jM8277e = _UtilJvmKt.m8277e(response);
        if (jM8277e == -1) {
            return;
        }
        h44 h44VarM8424j = m8424j(response.f12149a.f12120a, jM8277e);
        _UtilJvmKt.m8279g(h44VarM8424j, Integer.MAX_VALUE);
        ((FixedLengthSource) h44VarM8424j).close();
    }

    /* JADX INFO: renamed from: l */
    public final void m8426l(Headers headers, String str) {
        headers.getClass();
        if (this.f12460e != 0) {
            a73.m200k(this.f12460e, "state: ");
            return;
        }
        InterfaceC3105zs interfaceC3105zs = this.f12459d;
        interfaceC3105zs.mo6862m(str).mo6862m(ServerSentEventKt.END_OF_LINE);
        int size = headers.size();
        for (int i = 0; i < size; i++) {
            interfaceC3105zs.mo6862m(headers.m8204b(i)).mo6862m(": ").mo6862m(headers.m8207e(i)).mo6862m(ServerSentEventKt.END_OF_LINE);
        }
        interfaceC3105zs.mo6862m(ServerSentEventKt.END_OF_LINE);
        this.f12460e = 1;
    }
}
