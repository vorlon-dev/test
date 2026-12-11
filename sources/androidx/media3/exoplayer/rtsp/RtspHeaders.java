package androidx.media3.exoplayer.rtsp;

import androidx.media3.common.util.Util;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p000.AbstractC3062yw;
import p000.ar1;
import p000.dc0;
import p000.ir1;
import p000.jr1;
import p000.kr1;
import p000.q65;
import p000.y30;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
final class RtspHeaders {
    public static final String ACCEPT = "Accept";
    public static final String ALLOW = "Allow";
    public static final String AUTHORIZATION = "Authorization";
    public static final String BANDWIDTH = "Bandwidth";
    public static final String BLOCKSIZE = "Blocksize";
    public static final String CACHE_CONTROL = "Cache-Control";
    public static final String CONNECTION = "Connection";
    public static final String CONTENT_BASE = "Content-Base";
    public static final String CONTENT_ENCODING = "Content-Encoding";
    public static final String CONTENT_LANGUAGE = "Content-Language";
    public static final String CONTENT_LENGTH = "Content-Length";
    public static final String CONTENT_LOCATION = "Content-Location";
    public static final String CONTENT_TYPE = "Content-Type";
    public static final String CSEQ = "CSeq";
    public static final String DATE = "Date";
    public static final RtspHeaders EMPTY = new Builder().build();
    public static final String EXPIRES = "Expires";
    public static final String LOCATION = "Location";
    public static final String PROXY_AUTHENTICATE = "Proxy-Authenticate";
    public static final String PROXY_REQUIRE = "Proxy-Require";
    public static final String PUBLIC = "Public";
    public static final String RANGE = "Range";
    public static final String RTCP_INTERVAL = "RTCP-Interval";
    public static final String RTP_INFO = "RTP-Info";
    public static final String SCALE = "Scale";
    public static final String SESSION = "Session";
    public static final String SPEED = "Speed";
    public static final String SUPPORTED = "Supported";
    public static final String TIMESTAMP = "Timestamp";
    public static final String TRANSPORT = "Transport";
    public static final String USER_AGENT = "User-Agent";
    public static final String VIA = "Via";
    public static final String WWW_AUTHENTICATE = "WWW-Authenticate";
    private final kr1 namesAndValues;

    private RtspHeaders(Builder builder) {
        this.namesAndValues = builder.namesAndValuesBuilder.m6573a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String convertToStandardHeaderName(String str) {
        if (AbstractC3062yw.m11778g(str, ACCEPT)) {
            return ACCEPT;
        }
        if (AbstractC3062yw.m11778g(str, ALLOW)) {
            return ALLOW;
        }
        if (AbstractC3062yw.m11778g(str, AUTHORIZATION)) {
            return AUTHORIZATION;
        }
        if (AbstractC3062yw.m11778g(str, BANDWIDTH)) {
            return BANDWIDTH;
        }
        if (AbstractC3062yw.m11778g(str, BLOCKSIZE)) {
            return BLOCKSIZE;
        }
        if (AbstractC3062yw.m11778g(str, CACHE_CONTROL)) {
            return CACHE_CONTROL;
        }
        if (AbstractC3062yw.m11778g(str, CONNECTION)) {
            return CONNECTION;
        }
        if (AbstractC3062yw.m11778g(str, CONTENT_BASE)) {
            return CONTENT_BASE;
        }
        if (AbstractC3062yw.m11778g(str, CONTENT_ENCODING)) {
            return CONTENT_ENCODING;
        }
        if (AbstractC3062yw.m11778g(str, CONTENT_LANGUAGE)) {
            return CONTENT_LANGUAGE;
        }
        if (AbstractC3062yw.m11778g(str, CONTENT_LENGTH)) {
            return CONTENT_LENGTH;
        }
        if (AbstractC3062yw.m11778g(str, CONTENT_LOCATION)) {
            return CONTENT_LOCATION;
        }
        if (AbstractC3062yw.m11778g(str, CONTENT_TYPE)) {
            return CONTENT_TYPE;
        }
        if (AbstractC3062yw.m11778g(str, CSEQ)) {
            return CSEQ;
        }
        if (AbstractC3062yw.m11778g(str, DATE)) {
            return DATE;
        }
        if (AbstractC3062yw.m11778g(str, EXPIRES)) {
            return EXPIRES;
        }
        if (AbstractC3062yw.m11778g(str, LOCATION)) {
            return LOCATION;
        }
        if (AbstractC3062yw.m11778g(str, PROXY_AUTHENTICATE)) {
            return PROXY_AUTHENTICATE;
        }
        if (AbstractC3062yw.m11778g(str, PROXY_REQUIRE)) {
            return PROXY_REQUIRE;
        }
        if (AbstractC3062yw.m11778g(str, PUBLIC)) {
            return PUBLIC;
        }
        if (AbstractC3062yw.m11778g(str, RANGE)) {
            return RANGE;
        }
        if (AbstractC3062yw.m11778g(str, RTP_INFO)) {
            return RTP_INFO;
        }
        if (AbstractC3062yw.m11778g(str, RTCP_INTERVAL)) {
            return RTCP_INTERVAL;
        }
        if (AbstractC3062yw.m11778g(str, SCALE)) {
            return SCALE;
        }
        if (AbstractC3062yw.m11778g(str, SESSION)) {
            return SESSION;
        }
        if (AbstractC3062yw.m11778g(str, SPEED)) {
            return SPEED;
        }
        if (AbstractC3062yw.m11778g(str, SUPPORTED)) {
            return SUPPORTED;
        }
        if (AbstractC3062yw.m11778g(str, TIMESTAMP)) {
            return TIMESTAMP;
        }
        if (AbstractC3062yw.m11778g(str, TRANSPORT)) {
            return TRANSPORT;
        }
        if (AbstractC3062yw.m11778g(str, USER_AGENT)) {
            return USER_AGENT;
        }
        if (AbstractC3062yw.m11778g(str, VIA)) {
            return VIA;
        }
        return AbstractC3062yw.m11778g(str, WWW_AUTHENTICATE) ? WWW_AUTHENTICATE : str;
    }

    public kr1 asMultiMap() {
        return this.namesAndValues;
    }

    public Builder buildUpon() {
        jr1 jr1Var = new jr1();
        for (Map.Entry entry : this.namesAndValues.mo6904a().entrySet()) {
            Object key = entry.getKey();
            Iterable iterable = (Iterable) entry.getValue();
            if (key == null) {
                StringBuilder sb = new StringBuilder("null key in entry: null=");
                Iterator it = iterable.iterator();
                StringBuilder sb2 = new StringBuilder("[");
                boolean z = true;
                while (it.hasNext()) {
                    if (!z) {
                        sb2.append(", ");
                    }
                    sb2.append(it.next());
                    z = false;
                }
                sb2.append(']');
                sb.append(sb2.toString());
                throw new NullPointerException(sb.toString());
            }
            Iterator it2 = iterable.iterator();
            if (it2.hasNext()) {
                y30 y30VarM11467a = jr1Var.f8630a;
                if (y30VarM11467a == null) {
                    y30VarM11467a = y30.m11467a();
                    jr1Var.f8630a = y30VarM11467a;
                }
                ar1 ar1VarM5733j = (ar1) y30VarM11467a.get(key);
                if (ar1VarM5733j == null) {
                    ar1VarM5733j = ir1.m5733j(iterable instanceof Collection ? Math.max(4, ((Collection) iterable).size()) : 4);
                    y30 y30VarM11467a2 = jr1Var.f8630a;
                    if (y30VarM11467a2 == null) {
                        y30VarM11467a2 = y30.m11467a();
                        jr1Var.f8630a = y30VarM11467a2;
                    }
                    y30VarM11467a2.put(key, ar1VarM5733j);
                }
                while (it2.hasNext()) {
                    Object next = it2.next();
                    dc0.m2969J(key, next);
                    ar1VarM5733j.mo1211a(next);
                }
            }
        }
        return new Builder(jr1Var);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RtspHeaders) {
            return this.namesAndValues.equals(((RtspHeaders) obj).namesAndValues);
        }
        return false;
    }

    public String get(String str) {
        ir1 ir1VarValues = values(str);
        if (ir1VarValues.isEmpty()) {
            return null;
        }
        return (String) q65.m9086n(ir1VarValues);
    }

    public int hashCode() {
        return this.namesAndValues.hashCode();
    }

    public ir1 values(String str) {
        return this.namesAndValues.get(convertToStandardHeaderName(str));
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Builder {
        private final jr1 namesAndValuesBuilder;

        public Builder(String str, String str2, int i) {
            this();
            add(RtspHeaders.USER_AGENT, str);
            add(RtspHeaders.CSEQ, String.valueOf(i));
            if (str2 != null) {
                add(RtspHeaders.SESSION, str2);
            }
        }

        public Builder add(String str, String str2) {
            this.namesAndValuesBuilder.m6574b(RtspHeaders.convertToStandardHeaderName(str.trim()), str2.trim());
            return this;
        }

        public Builder addAll(Map<String, String> map) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                add(entry.getKey(), entry.getValue());
            }
            return this;
        }

        public RtspHeaders build() {
            return new RtspHeaders(this);
        }

        public Builder() {
            this.namesAndValuesBuilder = new jr1();
        }

        private Builder(jr1 jr1Var) {
            this.namesAndValuesBuilder = jr1Var;
        }

        public Builder addAll(List<String> list) {
            for (int i = 0; i < list.size(); i++) {
                String[] strArrSplitAtFirst = Util.splitAtFirst(list.get(i), ":\\s?");
                if (strArrSplitAtFirst.length == 2) {
                    add(strArrSplitAtFirst[0], strArrSplitAtFirst[1]);
                }
            }
            return this;
        }
    }
}
