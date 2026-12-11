package okhttp3;

import androidx.media3.exoplayer.hls.playlist.HlsMediaPlaylist;
import java.util.LinkedHashMap;
import java.util.Map;
import okhttp3.internal._HeadersCommonKt;
import okhttp3.internal._UtilCommonKt;
import okhttp3.internal.http.HttpMethod;
import p000.C0522cg;
import p000.c93;
import p000.i10;
import p000.jh2;
import p000.n32;
import p000.nr0;
import p000.v74;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class Request {

    /* JADX INFO: renamed from: a */
    public final HttpUrl f12120a;

    /* JADX INFO: renamed from: b */
    public final String f12121b;

    /* JADX INFO: renamed from: c */
    public final Headers f12122c;

    /* JADX INFO: renamed from: d */
    public final RequestBody f12123d;

    /* JADX INFO: renamed from: e */
    public final Map f12124e;

    /* JADX INFO: renamed from: f */
    public CacheControl f12125f;

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static class Builder {

        /* JADX INFO: renamed from: a */
        public HttpUrl f12126a;

        /* JADX INFO: renamed from: d */
        public RequestBody f12129d;

        /* JADX INFO: renamed from: e */
        public Map f12130e = nr0.f11321a;

        /* JADX INFO: renamed from: b */
        public String f12127b = "GET";

        /* JADX INFO: renamed from: c */
        public Headers.Builder f12128c = new Headers.Builder();

        /* JADX INFO: renamed from: a */
        public final void m8234a(String str, String str2) {
            str2.getClass();
            Headers.Builder builder = this.f12128c;
            builder.getClass();
            _HeadersCommonKt.m8252b(str);
            _HeadersCommonKt.m8253c(str2, str);
            builder.m8212d(str);
            _HeadersCommonKt.m8251a(builder, str, str2);
        }

        /* JADX INFO: renamed from: b */
        public final void m8235b(String str, RequestBody requestBody) {
            str.getClass();
            if (str.length() <= 0) {
                C0522cg.m1952l("method.isEmpty() == true");
                return;
            }
            if (requestBody == null) {
                if (str.equals(HlsMediaPlaylist.Interstitial.CUE_TRIGGER_POST) || str.equals("PUT") || str.equals("PATCH") || str.equals("PROPPATCH") || str.equals("REPORT")) {
                    C0522cg.m1951k(n32.m7633i("method ", str, " must have a request body."));
                    return;
                }
            } else if (!HttpMethod.m8416b(str)) {
                C0522cg.m1951k(n32.m7633i("method ", str, " must not have a request body."));
                return;
            }
            this.f12127b = str;
            this.f12129d = requestBody;
        }

        /* JADX INFO: renamed from: c */
        public final void m8236c(String str) {
            str.getClass();
            HttpUrl.Companion companion = HttpUrl.Companion;
            if (v74.m10604R0(str, "ws:", true)) {
                str = "http:".concat(str.substring(3));
            } else if (v74.m10604R0(str, "wss:", true)) {
                str = "https:".concat(str.substring(4));
            }
            companion.getClass();
            HttpUrl.Builder builder = new HttpUrl.Builder();
            builder.m8223b(null, str);
            this.f12126a = builder.m8222a();
        }
    }

    public Request(Builder builder) {
        HttpUrl httpUrl = builder.f12126a;
        if (httpUrl == null) {
            C0522cg.m1953m("url == null");
            throw null;
        }
        this.f12120a = httpUrl;
        this.f12121b = builder.f12127b;
        this.f12122c = builder.f12128c.m8210b();
        this.f12123d = builder.f12129d;
        this.f12124e = jh2.m6514T(builder.f12130e);
    }

    /* JADX INFO: renamed from: a */
    public final Builder m8233a() {
        Builder builder = new Builder();
        Map linkedHashMap = nr0.f11321a;
        builder.f12130e = linkedHashMap;
        builder.f12126a = this.f12120a;
        builder.f12127b = this.f12121b;
        builder.f12129d = this.f12123d;
        Map map = this.f12124e;
        if (!map.isEmpty()) {
            linkedHashMap = new LinkedHashMap(map);
        }
        builder.f12130e = linkedHashMap;
        builder.f12128c = this.f12122c.m8205c();
        return builder;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(32);
        sb.append("Request{method=");
        sb.append(this.f12121b);
        sb.append(", url=");
        sb.append(this.f12120a);
        Headers headers = this.f12122c;
        if (headers.size() != 0) {
            sb.append(", headers=[");
            int i = 0;
            for (c93 c93Var : headers) {
                int i2 = i + 1;
                if (i < 0) {
                    i10.m4766s0();
                    throw null;
                }
                c93 c93Var2 = c93Var;
                String str = (String) c93Var2.f2126a;
                String str2 = (String) c93Var2.f2127b;
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append(str);
                sb.append(':');
                if (_UtilCommonKt.m8268m(str)) {
                    str2 = "██";
                }
                sb.append(str2);
                i = i2;
            }
            sb.append(']');
        }
        Map map = this.f12124e;
        if (!map.isEmpty()) {
            sb.append(", tags=");
            sb.append(map);
        }
        sb.append('}');
        return sb.toString();
    }
}
