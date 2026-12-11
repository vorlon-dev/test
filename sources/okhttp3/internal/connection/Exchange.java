package okhttp3.internal.connection;

import androidx.media3.exoplayer.rtsp.RtspHeaders;
import java.io.IOException;
import java.net.ProtocolException;
import okhttp3.EventListener;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.internal.http.ExchangeCodec;
import okhttp3.internal.http.RealResponseBody;
import p000.C0522cg;
import p000.C2714qs;
import p000.g61;
import p000.h44;
import p000.h61;
import p000.ll3;
import p000.n32;
import p000.x34;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class Exchange {

    /* JADX INFO: renamed from: a */
    public final RealCall f12318a;

    /* JADX INFO: renamed from: b */
    public final EventListener f12319b;

    /* JADX INFO: renamed from: c */
    public final ExchangeFinder f12320c;

    /* JADX INFO: renamed from: d */
    public final ExchangeCodec f12321d;

    /* JADX INFO: renamed from: e */
    public boolean f12322e;

    /* JADX INFO: renamed from: f */
    public boolean f12323f;

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public final class RequestBodySink extends g61 {

        /* JADX INFO: renamed from: b */
        public final long f12324b;

        /* JADX INFO: renamed from: c */
        public boolean f12325c;

        /* JADX INFO: renamed from: d */
        public long f12326d;

        /* JADX INFO: renamed from: e */
        public boolean f12327e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ Exchange f12328f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RequestBodySink(Exchange exchange, x34 x34Var, long j) {
            super(x34Var);
            x34Var.getClass();
            this.f12328f = exchange;
            this.f12324b = j;
        }

        /* JADX INFO: renamed from: b */
        public final IOException m8365b(IOException iOException) {
            if (this.f12325c) {
                return iOException;
            }
            this.f12325c = true;
            return Exchange.m8358b(this.f12328f, this.f12326d, iOException, 2);
        }

        @Override // p000.g61, p000.x34, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            if (this.f12327e) {
                return;
            }
            this.f12327e = true;
            long j = this.f12324b;
            if (j != -1 && this.f12326d != j) {
                throw new ProtocolException("unexpected end of stream");
            }
            try {
                super.close();
            } catch (IOException e) {
                throw m8365b(e);
            }
        }

        @Override // p000.g61, p000.x34, java.io.Flushable
        public final void flush() throws IOException {
            try {
                super.flush();
            } catch (IOException e) {
                throw m8365b(e);
            }
        }

        @Override // p000.g61, p000.x34
        /* JADX INFO: renamed from: v */
        public final void mo3071v(long j, C2714qs c2714qs) throws IOException {
            if (this.f12327e) {
                C0522cg.m1953m("closed");
                return;
            }
            long j2 = this.f12324b;
            if (j2 != -1 && this.f12326d + j > j2) {
                StringBuilder sbM7640p = n32.m7640p(j2, "expected ", " bytes but received ");
                sbM7640p.append(this.f12326d + j);
                throw new ProtocolException(sbM7640p.toString());
            }
            try {
                this.f5651a.mo3071v(j, c2714qs);
                this.f12326d += j;
            } catch (IOException e) {
                throw m8365b(e);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public final class ResponseBodySource extends h61 {

        /* JADX INFO: renamed from: b */
        public final long f12329b;

        /* JADX INFO: renamed from: c */
        public long f12330c;

        /* JADX INFO: renamed from: d */
        public boolean f12331d;

        /* JADX INFO: renamed from: e */
        public boolean f12332e;

        /* JADX INFO: renamed from: f */
        public boolean f12333f;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ Exchange f12334v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ResponseBodySource(Exchange exchange, h44 h44Var, long j) {
            super(h44Var);
            h44Var.getClass();
            this.f12334v = exchange;
            this.f12329b = j;
            this.f12331d = true;
            if (j == 0) {
                m8366b(null);
            }
        }

        /* JADX INFO: renamed from: b */
        public final IOException m8366b(IOException iOException) {
            if (this.f12332e) {
                return iOException;
            }
            this.f12332e = true;
            Exchange exchange = this.f12334v;
            if (iOException == null && this.f12331d) {
                this.f12331d = false;
                exchange.f12319b.getClass();
            }
            return Exchange.m8358b(exchange, this.f12330c, iOException, 4);
        }

        @Override // p000.h61, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            if (this.f12333f) {
                return;
            }
            this.f12333f = true;
            try {
                super.close();
            } catch (IOException e) {
                throw m8366b(e);
            }
        }

        @Override // p000.h61, p000.h44
        /* JADX INFO: renamed from: u */
        public final long mo4419u(long j, C2714qs c2714qs) throws IOException {
            c2714qs.getClass();
            if (this.f12333f) {
                C0522cg.m1953m("closed");
                return 0L;
            }
            try {
                long jMo4419u = this.f6387a.mo4419u(j, c2714qs);
                boolean z = this.f12331d;
                Exchange exchange = this.f12334v;
                if (z) {
                    this.f12331d = false;
                    exchange.f12319b.getClass();
                }
                if (jMo4419u == -1) {
                    m8366b(null);
                    return -1L;
                }
                long j2 = this.f12330c + jMo4419u;
                long j3 = this.f12329b;
                if (j3 == -1 || j2 <= j3) {
                    this.f12330c = j2;
                    if (exchange.f12321d.mo8406f()) {
                        m8366b(null);
                    }
                    return jMo4419u;
                }
                throw new ProtocolException("expected " + j3 + " bytes but received " + j2);
            } catch (IOException e) {
                throw m8366b(e);
            }
        }
    }

    public Exchange(RealCall realCall, EventListener eventListener, ExchangeFinder exchangeFinder, ExchangeCodec exchangeCodec) {
        eventListener.getClass();
        exchangeFinder.getClass();
        this.f12318a = realCall;
        this.f12319b = eventListener;
        this.f12320c = exchangeFinder;
        this.f12321d = exchangeCodec;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ IOException m8358b(Exchange exchange, long j, IOException iOException, int i) {
        return exchange.m8359a((i & 2) == 0, (i & 4) == 0, iOException);
    }

    /* JADX INFO: renamed from: a */
    public final IOException m8359a(boolean z, boolean z2, IOException iOException) {
        if (iOException != null) {
            m8364g(iOException);
        }
        EventListener eventListener = this.f12319b;
        if (z2) {
            if (iOException != null) {
                eventListener.getClass();
            } else {
                eventListener.getClass();
            }
        }
        if (z) {
            if (iOException != null) {
                eventListener.getClass();
            } else {
                eventListener.getClass();
            }
        }
        return this.f12318a.m8383h(this, z2, z, iOException);
    }

    /* JADX INFO: renamed from: c */
    public final x34 m8360c(Request request, boolean z) {
        request.getClass();
        this.f12322e = z;
        RequestBody requestBody = request.f12123d;
        requestBody.getClass();
        long jContentLength = requestBody.contentLength();
        this.f12319b.getClass();
        return new RequestBodySink(this, this.f12321d.mo8404d(request, jContentLength), jContentLength);
    }

    /* JADX INFO: renamed from: d */
    public final RealConnection m8361d() {
        ExchangeCodec.Carrier carrierMo8409i = this.f12321d.mo8409i();
        RealConnection realConnection = carrierMo8409i instanceof RealConnection ? (RealConnection) carrierMo8409i : null;
        if (realConnection != null) {
            return realConnection;
        }
        C0522cg.m1953m("no connection for CONNECT tunnels");
        return null;
    }

    /* JADX INFO: renamed from: e */
    public final RealResponseBody m8362e(Response response) throws IOException {
        ExchangeCodec exchangeCodec = this.f12321d;
        try {
            String strM8240i = Response.m8240i(RtspHeaders.CONTENT_TYPE, response);
            long jMo8403c = exchangeCodec.mo8403c(response);
            return new RealResponseBody(strM8240i, jMo8403c, new ll3(new ResponseBodySource(this, exchangeCodec.mo8402b(response), jMo8403c)));
        } catch (IOException e) {
            this.f12319b.getClass();
            m8364g(e);
            throw e;
        }
    }

    /* JADX INFO: renamed from: f */
    public final Response.Builder m8363f(boolean z) throws IOException {
        try {
            Response.Builder builderMo8407g = this.f12321d.mo8407g(z);
            if (builderMo8407g == null) {
                return builderMo8407g;
            }
            builderMo8407g.f12172m = this;
            return builderMo8407g;
        } catch (IOException e) {
            this.f12319b.getClass();
            m8364g(e);
            throw e;
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m8364g(IOException iOException) {
        this.f12323f = true;
        this.f12321d.mo8409i().mo8351f(this.f12318a, iOException);
    }
}
