package okhttp3;

import androidx.media3.exoplayer.rtsp.RtspHeaders;
import androidx.webkit.ProxyConfig;
import java.io.Closeable;
import java.io.File;
import java.io.Flushable;
import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import kotlin.Unit;
import okhttp3.internal._HeadersCommonKt;
import okhttp3.internal._UtilCommonKt;
import okhttp3.internal._UtilJvmKt;
import okhttp3.internal.cache.CacheRequest;
import okhttp3.internal.cache.DiskLruCache;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.http.HttpMethod;
import okhttp3.internal.http.StatusLine;
import okhttp3.internal.platform.Platform;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
import p000.AbstractC2606oe;
import p000.AbstractC3062yw;
import p000.C1331du;
import p000.C1545hu;
import p000.C2671ps;
import p000.C2714qs;
import p000.InterfaceC0444at;
import p000.ca3;
import p000.da3;
import p000.g61;
import p000.gu0;
import p000.h44;
import p000.h61;
import p000.kl3;
import p000.ll3;
import p000.mr0;
import p000.mz0;
import p000.o74;
import p000.pr0;
import p000.sf1;
import p000.v32;
import p000.x34;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class Cache implements Closeable, Flushable {
    public static final Companion Companion = new Companion();

    /* JADX INFO: renamed from: a */
    public final DiskLruCache f11916a;

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class CacheResponseBody extends ResponseBody {

        /* JADX INFO: renamed from: b */
        public final DiskLruCache.Snapshot f11917b;

        /* JADX INFO: renamed from: c */
        public final String f11918c;

        /* JADX INFO: renamed from: d */
        public final String f11919d;

        /* JADX INFO: renamed from: e */
        public final ll3 f11920e;

        public CacheResponseBody(DiskLruCache.Snapshot snapshot, String str, String str2) {
            this.f11917b = snapshot;
            this.f11918c = str;
            this.f11919d = str2;
            this.f11920e = new ll3(new h61((h44) snapshot.f12257c.get(1)) { // from class: okhttp3.Cache.CacheResponseBody.1
                @Override // p000.h61, java.io.Closeable, java.lang.AutoCloseable
                public final void close() {
                    this.f11917b.close();
                    super.close();
                }
            });
        }

        @Override // okhttp3.ResponseBody
        /* JADX INFO: renamed from: b */
        public final long mo8168b() {
            String str = this.f11919d;
            if (str == null) {
                return -1L;
            }
            byte[] bArr = _UtilCommonKt.f12192a;
            try {
                return Long.parseLong(str);
            } catch (NumberFormatException unused) {
                return -1L;
            }
        }

        @Override // okhttp3.ResponseBody
        /* JADX INFO: renamed from: i */
        public final MediaType mo8169i() {
            String str = this.f11918c;
            if (str != null) {
                MediaType.Companion.getClass();
                try {
                    return MediaType.Companion.m8228a(str);
                } catch (IllegalArgumentException unused) {
                }
            }
            return null;
        }

        @Override // okhttp3.ResponseBody
        /* JADX INFO: renamed from: o */
        public final InterfaceC0444at mo8170o() {
            return this.f11920e;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        /* JADX INFO: renamed from: a */
        public static String m8171a(HttpUrl httpUrl) {
            httpUrl.getClass();
            C1331du c1331du = C1545hu.Companion;
            String str = httpUrl.f12031h;
            c1331du.getClass();
            return C1331du.m3192c(str).mo3212c("MD5").mo3214e();
        }

        /* JADX INFO: renamed from: b */
        public static int m8172b(ll3 ll3Var) throws IOException {
            try {
                C2714qs c2714qs = ll3Var.f10045b;
                ll3Var.mo1223d(1L);
                long j = 0;
                while (true) {
                    long j2 = j + 1;
                    if (!ll3Var.request(j2)) {
                        break;
                    }
                    byte bM9347z = c2714qs.m9347z(j);
                    if ((bM9347z >= 48 && bM9347z <= 57) || (j == 0 && bM9347z == 45)) {
                        j = j2;
                    }
                    if (j != 0) {
                        break;
                    }
                    AbstractC2606oe.m8084g(16);
                    String string = Integer.toString(bM9347z, 16);
                    string.getClass();
                    throw new NumberFormatException("Expected a digit or '-' but was 0x".concat(string));
                }
                long jM9329U = c2714qs.m9329U();
                String strMo1225j = ll3Var.mo1225j(Long.MAX_VALUE);
                if (jM9329U >= 0 && jM9329U <= 2147483647L && strMo1225j.length() <= 0) {
                    return (int) jM9329U;
                }
                throw new IOException("expected an int but was \"" + jM9329U + strMo1225j + '\"');
            } catch (NumberFormatException e) {
                gu0.m4318i(e.getMessage());
                return 0;
            }
        }

        /* JADX INFO: renamed from: c */
        public static Set m8173c(Headers headers) {
            int size = headers.size();
            TreeSet treeSet = null;
            for (int i = 0; i < size; i++) {
                if ("Vary".equalsIgnoreCase(headers.m8204b(i))) {
                    String strM8207e = headers.m8207e(i);
                    if (treeSet == null) {
                        Comparator comparator = String.CASE_INSENSITIVE_ORDER;
                        comparator.getClass();
                        treeSet = new TreeSet(comparator);
                    }
                    Iterator it = o74.m8002w1(strM8207e, new char[]{','}).iterator();
                    while (it.hasNext()) {
                        treeSet.add(o74.m7974G1((String) it.next()).toString());
                    }
                }
            }
            return treeSet == null ? pr0.f13592a : treeSet;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public final class RealCacheRequest implements CacheRequest {

        /* JADX INFO: renamed from: a */
        public final DiskLruCache.Editor f11934a;

        /* JADX INFO: renamed from: b */
        public final x34 f11935b;

        /* JADX INFO: renamed from: c */
        public final C26141 f11936c;

        /* JADX INFO: renamed from: d */
        public boolean f11937d;

        /* JADX WARN: Type inference failed for: r0v1, types: [okhttp3.Cache$RealCacheRequest$1] */
        public RealCacheRequest(DiskLruCache.Editor editor) {
            this.f11934a = editor;
            x34 x34VarM8304d = editor.m8304d(1);
            this.f11935b = x34VarM8304d;
            this.f11936c = new g61(x34VarM8304d) { // from class: okhttp3.Cache.RealCacheRequest.1
                @Override // p000.g61, p000.x34, java.io.Closeable, java.lang.AutoCloseable
                public final void close() {
                    Cache cache = cache;
                    RealCacheRequest realCacheRequest = this;
                    synchronized (cache) {
                        if (realCacheRequest.f11937d) {
                            return;
                        }
                        realCacheRequest.f11937d = true;
                        super.close();
                        this.f11934a.m8302b();
                    }
                }
            };
        }

        @Override // okhttp3.internal.cache.CacheRequest
        /* JADX INFO: renamed from: a */
        public final void mo8177a() {
            synchronized (Cache.this) {
                if (this.f11937d) {
                    return;
                }
                this.f11937d = true;
                _UtilCommonKt.m8257b(this.f11935b);
                try {
                    this.f11934a.m8301a();
                } catch (IOException unused) {
                }
            }
        }

        @Override // okhttp3.internal.cache.CacheRequest
        /* JADX INFO: renamed from: b */
        public final C26141 mo8178b() {
            return this.f11936c;
        }
    }

    public Cache(File file) {
        v32 v32Var = mz0.f10890a;
        da3 da3VarM1891b = ca3.m1891b(da3.Companion, file);
        v32Var.getClass();
        TaskRunner taskRunner = TaskRunner.f12275A;
        taskRunner.getClass();
        this.f11916a = new DiskLruCache(v32Var, da3VarM1891b, taskRunner);
    }

    /* JADX INFO: renamed from: p */
    public static void m8164p(Response response, Response response2) throws Throwable {
        DiskLruCache.Editor editorM8298o;
        response.getClass();
        Entry entry = new Entry(response2);
        ResponseBody responseBody = response.f12155v;
        responseBody.getClass();
        DiskLruCache.Snapshot snapshot = ((CacheResponseBody) responseBody).f11917b;
        try {
            editorM8298o = snapshot.f12258d.m8298o(snapshot.f12256b, snapshot.f12255a);
            if (editorM8298o == null) {
                return;
            }
            try {
                entry.m8176c(editorM8298o);
                editorM8298o.m8302b();
            } catch (IOException unused) {
                if (editorM8298o != null) {
                    try {
                        editorM8298o.m8301a();
                    } catch (IOException unused2) {
                    }
                }
            }
        } catch (IOException unused3) {
            editorM8298o = null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final Response m8165b(Request request) {
        Companion companion = Companion;
        HttpUrl httpUrl = request.f12120a;
        companion.getClass();
        try {
            DiskLruCache.Snapshot snapshotM8299p = this.f11916a.m8299p(Companion.m8171a(httpUrl));
            if (snapshotM8299p != null) {
                try {
                    Entry entry = new Entry((h44) snapshotM8299p.f12257c.get(0));
                    String str = entry.f11926c;
                    Headers headers = entry.f11925b;
                    HttpUrl httpUrl2 = entry.f11924a;
                    Headers headers2 = entry.f11930g;
                    String strM8203a = headers2.m8203a(RtspHeaders.CONTENT_TYPE);
                    String strM8203a2 = headers2.m8203a(RtspHeaders.CONTENT_LENGTH);
                    httpUrl2.getClass();
                    headers.getClass();
                    str.getClass();
                    Request.Builder builder = new Request.Builder();
                    builder.f12126a = httpUrl2;
                    builder.f12128c = headers.m8205c();
                    builder.m8235b(!str.equals(WebViewProviderFactoryBoundaryInterface.MULTI_COOKIE_VALUE_SEPARATOR) ? str : "GET", null);
                    Request request2 = new Request(builder);
                    Response.Builder builder2 = new Response.Builder();
                    builder2.f12160a = request2;
                    Protocol protocol = entry.f11927d;
                    protocol.getClass();
                    builder2.f12161b = protocol;
                    builder2.f12162c = entry.f11928e;
                    String str2 = entry.f11929f;
                    str2.getClass();
                    builder2.f12163d = str2;
                    builder2.f12165f = headers2.m8205c();
                    builder2.f12166g = new CacheResponseBody(snapshotM8299p, strM8203a, strM8203a2);
                    builder2.f12164e = entry.f11931h;
                    builder2.f12170k = entry.f11932i;
                    builder2.f12171l = entry.f11933j;
                    Response responseM8244a = builder2.m8244a();
                    if (httpUrl2.equals(httpUrl) && str.equals(request.f12121b)) {
                        Set<String> setM8173c = Companion.m8173c(responseM8244a.f12154f);
                        if (!setM8173c.isEmpty()) {
                            for (String str3 : setM8173c) {
                                if (!headers.m8208f(str3).equals(request.f12122c.m8208f(str3))) {
                                }
                            }
                        }
                        return responseM8244a;
                    }
                    _UtilCommonKt.m8257b(responseM8244a.f12155v);
                    return null;
                } catch (IOException unused) {
                    _UtilCommonKt.m8257b(snapshotM8299p);
                }
            }
        } catch (IOException unused2) {
        }
        return null;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f11916a.close();
    }

    @Override // java.io.Flushable
    public final void flush() {
        this.f11916a.flush();
    }

    /* JADX INFO: renamed from: i */
    public final CacheRequest m8166i(Response response) throws Throwable {
        DiskLruCache.Editor editorM8298o;
        Request request = response.f12149a;
        String str = request.f12121b;
        if (HttpMethod.m8415a(str)) {
            try {
                m8167o(request);
            } catch (IOException unused) {
            }
            return null;
        }
        if (str.equals("GET")) {
            Companion.getClass();
            if (!Companion.m8173c(response.f12154f).contains(ProxyConfig.MATCH_ALL_SCHEMES)) {
                Entry entry = new Entry(response);
                try {
                    DiskLruCache diskLruCache = this.f11916a;
                    String strM8171a = Companion.m8171a(request.f12120a);
                    DiskLruCache.Companion companion = DiskLruCache.Companion;
                    editorM8298o = diskLruCache.m8298o(-1L, strM8171a);
                    if (editorM8298o != null) {
                        try {
                            entry.m8176c(editorM8298o);
                            return new RealCacheRequest(editorM8298o);
                        } catch (IOException unused2) {
                            if (editorM8298o != null) {
                                try {
                                    editorM8298o.m8301a();
                                } catch (IOException unused3) {
                                }
                            }
                            return null;
                        }
                    }
                } catch (IOException unused4) {
                    editorM8298o = null;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: o */
    public final void m8167o(Request request) {
        request.getClass();
        DiskLruCache diskLruCache = this.f11916a;
        Companion companion = Companion;
        HttpUrl httpUrl = request.f12120a;
        companion.getClass();
        String strM8171a = Companion.m8171a(httpUrl);
        synchronized (diskLruCache) {
            strM8171a.getClass();
            diskLruCache.m8300z();
            diskLruCache.m8296b();
            DiskLruCache.m8287Y(strM8171a);
            DiskLruCache.Entry entry = (DiskLruCache.Entry) diskLruCache.f12235x.get(strM8171a);
            if (entry == null) {
                return;
            }
            diskLruCache.m8294W(entry);
            if (diskLruCache.f12233v <= diskLruCache.f12229c) {
                diskLruCache.f12222D = false;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Entry {
        public static final Companion Companion = new Companion();

        /* JADX INFO: renamed from: k */
        public static final String f11922k;

        /* JADX INFO: renamed from: l */
        public static final String f11923l;

        /* JADX INFO: renamed from: a */
        public final HttpUrl f11924a;

        /* JADX INFO: renamed from: b */
        public final Headers f11925b;

        /* JADX INFO: renamed from: c */
        public final String f11926c;

        /* JADX INFO: renamed from: d */
        public final Protocol f11927d;

        /* JADX INFO: renamed from: e */
        public final int f11928e;

        /* JADX INFO: renamed from: f */
        public final String f11929f;

        /* JADX INFO: renamed from: g */
        public final Headers f11930g;

        /* JADX INFO: renamed from: h */
        public final Handshake f11931h;

        /* JADX INFO: renamed from: i */
        public final long f11932i;

        /* JADX INFO: renamed from: j */
        public final long f11933j;

        /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
        public static final class Companion {
        }

        static {
            Platform.Companion companion = Platform.Companion;
            companion.getClass();
            Platform.f12639a.getClass();
            f11922k = "OkHttp-Sent-Millis";
            companion.getClass();
            Platform.f12639a.getClass();
            f11923l = "OkHttp-Received-Millis";
        }

        public Entry(h44 h44Var) throws IOException {
            HttpUrl httpUrlM8222a;
            TlsVersion tlsVersionM8246a;
            h44Var.getClass();
            try {
                ll3 ll3Var = new ll3(h44Var);
                String strMo1225j = ll3Var.mo1225j(Long.MAX_VALUE);
                HttpUrl.Companion.getClass();
                try {
                    HttpUrl.Builder builder = new HttpUrl.Builder();
                    builder.m8223b(null, strMo1225j);
                    httpUrlM8222a = builder.m8222a();
                } catch (IllegalArgumentException unused) {
                    httpUrlM8222a = null;
                }
                if (httpUrlM8222a == null) {
                    IOException iOException = new IOException("Cache corruption for ".concat(strMo1225j));
                    Platform.Companion.getClass();
                    Platform.f12639a.mo8498j("cache corruption", iOException, 5);
                    throw iOException;
                }
                this.f11924a = httpUrlM8222a;
                this.f11926c = ll3Var.mo1225j(Long.MAX_VALUE);
                Headers.Builder builder2 = new Headers.Builder();
                Cache.Companion.getClass();
                int iM8172b = Companion.m8172b(ll3Var);
                for (int i = 0; i < iM8172b; i++) {
                    builder2.m8209a(ll3Var.mo1225j(Long.MAX_VALUE));
                }
                this.f11925b = builder2.m8210b();
                StatusLine.Companion companion = StatusLine.Companion;
                String strMo1225j2 = ll3Var.mo1225j(Long.MAX_VALUE);
                companion.getClass();
                StatusLine statusLineM8423a = StatusLine.Companion.m8423a(strMo1225j2);
                this.f11927d = statusLineM8423a.f12450a;
                this.f11928e = statusLineM8423a.f12451b;
                this.f11929f = statusLineM8423a.f12452c;
                Headers.Builder builder3 = new Headers.Builder();
                Cache.Companion.getClass();
                int iM8172b2 = Companion.m8172b(ll3Var);
                for (int i2 = 0; i2 < iM8172b2; i2++) {
                    builder3.m8209a(ll3Var.mo1225j(Long.MAX_VALUE));
                }
                String str = f11922k;
                String strM8211c = builder3.m8211c(str);
                String str2 = f11923l;
                String strM8211c2 = builder3.m8211c(str2);
                builder3.m8212d(str);
                builder3.m8212d(str2);
                this.f11932i = strM8211c != null ? Long.parseLong(strM8211c) : 0L;
                this.f11933j = strM8211c2 != null ? Long.parseLong(strM8211c2) : 0L;
                this.f11930g = builder3.m8210b();
                if (this.f11924a.m8218f()) {
                    String strMo1225j3 = ll3Var.mo1225j(Long.MAX_VALUE);
                    if (strMo1225j3.length() > 0) {
                        throw new IOException("expected \"\" but was \"" + strMo1225j3 + '\"');
                    }
                    CipherSuite cipherSuiteM8182b = CipherSuite.Companion.m8182b(ll3Var.mo1225j(Long.MAX_VALUE));
                    List listM8174a = m8174a(ll3Var);
                    List listM8174a2 = m8174a(ll3Var);
                    if (ll3Var.mo1224e()) {
                        tlsVersionM8246a = TlsVersion.SSL_3_0;
                    } else {
                        TlsVersion.Companion companion2 = TlsVersion.Companion;
                        String strMo1225j4 = ll3Var.mo1225j(Long.MAX_VALUE);
                        companion2.getClass();
                        tlsVersionM8246a = TlsVersion.Companion.m8246a(strMo1225j4);
                    }
                    Handshake.Companion.getClass();
                    this.f11931h = new Handshake(tlsVersionM8246a, cipherSuiteM8182b, _UtilJvmKt.m8282j(listM8174a2), new sf1(0, _UtilJvmKt.m8282j(listM8174a)));
                } else {
                    this.f11931h = null;
                }
                Unit unit = Unit.INSTANCE;
                h44Var.close();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC3062yw.m11776e(h44Var, th);
                    throw th2;
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public static List m8174a(ll3 ll3Var) throws IOException {
            Cache.Companion.getClass();
            int iM8172b = Companion.m8172b(ll3Var);
            if (iM8172b == -1) {
                return mr0.f10746a;
            }
            try {
                CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
                ArrayList arrayList = new ArrayList(iM8172b);
                for (int i = 0; i < iM8172b; i++) {
                    String strMo1225j = ll3Var.mo1225j(Long.MAX_VALUE);
                    C2714qs c2714qs = new C2714qs();
                    C1545hu.Companion.getClass();
                    C1545hu c1545huM3190a = C1331du.m3190a(strMo1225j);
                    if (c1545huM3190a == null) {
                        throw new IOException("Corrupt certificate in cache entry");
                    }
                    c2714qs.m9336b0(c1545huM3190a);
                    arrayList.add(certificateFactory.generateCertificate(new C2671ps(c2714qs, 0)));
                }
                return arrayList;
            } catch (CertificateException e) {
                gu0.m4318i(e.getMessage());
                return null;
            }
        }

        /* JADX INFO: renamed from: b */
        public static void m8175b(kl3 kl3Var, List list) throws IOException {
            try {
                kl3Var.mo6864y(list.size());
                kl3Var.writeByte(10);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    byte[] encoded = ((Certificate) it.next()).getEncoded();
                    C1331du c1331du = C1545hu.Companion;
                    encoded.getClass();
                    kl3Var.mo6862m(C1331du.m3194e(c1331du, encoded).mo3211a());
                    kl3Var.writeByte(10);
                }
            } catch (CertificateEncodingException e) {
                gu0.m4318i(e.getMessage());
            }
        }

        /* JADX INFO: renamed from: c */
        public final void m8176c(DiskLruCache.Editor editor) throws Throwable {
            HttpUrl httpUrl = this.f11924a;
            Handshake handshake = this.f11931h;
            Headers headers = this.f11930g;
            Headers headers2 = this.f11925b;
            kl3 kl3Var = new kl3(editor.m8304d(0));
            try {
                kl3Var.mo6862m(httpUrl.f12031h);
                kl3Var.writeByte(10);
                kl3Var.mo6862m(this.f11926c);
                kl3Var.writeByte(10);
                kl3Var.mo6864y(headers2.size());
                kl3Var.writeByte(10);
                int size = headers2.size();
                for (int i = 0; i < size; i++) {
                    kl3Var.mo6862m(headers2.m8204b(i));
                    kl3Var.mo6862m(": ");
                    kl3Var.mo6862m(headers2.m8207e(i));
                    kl3Var.writeByte(10);
                }
                kl3Var.mo6862m(new StatusLine(this.f11927d, this.f11928e, this.f11929f).toString());
                kl3Var.writeByte(10);
                kl3Var.mo6864y(headers.size() + 2);
                kl3Var.writeByte(10);
                int size2 = headers.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    kl3Var.mo6862m(headers.m8204b(i2));
                    kl3Var.mo6862m(": ");
                    kl3Var.mo6862m(headers.m8207e(i2));
                    kl3Var.writeByte(10);
                }
                kl3Var.mo6862m(f11922k);
                kl3Var.mo6862m(": ");
                kl3Var.mo6864y(this.f11932i);
                kl3Var.writeByte(10);
                kl3Var.mo6862m(f11923l);
                kl3Var.mo6862m(": ");
                kl3Var.mo6864y(this.f11933j);
                kl3Var.writeByte(10);
                if (httpUrl.m8218f()) {
                    kl3Var.writeByte(10);
                    handshake.getClass();
                    kl3Var.mo6862m(handshake.f12018b.f11979a);
                    kl3Var.writeByte(10);
                    m8175b(kl3Var, handshake.m8201a());
                    m8175b(kl3Var, handshake.f12019c);
                    kl3Var.mo6862m(handshake.f12017a.f12186a);
                    kl3Var.writeByte(10);
                }
                Unit unit = Unit.INSTANCE;
                kl3Var.close();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC3062yw.m11776e(kl3Var, th);
                    throw th2;
                }
            }
        }

        public Entry(Response response) {
            Headers headersM8210b;
            Request request = response.f12149a;
            this.f11924a = request.f12120a;
            Cache.Companion.getClass();
            Response response2 = response.f12156w;
            response2.getClass();
            Headers headers = response2.f12149a.f12122c;
            Headers headers2 = response.f12154f;
            Set setM8173c = Companion.m8173c(headers2);
            if (setM8173c.isEmpty()) {
                headersM8210b = Headers.f12021b;
            } else {
                Headers.Builder builder = new Headers.Builder();
                int size = headers.size();
                for (int i = 0; i < size; i++) {
                    String strM8204b = headers.m8204b(i);
                    if (setM8173c.contains(strM8204b)) {
                        String strM8207e = headers.m8207e(i);
                        _HeadersCommonKt.m8252b(strM8204b);
                        _HeadersCommonKt.m8253c(strM8207e, strM8204b);
                        _HeadersCommonKt.m8251a(builder, strM8204b, strM8207e);
                    }
                }
                headersM8210b = builder.m8210b();
            }
            this.f11925b = headersM8210b;
            this.f11926c = request.f12121b;
            this.f11927d = response.f12150b;
            this.f11928e = response.f12152d;
            this.f11929f = response.f12151c;
            this.f11930g = headers2;
            this.f11931h = response.f12153e;
            this.f11932i = response.f12159z;
            this.f11933j = response.f12144A;
        }
    }
}
