package okhttp3;

import java.io.Closeable;
import okhttp3.internal.connection.Exchange;
import p000.C0522cg;
import p000.a73;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class Response implements Closeable {

    /* JADX INFO: renamed from: A */
    public final long f12144A;

    /* JADX INFO: renamed from: B */
    public final Exchange f12145B;

    /* JADX INFO: renamed from: C */
    public final TrailersSource f12146C;

    /* JADX INFO: renamed from: D */
    public CacheControl f12147D;

    /* JADX INFO: renamed from: E */
    public final boolean f12148E;

    /* JADX INFO: renamed from: a */
    public final Request f12149a;

    /* JADX INFO: renamed from: b */
    public final Protocol f12150b;

    /* JADX INFO: renamed from: c */
    public final String f12151c;

    /* JADX INFO: renamed from: d */
    public final int f12152d;

    /* JADX INFO: renamed from: e */
    public final Handshake f12153e;

    /* JADX INFO: renamed from: f */
    public final Headers f12154f;

    /* JADX INFO: renamed from: v */
    public final ResponseBody f12155v;

    /* JADX INFO: renamed from: w */
    public final Response f12156w;

    /* JADX INFO: renamed from: x */
    public final Response f12157x;

    /* JADX INFO: renamed from: y */
    public final Response f12158y;

    /* JADX INFO: renamed from: z */
    public final long f12159z;

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static class Builder {

        /* JADX INFO: renamed from: a */
        public Request f12160a;

        /* JADX INFO: renamed from: b */
        public Protocol f12161b;

        /* JADX INFO: renamed from: d */
        public String f12163d;

        /* JADX INFO: renamed from: e */
        public Handshake f12164e;

        /* JADX INFO: renamed from: h */
        public Response f12167h;

        /* JADX INFO: renamed from: i */
        public Response f12168i;

        /* JADX INFO: renamed from: j */
        public Response f12169j;

        /* JADX INFO: renamed from: k */
        public long f12170k;

        /* JADX INFO: renamed from: l */
        public long f12171l;

        /* JADX INFO: renamed from: m */
        public Exchange f12172m;

        /* JADX INFO: renamed from: c */
        public int f12162c = -1;

        /* JADX INFO: renamed from: g */
        public ResponseBody f12166g = ResponseBody.f12174a;

        /* JADX INFO: renamed from: n */
        public TrailersSource f12173n = TrailersSource.f12187a;

        /* JADX INFO: renamed from: f */
        public Headers.Builder f12165f = new Headers.Builder();

        /* JADX INFO: renamed from: b */
        public static void m8243b(String str, Response response) {
            if (response != null) {
                if (response.f12156w != null) {
                    C0522cg.m1951k(str.concat(".networkResponse != null"));
                } else if (response.f12157x != null) {
                    C0522cg.m1951k(str.concat(".cacheResponse != null"));
                } else {
                    if (response.f12158y == null) {
                        return;
                    }
                    C0522cg.m1951k(str.concat(".priorResponse != null"));
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public final Response m8244a() {
            int i = this.f12162c;
            if (i < 0) {
                a73.m200k(this.f12162c, "code < 0: ");
                return null;
            }
            Request request = this.f12160a;
            if (request == null) {
                C0522cg.m1953m("request == null");
                return null;
            }
            Protocol protocol = this.f12161b;
            if (protocol == null) {
                C0522cg.m1953m("protocol == null");
                return null;
            }
            String str = this.f12163d;
            if (str != null) {
                return new Response(request, protocol, str, i, this.f12164e, this.f12165f.m8210b(), this.f12166g, this.f12167h, this.f12168i, this.f12169j, this.f12170k, this.f12171l, this.f12172m, this.f12173n);
            }
            C0522cg.m1953m("message == null");
            return null;
        }
    }

    public Response(Request request, Protocol protocol, String str, int i, Handshake handshake, Headers headers, ResponseBody responseBody, Response response, Response response2, Response response3, long j, long j2, Exchange exchange, TrailersSource trailersSource) {
        request.getClass();
        protocol.getClass();
        str.getClass();
        responseBody.getClass();
        trailersSource.getClass();
        this.f12149a = request;
        this.f12150b = protocol;
        this.f12151c = str;
        this.f12152d = i;
        this.f12153e = handshake;
        this.f12154f = headers;
        this.f12155v = responseBody;
        this.f12156w = response;
        this.f12157x = response2;
        this.f12158y = response3;
        this.f12159z = j;
        this.f12144A = j2;
        this.f12145B = exchange;
        this.f12146C = trailersSource;
        boolean z = false;
        if (200 <= i && i < 300) {
            z = true;
        }
        this.f12148E = z;
    }

    /* JADX INFO: renamed from: i */
    public static String m8240i(String str, Response response) {
        response.getClass();
        String strM8203a = response.f12154f.m8203a(str);
        if (strM8203a == null) {
            return null;
        }
        return strM8203a;
    }

    /* JADX INFO: renamed from: b */
    public final CacheControl m8241b() {
        CacheControl cacheControl = this.f12147D;
        if (cacheControl != null) {
            return cacheControl;
        }
        CacheControl.Companion.getClass();
        CacheControl cacheControlM8179a = CacheControl.Companion.m8179a(this.f12154f);
        this.f12147D = cacheControlM8179a;
        return cacheControlM8179a;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f12155v.close();
    }

    /* JADX INFO: renamed from: o */
    public final Builder m8242o() {
        Builder builder = new Builder();
        builder.f12162c = -1;
        builder.f12166g = ResponseBody.f12174a;
        builder.f12173n = TrailersSource.f12187a;
        builder.f12160a = this.f12149a;
        builder.f12161b = this.f12150b;
        builder.f12162c = this.f12152d;
        builder.f12163d = this.f12151c;
        builder.f12164e = this.f12153e;
        builder.f12165f = this.f12154f.m8205c();
        builder.f12166g = this.f12155v;
        builder.f12167h = this.f12156w;
        builder.f12168i = this.f12157x;
        builder.f12169j = this.f12158y;
        builder.f12170k = this.f12159z;
        builder.f12171l = this.f12144A;
        builder.f12172m = this.f12145B;
        builder.f12173n = this.f12146C;
        return builder;
    }

    public final String toString() {
        return "Response{protocol=" + this.f12150b + ", code=" + this.f12152d + ", message=" + this.f12151c + ", url=" + this.f12149a.f12120a + '}';
    }
}
