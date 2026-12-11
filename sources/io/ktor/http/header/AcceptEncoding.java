package io.ktor.http.header;

import androidx.webkit.ProxyConfig;
import io.ktor.http.HeaderValueParam;
import io.ktor.http.HeaderValueWithParameters;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import p000.AbstractC2606oe;
import p000.jd1;
import p000.mr0;
import p000.nz1;
import p000.si0;
import p000.v74;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class AcceptEncoding extends HeaderValueWithParameters {
    private static final AcceptEncoding All;

    /* JADX INFO: renamed from: Br */
    private static final AcceptEncoding f7424Br;
    public static final Companion Companion = new Companion(null);
    private static final AcceptEncoding Compress;
    private static final AcceptEncoding Deflate;
    private static final AcceptEncoding Gzip;
    private static final AcceptEncoding Identity;
    private static final AcceptEncoding Zstd;
    private final String acceptEncoding;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        int i = 2;
        Gzip = new AcceptEncoding("gzip", 0 == true ? 1 : 0, i, 0 == true ? 1 : 0);
        Compress = new AcceptEncoding("compress", 0 == true ? 1 : 0, i, 0 == true ? 1 : 0);
        Deflate = new AcceptEncoding("deflate", 0 == true ? 1 : 0, i, 0 == true ? 1 : 0);
        f7424Br = new AcceptEncoding("br", 0 == true ? 1 : 0, i, 0 == true ? 1 : 0);
        Zstd = new AcceptEncoding("zstd", 0 == true ? 1 : 0, i, 0 == true ? 1 : 0);
        Identity = new AcceptEncoding("identity", 0 == true ? 1 : 0, i, 0 == true ? 1 : 0);
        All = new AcceptEncoding(ProxyConfig.MATCH_ALL_SCHEMES, 0 == true ? 1 : 0, i, 0 == true ? 1 : 0);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AcceptEncoding(String str, double d) {
        this(str, (List<HeaderValueParam>) jd1.m6413S(new HeaderValueParam("q", String.valueOf(d))));
        str.getClass();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AcceptEncoding)) {
            return false;
        }
        AcceptEncoding acceptEncoding = (AcceptEncoding) obj;
        return v74.m10599M0(this.acceptEncoding, acceptEncoding.acceptEncoding, true) && nz1.m7903b(getParameters(), acceptEncoding.getParameters());
    }

    public final String getAcceptEncoding() {
        return this.acceptEncoding;
    }

    public int hashCode() {
        String lowerCase = this.acceptEncoding.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        return (getParameters().hashCode() * 31) + lowerCase.hashCode();
    }

    public final boolean match(AcceptEncoding acceptEncoding) {
        boolean zM10599M0;
        acceptEncoding.getClass();
        if (!nz1.m7903b(acceptEncoding.acceptEncoding, ProxyConfig.MATCH_ALL_SCHEMES) && !v74.m10599M0(acceptEncoding.acceptEncoding, this.acceptEncoding, true)) {
            return false;
        }
        for (HeaderValueParam headerValueParam : acceptEncoding.getParameters()) {
            String strComponent1 = headerValueParam.component1();
            String strComponent2 = headerValueParam.component2();
            if (!nz1.m7903b(strComponent1, ProxyConfig.MATCH_ALL_SCHEMES)) {
                String strParameter = parameter(strComponent1);
                zM10599M0 = nz1.m7903b(strComponent2, ProxyConfig.MATCH_ALL_SCHEMES) ? strParameter != null : v74.m10599M0(strParameter, strComponent2, true);
            } else if (!nz1.m7903b(strComponent2, ProxyConfig.MATCH_ALL_SCHEMES)) {
                List<HeaderValueParam> parameters = getParameters();
                if (parameters == null || !parameters.isEmpty()) {
                    Iterator<T> it = parameters.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (v74.m10599M0(((HeaderValueParam) it.next()).getValue(), strComponent2, true)) {
                            }
                        }
                    }
                }
            }
            if (!zM10599M0) {
                return false;
            }
        }
        return true;
    }

    public final AcceptEncoding withQValue(double d) {
        return nz1.m7903b(String.valueOf(d), parameter("q")) ? this : new AcceptEncoding(this.acceptEncoding, d);
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        public final AcceptEncoding getAll() {
            return AcceptEncoding.All;
        }

        public final AcceptEncoding getBr() {
            return AcceptEncoding.f7424Br;
        }

        public final AcceptEncoding getCompress() {
            return AcceptEncoding.Compress;
        }

        public final AcceptEncoding getDeflate() {
            return AcceptEncoding.Deflate;
        }

        public final AcceptEncoding getGzip() {
            return AcceptEncoding.Gzip;
        }

        public final AcceptEncoding getIdentity() {
            return AcceptEncoding.Identity;
        }

        public final AcceptEncoding getZstd() {
            return AcceptEncoding.Zstd;
        }

        public final String mergeAcceptEncodings(AcceptEncoding... acceptEncodingArr) {
            acceptEncodingArr.getClass();
            return AbstractC2606oe.m8058M(acceptEncodingArr, ", ", null, 62);
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AcceptEncoding(String str, List<HeaderValueParam> list) {
        super(str, list);
        str.getClass();
        list.getClass();
        this.acceptEncoding = str;
    }

    public /* synthetic */ AcceptEncoding(String str, List list, int i, si0 si0Var) {
        this(str, (List<HeaderValueParam>) ((i & 2) != 0 ? mr0.f10746a : list));
    }
}
