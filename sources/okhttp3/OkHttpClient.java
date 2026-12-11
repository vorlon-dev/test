package okhttp3;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import androidx.media3.exoplayer.rtsp.RtspHeaders;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.Unit;
import okhttp3.Call;
import okhttp3.Headers;
import okhttp3.Response;
import okhttp3.internal._UtilCommonKt;
import okhttp3.internal._UtilJvmKt;
import okhttp3.internal.concurrent.TaskQueue;
import okhttp3.internal.concurrent.TaskQueue$schedule$2;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.connection.Exchange;
import okhttp3.internal.connection.RealCall;
import okhttp3.internal.connection.RealConnection;
import okhttp3.internal.connection.RealConnection$newWebSocketStreams$1;
import okhttp3.internal.connection.RouteDatabase;
import okhttp3.internal.http.ExchangeCodec;
import okhttp3.internal.p011ws.RealWebSocket;
import okhttp3.internal.platform.Platform;
import okhttp3.internal.proxy.NullProxySelector;
import okhttp3.internal.tls.CertificateChainCleaner;
import okhttp3.internal.tls.OkHostnameVerifier;
import okhttp3.internal.ws.RealWebSocket.WriterTask;
import p000.C0522cg;
import p000.a34;
import p000.a73;
import p000.ey1;
import p000.h10;
import p000.nz1;
import p000.o74;
import p000.pi1;
import p000.v74;
import p000.xh2;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class OkHttpClient implements Call.Factory, WebSocket.Factory {
    public static final Companion Companion = new Companion();

    /* JADX INFO: renamed from: F */
    public static final List f12047F = _UtilJvmKt.m8283k(new Protocol[]{Protocol.HTTP_2, Protocol.HTTP_1_1});

    /* JADX INFO: renamed from: G */
    public static final List f12048G = _UtilJvmKt.m8283k(new ConnectionSpec[]{ConnectionSpec.f11983g, ConnectionSpec.f11984h});

    /* JADX INFO: renamed from: A */
    public final int f12049A;

    /* JADX INFO: renamed from: B */
    public final long f12050B;

    /* JADX INFO: renamed from: C */
    public final RouteDatabase f12051C;

    /* JADX INFO: renamed from: D */
    public final TaskRunner f12052D;

    /* JADX INFO: renamed from: E */
    public final ConnectionPool f12053E;

    /* JADX INFO: renamed from: a */
    public final Dispatcher f12054a;

    /* JADX INFO: renamed from: b */
    public final List f12055b;

    /* JADX INFO: renamed from: c */
    public final List f12056c;

    /* JADX INFO: renamed from: d */
    public final a34 f12057d;

    /* JADX INFO: renamed from: e */
    public final boolean f12058e;

    /* JADX INFO: renamed from: f */
    public final boolean f12059f;

    /* JADX INFO: renamed from: g */
    public final Authenticator f12060g;

    /* JADX INFO: renamed from: h */
    public final boolean f12061h;

    /* JADX INFO: renamed from: i */
    public final boolean f12062i;

    /* JADX INFO: renamed from: j */
    public final CookieJar f12063j;

    /* JADX INFO: renamed from: k */
    public final Cache f12064k;

    /* JADX INFO: renamed from: l */
    public final Dns f12065l;

    /* JADX INFO: renamed from: m */
    public final Proxy f12066m;

    /* JADX INFO: renamed from: n */
    public final ProxySelector f12067n;

    /* JADX INFO: renamed from: o */
    public final Authenticator f12068o;

    /* JADX INFO: renamed from: p */
    public final SocketFactory f12069p;

    /* JADX INFO: renamed from: q */
    public final SSLSocketFactory f12070q;

    /* JADX INFO: renamed from: r */
    public final X509TrustManager f12071r;

    /* JADX INFO: renamed from: s */
    public final List f12072s;

    /* JADX INFO: renamed from: t */
    public final List f12073t;

    /* JADX INFO: renamed from: u */
    public final OkHostnameVerifier f12074u;

    /* JADX INFO: renamed from: v */
    public final CertificatePinner f12075v;

    /* JADX INFO: renamed from: w */
    public final CertificateChainCleaner f12076w;

    /* JADX INFO: renamed from: x */
    public final int f12077x;

    /* JADX INFO: renamed from: y */
    public final int f12078y;

    /* JADX INFO: renamed from: z */
    public final int f12079z;

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Builder {

        /* JADX INFO: renamed from: A */
        public int f12080A;

        /* JADX INFO: renamed from: B */
        public int f12081B;

        /* JADX INFO: renamed from: C */
        public long f12082C;

        /* JADX INFO: renamed from: D */
        public RouteDatabase f12083D;

        /* JADX INFO: renamed from: E */
        public TaskRunner f12084E;

        /* JADX INFO: renamed from: b */
        public ConnectionPool f12086b;

        /* JADX INFO: renamed from: e */
        public a34 f12089e;

        /* JADX INFO: renamed from: f */
        public boolean f12090f;

        /* JADX INFO: renamed from: g */
        public boolean f12091g;

        /* JADX INFO: renamed from: h */
        public Authenticator f12092h;

        /* JADX INFO: renamed from: i */
        public boolean f12093i;

        /* JADX INFO: renamed from: j */
        public boolean f12094j;

        /* JADX INFO: renamed from: k */
        public CookieJar f12095k;

        /* JADX INFO: renamed from: l */
        public Cache f12096l;

        /* JADX INFO: renamed from: m */
        public Dns f12097m;

        /* JADX INFO: renamed from: n */
        public Proxy f12098n;

        /* JADX INFO: renamed from: o */
        public ProxySelector f12099o;

        /* JADX INFO: renamed from: p */
        public Authenticator f12100p;

        /* JADX INFO: renamed from: q */
        public SocketFactory f12101q;

        /* JADX INFO: renamed from: r */
        public SSLSocketFactory f12102r;

        /* JADX INFO: renamed from: s */
        public X509TrustManager f12103s;

        /* JADX INFO: renamed from: t */
        public List f12104t;

        /* JADX INFO: renamed from: u */
        public List f12105u;

        /* JADX INFO: renamed from: v */
        public OkHostnameVerifier f12106v;

        /* JADX INFO: renamed from: w */
        public CertificatePinner f12107w;

        /* JADX INFO: renamed from: x */
        public CertificateChainCleaner f12108x;

        /* JADX INFO: renamed from: y */
        public int f12109y;

        /* JADX INFO: renamed from: z */
        public int f12110z;

        /* JADX INFO: renamed from: a */
        public Dispatcher f12085a = new Dispatcher();

        /* JADX INFO: renamed from: c */
        public final ArrayList f12087c = new ArrayList();

        /* JADX INFO: renamed from: d */
        public final ArrayList f12088d = new ArrayList();

        public Builder() {
            TimeZone timeZone = _UtilJvmKt.f12194a;
            this.f12089e = new a34(26);
            this.f12090f = true;
            this.f12091g = true;
            Authenticator authenticator = Authenticator.f11914k;
            this.f12092h = authenticator;
            this.f12093i = true;
            this.f12094j = true;
            this.f12095k = CookieJar.f12007a;
            this.f12097m = Dns.f12013l;
            this.f12100p = authenticator;
            SocketFactory socketFactory = SocketFactory.getDefault();
            socketFactory.getClass();
            this.f12101q = socketFactory;
            OkHttpClient.Companion.getClass();
            this.f12104t = OkHttpClient.f12048G;
            this.f12105u = OkHttpClient.f12047F;
            this.f12106v = OkHostnameVerifier.f12677a;
            this.f12107w = CertificatePinner.f11955c;
            this.f12109y = 10000;
            this.f12110z = 10000;
            this.f12080A = 10000;
            this.f12081B = ExoPlayer.DEFAULT_STUCK_PLAYING_NOT_ENDING_TIMEOUT_MS;
            this.f12082C = PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        }

        /* JADX INFO: renamed from: a */
        public final void m8231a(List list) {
            list.getClass();
            ArrayList arrayList = new ArrayList(list);
            Protocol protocol = Protocol.H2_PRIOR_KNOWLEDGE;
            if (!arrayList.contains(protocol) && !arrayList.contains(Protocol.HTTP_1_1)) {
                xh2.m11309o(arrayList, "protocols must contain h2_prior_knowledge or http/1.1: ");
                return;
            }
            if (arrayList.contains(protocol) && arrayList.size() > 1) {
                xh2.m11309o(arrayList, "protocols containing h2_prior_knowledge cannot use other protocols: ");
                return;
            }
            if (arrayList.contains(Protocol.HTTP_1_0)) {
                xh2.m11309o(arrayList, "protocols must not contain http/1.0: ");
                return;
            }
            if (arrayList.contains(null)) {
                C0522cg.m1952l("protocols must not contain null");
                return;
            }
            arrayList.remove(Protocol.SPDY_3);
            if (!arrayList.equals(this.f12105u)) {
                this.f12083D = null;
            }
            List listUnmodifiableList = Collections.unmodifiableList(arrayList);
            listUnmodifiableList.getClass();
            this.f12105u = listUnmodifiableList;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
    }

    public OkHttpClient(Builder builder) throws NoSuchAlgorithmException, KeyStoreException {
        ProxySelector proxySelector;
        this.f12054a = builder.f12085a;
        this.f12055b = _UtilJvmKt.m8282j(builder.f12087c);
        this.f12056c = _UtilJvmKt.m8282j(builder.f12088d);
        this.f12057d = builder.f12089e;
        boolean z = builder.f12090f;
        this.f12058e = z;
        boolean z2 = builder.f12091g;
        this.f12059f = z2;
        this.f12060g = builder.f12092h;
        this.f12061h = builder.f12093i;
        this.f12062i = builder.f12094j;
        this.f12063j = builder.f12095k;
        this.f12064k = builder.f12096l;
        this.f12065l = builder.f12097m;
        Proxy proxy = builder.f12098n;
        this.f12066m = proxy;
        if (proxy != null) {
            proxySelector = NullProxySelector.f12657a;
        } else {
            proxySelector = builder.f12099o;
            if (proxySelector == null && (proxySelector = ProxySelector.getDefault()) == null) {
                proxySelector = NullProxySelector.f12657a;
            }
        }
        this.f12067n = proxySelector;
        this.f12068o = builder.f12100p;
        this.f12069p = builder.f12101q;
        List list = builder.f12104t;
        this.f12072s = list;
        this.f12073t = builder.f12105u;
        this.f12074u = builder.f12106v;
        int i = builder.f12109y;
        this.f12077x = i;
        int i2 = builder.f12110z;
        this.f12078y = i2;
        int i3 = builder.f12080A;
        this.f12079z = i3;
        this.f12049A = builder.f12081B;
        this.f12050B = builder.f12082C;
        RouteDatabase routeDatabase = builder.f12083D;
        RouteDatabase routeDatabase2 = routeDatabase == null ? new RouteDatabase() : routeDatabase;
        this.f12051C = routeDatabase2;
        TaskRunner taskRunner = builder.f12084E;
        this.f12052D = taskRunner == null ? TaskRunner.f12275A : taskRunner;
        ConnectionPool connectionPool = builder.f12086b;
        if (connectionPool == null) {
            connectionPool = new ConnectionPool(i2, i3, i, i2, 31, null, routeDatabase2, z, z2);
            builder.f12086b = connectionPool;
        }
        this.f12053E = connectionPool;
        if (list != null && list.isEmpty()) {
            this.f12070q = null;
            this.f12076w = null;
            this.f12071r = null;
            this.f12075v = CertificatePinner.f11955c;
            break;
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                this.f12070q = null;
                this.f12076w = null;
                this.f12071r = null;
                this.f12075v = CertificatePinner.f11955c;
                break;
            }
            if (((ConnectionSpec) it.next()).f11985a) {
                SSLSocketFactory sSLSocketFactory = builder.f12102r;
                if (sSLSocketFactory != null) {
                    this.f12070q = sSLSocketFactory;
                    CertificateChainCleaner certificateChainCleaner = builder.f12108x;
                    certificateChainCleaner.getClass();
                    this.f12076w = certificateChainCleaner;
                    X509TrustManager x509TrustManager = builder.f12103s;
                    x509TrustManager.getClass();
                    this.f12071r = x509TrustManager;
                    CertificatePinner certificatePinner = builder.f12107w;
                    certificatePinner.getClass();
                    this.f12075v = nz1.m7903b(certificatePinner.f11957b, certificateChainCleaner) ? certificatePinner : new CertificatePinner(certificatePinner.f11956a, certificateChainCleaner);
                    break;
                }
                Platform.Companion.getClass();
                Platform.f12639a.getClass();
                TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
                trustManagerFactory.init((KeyStore) null);
                TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
                trustManagers.getClass();
                if (trustManagers.length == 1) {
                    TrustManager trustManager = trustManagers[0];
                    if (trustManager instanceof X509TrustManager) {
                        X509TrustManager x509TrustManager2 = (X509TrustManager) trustManager;
                        this.f12071r = x509TrustManager2;
                        Platform platform = Platform.f12639a;
                        platform.getClass();
                        try {
                            SSLContext sSLContextMo8496l = platform.mo8496l();
                            sSLContextMo8496l.init(null, new TrustManager[]{x509TrustManager2}, null);
                            SSLSocketFactory socketFactory = sSLContextMo8496l.getSocketFactory();
                            socketFactory.getClass();
                            this.f12070q = socketFactory;
                            CertificateChainCleaner.Companion.getClass();
                            CertificateChainCleaner certificateChainCleanerMo8489c = Platform.f12639a.mo8489c(x509TrustManager2);
                            this.f12076w = certificateChainCleanerMo8489c;
                            CertificatePinner certificatePinner2 = builder.f12107w;
                            certificatePinner2.getClass();
                            this.f12075v = nz1.m7903b(certificatePinner2.f11957b, certificateChainCleanerMo8489c) ? certificatePinner2 : new CertificatePinner(certificatePinner2.f11956a, certificateChainCleanerMo8489c);
                            break;
                        } catch (GeneralSecurityException e) {
                            throw new AssertionError("No System TLS: " + e, e);
                        }
                    }
                }
                String string = Arrays.toString(trustManagers);
                string.getClass();
                xh2.m11305k("Unexpected default trust managers: ".concat(string));
                throw null;
            }
        }
        X509TrustManager x509TrustManager3 = this.f12071r;
        CertificateChainCleaner certificateChainCleaner2 = this.f12076w;
        SSLSocketFactory sSLSocketFactory2 = this.f12070q;
        List list2 = this.f12056c;
        List list3 = this.f12055b;
        list3.getClass();
        if (list3.contains(null)) {
            a73.m207r(list3, "Null interceptor: ");
            throw null;
        }
        list2.getClass();
        if (list2.contains(null)) {
            a73.m207r(list2, "Null network interceptor: ");
            throw null;
        }
        List list4 = this.f12072s;
        if (list4 == null || !list4.isEmpty()) {
            Iterator it2 = list4.iterator();
            while (it2.hasNext()) {
                if (((ConnectionSpec) it2.next()).f11985a) {
                    if (sSLSocketFactory2 == null) {
                        C0522cg.m1953m("sslSocketFactory == null");
                        throw null;
                    }
                    if (certificateChainCleaner2 == null) {
                        C0522cg.m1953m("certificateChainCleaner == null");
                        throw null;
                    }
                    if (x509TrustManager3 != null) {
                        return;
                    }
                    C0522cg.m1953m("x509TrustManager == null");
                    throw null;
                }
            }
        }
        if (sSLSocketFactory2 != null) {
            C0522cg.m1953m("Check failed.");
            throw null;
        }
        if (certificateChainCleaner2 != null) {
            C0522cg.m1953m("Check failed.");
            throw null;
        }
        if (x509TrustManager3 != null) {
            C0522cg.m1953m("Check failed.");
            throw null;
        }
        if (nz1.m7903b(this.f12075v, CertificatePinner.f11955c)) {
            Unit unit = Unit.INSTANCE;
        } else {
            C0522cg.m1953m("Check failed.");
            throw null;
        }
    }

    @Override // okhttp3.WebSocket.Factory
    /* JADX INFO: renamed from: a */
    public final RealWebSocket mo8229a(Request request, WebSocketListener webSocketListener) {
        request.getClass();
        webSocketListener.getClass();
        final RealWebSocket realWebSocket = new RealWebSocket(this.f12052D, request, webSocketListener, new Random(), 0L, this.f12050B, this.f12049A);
        if (request.f12122c.m8203a("Sec-WebSocket-Extensions") != null) {
            RealWebSocket.m8527j(realWebSocket, new ProtocolException("Request header not permitted: 'Sec-WebSocket-Extensions'"), null, 6);
            return realWebSocket;
        }
        Builder builderM8230b = m8230b();
        TimeZone timeZone = _UtilJvmKt.f12194a;
        builderM8230b.f12089e = new a34(26);
        builderM8230b.m8231a(RealWebSocket.f12688M);
        OkHttpClient okHttpClient = new OkHttpClient(builderM8230b);
        Request.Builder builderM8233a = request.m8233a();
        builderM8233a.m8234a("Upgrade", "websocket");
        builderM8233a.m8234a(RtspHeaders.CONNECTION, "Upgrade");
        builderM8233a.m8234a("Sec-WebSocket-Key", realWebSocket.f12707v);
        builderM8233a.m8234a("Sec-WebSocket-Version", "13");
        builderM8233a.m8234a("Sec-WebSocket-Extensions", "permessage-deflate");
        final Request request2 = new Request(builderM8233a);
        RealCall realCall = new RealCall(okHttpClient, request2, true);
        realWebSocket.f12708w = realCall;
        realCall.m8379d(new Callback() { // from class: okhttp3.internal.ws.RealWebSocket$connect$1
            @Override // okhttp3.Callback
            public final void onFailure(Call call, IOException iOException) {
                RealWebSocket.m8527j(realWebSocket, iOException, null, 6);
            }

            @Override // okhttp3.Callback
            public final void onResponse(Call call, Response response) {
                String strM7997r1;
                Exchange exchange = response.f12145B;
                int i = 4;
                int i2 = 1;
                try {
                    realWebSocket.m8533i(response, exchange);
                    exchange.f12318a.m8386k();
                    ExchangeCodec.Carrier carrierMo8409i = exchange.f12321d.mo8409i();
                    carrierMo8409i.getClass();
                    RealConnection realConnection = (RealConnection) carrierMo8409i;
                    int i3 = 0;
                    realConnection.f12381f.setSoTimeout(0);
                    realConnection.mo8347b();
                    RealConnection$newWebSocketStreams$1 realConnection$newWebSocketStreams$1 = new RealConnection$newWebSocketStreams$1(exchange, realConnection.f12384x, realConnection.f12385y);
                    WebSocketExtensions.Companion companion = WebSocketExtensions.Companion;
                    Headers headers = response.f12154f;
                    companion.getClass();
                    int size = headers.size();
                    int i4 = 0;
                    boolean z = false;
                    boolean z2 = false;
                    boolean z3 = false;
                    boolean z4 = false;
                    Integer numM10606T0 = null;
                    Integer numM10606T1 = null;
                    while (i4 < size) {
                        if (headers.m8204b(i4).equalsIgnoreCase("Sec-WebSocket-Extensions")) {
                            String strM8207e = headers.m8207e(i4);
                            int i5 = i3;
                            while (i5 < strM8207e.length()) {
                                int iM8262g = _UtilCommonKt.m8262g(strM8207e, ',', i5, i3, i);
                                int iM8261f = _UtilCommonKt.m8261f(strM8207e, i5, iM8262g, ';');
                                int iM8265j = _UtilCommonKt.m8265j(i5, iM8261f, strM8207e);
                                String strSubstring = strM8207e.substring(iM8265j, _UtilCommonKt.m8266k(iM8265j, iM8261f, strM8207e));
                                i5 = iM8261f + 1;
                                if (strSubstring.equalsIgnoreCase("permessage-deflate")) {
                                    if (z) {
                                        z4 = true;
                                    }
                                    while (true) {
                                        i5 = i5;
                                        while (true) {
                                            if (i5 >= iM8262g) {
                                                break;
                                            }
                                            int iM8261f2 = _UtilCommonKt.m8261f(strM8207e, i5, iM8262g, ';');
                                            int iM8261f3 = _UtilCommonKt.m8261f(strM8207e, i5, iM8261f2, '=');
                                            int iM8265j2 = _UtilCommonKt.m8265j(i5, iM8261f3, strM8207e);
                                            String strSubstring2 = strM8207e.substring(iM8265j2, _UtilCommonKt.m8266k(iM8265j2, iM8261f3, strM8207e));
                                            if (iM8261f3 < iM8261f2) {
                                                int iM8265j3 = _UtilCommonKt.m8265j(iM8261f3 + 1, iM8261f2, strM8207e);
                                                strM7997r1 = o74.m7997r1(strM8207e.substring(iM8265j3, _UtilCommonKt.m8266k(iM8265j3, iM8261f2, strM8207e)));
                                            } else {
                                                strM7997r1 = null;
                                            }
                                            i5 = iM8261f2 + 1;
                                            if (strSubstring2.equalsIgnoreCase("client_max_window_bits")) {
                                                if (numM10606T0 != null) {
                                                    z4 = true;
                                                }
                                                numM10606T0 = strM7997r1 != null ? v74.m10606T0(strM7997r1) : null;
                                                if (numM10606T0 != null) {
                                                }
                                                z4 = true;
                                            } else if (strSubstring2.equalsIgnoreCase("client_no_context_takeover")) {
                                                if (z2) {
                                                    z4 = true;
                                                }
                                                if (strM7997r1 != null) {
                                                    z4 = true;
                                                }
                                                z2 = true;
                                            } else {
                                                if (strSubstring2.equalsIgnoreCase("server_max_window_bits")) {
                                                    if (numM10606T1 != null) {
                                                        z4 = true;
                                                    }
                                                    numM10606T1 = strM7997r1 != null ? v74.m10606T0(strM7997r1) : null;
                                                    if (numM10606T1 != null) {
                                                    }
                                                } else if (strSubstring2.equalsIgnoreCase("server_no_context_takeover")) {
                                                    if (z3) {
                                                        z4 = true;
                                                    }
                                                    if (strM7997r1 != null) {
                                                        z4 = true;
                                                    }
                                                    z3 = true;
                                                }
                                                z4 = true;
                                            }
                                        }
                                    }
                                    z = true;
                                } else {
                                    i5 = i5;
                                    z4 = true;
                                }
                                i = 4;
                                i3 = 0;
                            }
                        }
                        i4++;
                        i = 4;
                        i3 = 0;
                    }
                    realWebSocket.f12704d = new WebSocketExtensions(z, numM10606T0, z2, numM10606T1, z3, z4);
                    if (z4 || numM10606T0 != null || (numM10606T1 != null && !new ey1(8, 15, 1).m3482a(numM10606T1.intValue()))) {
                        RealWebSocket realWebSocket2 = realWebSocket;
                        synchronized (realWebSocket2) {
                            realWebSocket2.f12693E.clear();
                            realWebSocket2.mo8249f(AnalyticsListener.EVENT_AUDIO_POSITION_ADVANCING, "unexpected Sec-WebSocket-Extensions in response header");
                        }
                    }
                    String str = _UtilJvmKt.f12195b + " WebSocket " + request2.f12120a.m8219g();
                    RealWebSocket realWebSocket3 = realWebSocket;
                    WebSocketExtensions webSocketExtensions = realWebSocket3.f12704d;
                    webSocketExtensions.getClass();
                    synchronized (realWebSocket3) {
                        try {
                            realWebSocket3.f12690B = str;
                            realWebSocket3.f12691C = realConnection$newWebSocketStreams$1;
                            realWebSocket3.f12711z = new WebSocketWriter(realConnection$newWebSocketStreams$1.f12718b, realWebSocket3.f12702b, webSocketExtensions.f12722a, webSocketExtensions.f12724c, realWebSocket3.f12705e);
                            realWebSocket3.f12709x = realWebSocket3.new WriterTask();
                            long j = realWebSocket3.f12703c;
                            if (j != 0) {
                                long nanos = TimeUnit.MILLISECONDS.toNanos(j);
                                TaskQueue taskQueue = realWebSocket3.f12689A;
                                String strConcat = str.concat(" ping");
                                pi1 pi1Var = new pi1(realWebSocket3, nanos, i2);
                                taskQueue.getClass();
                                taskQueue.m8313d(new TaskQueue$schedule$2(strConcat, pi1Var), nanos);
                            }
                            if (!realWebSocket3.f12693E.isEmpty()) {
                                realWebSocket3.m8535l();
                            }
                            Unit unit = Unit.INSTANCE;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    realWebSocket3.f12710y = new WebSocketReader(realConnection$newWebSocketStreams$1.f12717a, realWebSocket3, webSocketExtensions.f12722a, webSocketExtensions.f12726e);
                    RealWebSocket realWebSocket4 = realWebSocket;
                    try {
                        realWebSocket4.f12701a.onOpen(realWebSocket4, response);
                        while (realWebSocket4.f12696H == -1) {
                            WebSocketReader webSocketReader = realWebSocket4.f12710y;
                            webSocketReader.getClass();
                            webSocketReader.m8540b();
                        }
                    } catch (Exception e) {
                        RealWebSocket.m8527j(realWebSocket4, e, null, 6);
                    } finally {
                        realWebSocket4.m8534k();
                    }
                } catch (IOException e2) {
                    RealWebSocket.m8527j(realWebSocket, e2, response, 4);
                    _UtilCommonKt.m8257b(response);
                    if (exchange != null) {
                        Exchange.m8358b(exchange, 0L, null, 1);
                    }
                }
            }
        });
        return realWebSocket;
    }

    /* JADX INFO: renamed from: b */
    public final Builder m8230b() {
        Builder builder = new Builder();
        builder.f12085a = this.f12054a;
        builder.f12086b = this.f12053E;
        h10.m4392v0(this.f12055b, builder.f12087c);
        h10.m4392v0(this.f12056c, builder.f12088d);
        builder.f12089e = this.f12057d;
        builder.f12090f = this.f12058e;
        builder.f12091g = this.f12059f;
        builder.f12092h = this.f12060g;
        builder.f12093i = this.f12061h;
        builder.f12094j = this.f12062i;
        builder.f12095k = this.f12063j;
        builder.f12096l = this.f12064k;
        builder.f12097m = this.f12065l;
        builder.f12098n = this.f12066m;
        builder.f12099o = this.f12067n;
        builder.f12100p = this.f12068o;
        builder.f12101q = this.f12069p;
        builder.f12102r = this.f12070q;
        builder.f12103s = this.f12071r;
        builder.f12104t = this.f12072s;
        builder.f12105u = this.f12073t;
        builder.f12106v = this.f12074u;
        builder.f12107w = this.f12075v;
        builder.f12108x = this.f12076w;
        builder.f12109y = this.f12077x;
        builder.f12110z = this.f12078y;
        builder.f12080A = this.f12079z;
        builder.f12081B = this.f12049A;
        builder.f12082C = this.f12050B;
        builder.f12083D = this.f12051C;
        builder.f12084E = this.f12052D;
        return builder;
    }
}
