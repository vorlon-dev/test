package okhttp3.internal.connection;

import androidx.media3.exoplayer.rtsp.RtspHeaders;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ConnectException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.Socket;
import java.net.UnknownServiceException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import kotlin.Unit;
import okhttp3.Address;
import okhttp3.CertificatePinner;
import okhttp3.CipherSuite;
import okhttp3.ConnectionSpec;
import okhttp3.Handshake;
import okhttp3.HttpUrl;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.Route;
import okhttp3.internal._UtilCommonKt;
import okhttp3.internal._UtilJvmKt;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.http.ExchangeCodec;
import okhttp3.internal.http1.Http1ExchangeCodec;
import okhttp3.internal.platform.Platform;
import okhttp3.internal.tls.OkHostnameVerifier;
import p000.C0522cg;
import p000.C1331du;
import p000.C1545hu;
import p000.gu0;
import p000.h10;
import p000.kl3;
import p000.ll3;
import p000.n32;
import p000.nz1;
import p000.p74;
import p000.qr2;
import p000.v74;
import p000.yb3;
import p000.ym4;
import p000.ze4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ConnectPlan implements RoutePlanner.Plan, ExchangeCodec.Carrier {
    public static final Companion Companion = new Companion();

    /* JADX INFO: renamed from: A */
    public final List f12292A;

    /* JADX INFO: renamed from: B */
    public final int f12293B;

    /* JADX INFO: renamed from: C */
    public final Request f12294C;

    /* JADX INFO: renamed from: D */
    public final int f12295D;

    /* JADX INFO: renamed from: E */
    public final boolean f12296E;

    /* JADX INFO: renamed from: F */
    public volatile boolean f12297F;

    /* JADX INFO: renamed from: G */
    public Socket f12298G;

    /* JADX INFO: renamed from: H */
    public Socket f12299H;

    /* JADX INFO: renamed from: I */
    public Handshake f12300I;

    /* JADX INFO: renamed from: J */
    public Protocol f12301J;

    /* JADX INFO: renamed from: K */
    public ll3 f12302K;

    /* JADX INFO: renamed from: L */
    public kl3 f12303L;

    /* JADX INFO: renamed from: M */
    public RealConnection f12304M;

    /* JADX INFO: renamed from: a */
    public final TaskRunner f12305a;

    /* JADX INFO: renamed from: b */
    public final RealConnectionPool f12306b;

    /* JADX INFO: renamed from: c */
    public final int f12307c;

    /* JADX INFO: renamed from: d */
    public final int f12308d;

    /* JADX INFO: renamed from: e */
    public final int f12309e;

    /* JADX INFO: renamed from: f */
    public final int f12310f;

    /* JADX INFO: renamed from: v */
    public final int f12311v;

    /* JADX INFO: renamed from: w */
    public final boolean f12312w;

    /* JADX INFO: renamed from: x */
    public final ConnectionUser f12313x;

    /* JADX INFO: renamed from: y */
    public final RealRoutePlanner f12314y;

    /* JADX INFO: renamed from: z */
    public final Route f12315z;

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f12316a;

        static {
            int[] iArr = new int[Proxy.Type.values().length];
            try {
                iArr[Proxy.Type.DIRECT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Proxy.Type.HTTP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f12316a = iArr;
        }
    }

    public ConnectPlan(TaskRunner taskRunner, RealConnectionPool realConnectionPool, int i, int i2, int i3, int i4, int i5, boolean z, ConnectionUser connectionUser, RealRoutePlanner realRoutePlanner, Route route, List list, int i6, Request request, int i7, boolean z2) {
        taskRunner.getClass();
        realConnectionPool.getClass();
        connectionUser.getClass();
        route.getClass();
        this.f12305a = taskRunner;
        this.f12306b = realConnectionPool;
        this.f12307c = i;
        this.f12308d = i2;
        this.f12309e = i3;
        this.f12310f = i4;
        this.f12311v = i5;
        this.f12312w = z;
        this.f12313x = connectionUser;
        this.f12314y = realRoutePlanner;
        this.f12315z = route;
        this.f12292A = list;
        this.f12293B = i6;
        this.f12294C = request;
        this.f12295D = i7;
        this.f12296E = z2;
    }

    /* JADX INFO: renamed from: k */
    public static ConnectPlan m8345k(ConnectPlan connectPlan, int i, Request request, int i2, boolean z, int i3) {
        return new ConnectPlan(connectPlan.f12305a, connectPlan.f12306b, connectPlan.f12307c, connectPlan.f12308d, connectPlan.f12309e, connectPlan.f12310f, connectPlan.f12311v, connectPlan.f12312w, connectPlan.f12313x, connectPlan.f12314y, connectPlan.f12315z, connectPlan.f12292A, (i3 & 1) != 0 ? connectPlan.f12293B : i, (i3 & 2) != 0 ? connectPlan.f12294C : request, (i3 & 4) != 0 ? connectPlan.f12295D : i2, (i3 & 8) != 0 ? connectPlan.f12296E : z);
    }

    @Override // okhttp3.internal.connection.RoutePlanner.Plan
    /* JADX INFO: renamed from: a */
    public final RealConnection mo8346a() {
        this.f12313x.mo8341u(this.f12315z);
        RealConnection realConnection = this.f12304M;
        realConnection.getClass();
        this.f12313x.mo8327g(realConnection, this.f12315z);
        ReusePlan reusePlanM8398i = this.f12314y.m8398i(this, this.f12292A);
        if (reusePlanM8398i != null) {
            return reusePlanM8398i.f12413a;
        }
        synchronized (realConnection) {
            RealConnectionPool realConnectionPool = this.f12306b;
            realConnectionPool.getClass();
            TimeZone timeZone = _UtilJvmKt.f12194a;
            realConnectionPool.f12394g.add(realConnection);
            realConnectionPool.f12392e.m8313d(realConnectionPool.f12393f, 0L);
            this.f12313x.mo8328h(realConnection);
            Unit unit = Unit.INSTANCE;
        }
        this.f12313x.mo8342v(realConnection);
        this.f12313x.mo8321a(realConnection);
        return realConnection;
    }

    /* JADX WARN: Code duplicated, block: B:121:0x0168  */
    /* JADX WARN: Code duplicated, block: B:125:0x0173  */
    /* JADX WARN: Code duplicated, block: B:127:0x0177  */
    /* JADX WARN: Code duplicated, block: B:27:0x004d A[Catch: all -> 0x002d, IOException -> 0x0031, TRY_ENTER, TryCatch #7 {IOException -> 0x0031, blocks: (B:9:0x0020, B:11:0x0028, B:27:0x004d, B:29:0x0051, B:31:0x0059, B:33:0x005d, B:35:0x0065, B:40:0x0099, B:41:0x009c, B:42:0x009d, B:43:0x00a4, B:44:0x00a5, B:45:0x00a8), top: B:145:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x0051 A[Catch: all -> 0x002d, IOException -> 0x0031, TryCatch #7 {IOException -> 0x0031, blocks: (B:9:0x0020, B:11:0x0028, B:27:0x004d, B:29:0x0051, B:31:0x0059, B:33:0x005d, B:35:0x0065, B:40:0x0099, B:41:0x009c, B:42:0x009d, B:43:0x00a4, B:44:0x00a5, B:45:0x00a8), top: B:145:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0059 A[Catch: all -> 0x002d, IOException -> 0x0031, TryCatch #7 {IOException -> 0x0031, blocks: (B:9:0x0020, B:11:0x0028, B:27:0x004d, B:29:0x0051, B:31:0x0059, B:33:0x005d, B:35:0x0065, B:40:0x0099, B:41:0x009c, B:42:0x009d, B:43:0x00a4, B:44:0x00a5, B:45:0x00a8), top: B:145:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x005d A[Catch: all -> 0x002d, IOException -> 0x0031, TryCatch #7 {IOException -> 0x0031, blocks: (B:9:0x0020, B:11:0x0028, B:27:0x004d, B:29:0x0051, B:31:0x0059, B:33:0x005d, B:35:0x0065, B:40:0x0099, B:41:0x009c, B:42:0x009d, B:43:0x00a4, B:44:0x00a5, B:45:0x00a8), top: B:145:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x0065 A[Catch: all -> 0x002d, IOException -> 0x0031, TRY_LEAVE, TryCatch #7 {IOException -> 0x0031, blocks: (B:9:0x0020, B:11:0x0028, B:27:0x004d, B:29:0x0051, B:31:0x0059, B:33:0x005d, B:35:0x0065, B:40:0x0099, B:41:0x009c, B:42:0x009d, B:43:0x00a4, B:44:0x00a5, B:45:0x00a8), top: B:145:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x0099 A[Catch: all -> 0x002d, IOException -> 0x0031, TRY_ENTER, TryCatch #7 {IOException -> 0x0031, blocks: (B:9:0x0020, B:11:0x0028, B:27:0x004d, B:29:0x0051, B:31:0x0059, B:33:0x005d, B:35:0x0065, B:40:0x0099, B:41:0x009c, B:42:0x009d, B:43:0x00a4, B:44:0x00a5, B:45:0x00a8), top: B:145:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00a5 A[Catch: all -> 0x002d, IOException -> 0x0031, TryCatch #7 {IOException -> 0x0031, blocks: (B:9:0x0020, B:11:0x0028, B:27:0x004d, B:29:0x0051, B:31:0x0059, B:33:0x005d, B:35:0x0065, B:40:0x0099, B:41:0x009c, B:42:0x009d, B:43:0x00a4, B:44:0x00a5, B:45:0x00a8), top: B:145:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00a9 A[Catch: all -> 0x002d, IOException -> 0x013d, TRY_ENTER, TryCatch #10 {all -> 0x002d, blocks: (B:7:0x001c, B:9:0x0020, B:11:0x0028, B:24:0x0044, B:27:0x004d, B:29:0x0051, B:31:0x0059, B:33:0x005d, B:35:0x0065, B:36:0x0089, B:52:0x00bc, B:40:0x0099, B:41:0x009c, B:42:0x009d, B:43:0x00a4, B:44:0x00a5, B:45:0x00a8, B:46:0x00a9, B:50:0x00b8, B:49:0x00b6), top: B:146:0x001c }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b6 A[Catch: all -> 0x002d, IOException -> 0x013d, TryCatch #10 {all -> 0x002d, blocks: (B:7:0x001c, B:9:0x0020, B:11:0x0028, B:24:0x0044, B:27:0x004d, B:29:0x0051, B:31:0x0059, B:33:0x005d, B:35:0x0065, B:36:0x0089, B:52:0x00bc, B:40:0x0099, B:41:0x009c, B:42:0x009d, B:43:0x00a4, B:44:0x00a5, B:45:0x00a8, B:46:0x00a9, B:50:0x00b8, B:49:0x00b6), top: B:146:0x001c }] */
    /* JADX WARN: Code duplicated, block: B:60:0x00db A[Catch: all -> 0x0120, IOException -> 0x0124, TRY_LEAVE, TryCatch #16 {IOException -> 0x0124, all -> 0x0120, blocks: (B:58:0x00d1, B:60:0x00db), top: B:151:0x00d1 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:81:0x0119  */
    /* JADX WARN: Code duplicated, block: B:88:0x0127 A[Catch: all -> 0x010b, IOException -> 0x010e, TryCatch #8 {all -> 0x010b, blocks: (B:65:0x00ea, B:102:0x0140, B:104:0x0147, B:107:0x014c, B:110:0x0151, B:112:0x0155, B:115:0x015e, B:118:0x0163, B:122:0x0169, B:82:0x011a, B:83:0x011f, B:88:0x0127, B:89:0x012d), top: B:146:0x001c }] */
    @Override // okhttp3.internal.connection.RoutePlanner.Plan
    /* JADX INFO: renamed from: c */
    public final RoutePlanner.ConnectResult mo8348c() throws Throwable {
        ConnectPlan connectPlanM8356l;
        Socket socket;
        List list;
        Protocol protocol;
        ConnectPlan connectPlan;
        TaskRunner taskRunner;
        RealConnectionPool realConnectionPool;
        Route route;
        Socket socket2;
        Handshake handshake;
        Protocol protocol2;
        ll3 ll3Var;
        kl3 kl3Var;
        ll3 ll3Var2;
        kl3 kl3Var2;
        Socket socket3 = this.f12298G;
        ConnectionUser connectionUser = null;
        if (socket3 == null) {
            C0522cg.m1952l("TCP not connected");
            return null;
        }
        if (isReady()) {
            C0522cg.m1953m("already connected");
            return null;
        }
        Route route2 = this.f12315z;
        Address address = route2.f12177a;
        Address address2 = route2.f12177a;
        List list2 = address.f11913k;
        ConnectionUser connectionUser2 = this.f12313x;
        connectionUser2.mo8344x(this);
        boolean z = false;
        try {
            try {
                try {
                    if (this.f12294C != null) {
                        try {
                            RoutePlanner.ConnectResult connectResultM8355j = m8355j();
                            if (connectResultM8355j.f12416b != null || connectResultM8355j.f12417c != null) {
                                connectionUser2.mo8333m(this);
                                Socket socket4 = this.f12299H;
                                if (socket4 != null) {
                                    _UtilJvmKt.m8275c(socket4);
                                }
                                _UtilJvmKt.m8275c(socket3);
                                return connectResultM8355j;
                            }
                            if (address2.f11905c != null) {
                                ll3Var2 = this.f12302K;
                                if (ll3Var2 != null) {
                                    nz1.m7896L("source");
                                    throw null;
                                }
                                if (ll3Var2.f10045b.mo1224e()) {
                                    kl3Var2 = this.f12303L;
                                    if (kl3Var2 != null) {
                                        nz1.m7896L("sink");
                                        throw null;
                                    }
                                    if (kl3Var2.f9333b.mo1224e()) {
                                        connectionUser2.mo8335o();
                                        SSLSocketFactory sSLSocketFactory = address2.f11905c;
                                        HttpUrl httpUrl = address2.f11911i;
                                        Socket socketCreateSocket = sSLSocketFactory.createSocket(socket3, httpUrl.f12027d, httpUrl.f12028e, true);
                                        socketCreateSocket.getClass();
                                        SSLSocket sSLSocket = (SSLSocket) socketCreateSocket;
                                        ConnectPlan connectPlanM8357m = m8357m(list2, sSLSocket);
                                        ConnectionSpec connectionSpec = (ConnectionSpec) list2.get(connectPlanM8357m.f12295D);
                                        connectPlanM8356l = connectPlanM8357m.m8356l(list2, sSLSocket);
                                        try {
                                            connectionSpec.m8184a(sSLSocket, connectPlanM8357m.f12296E);
                                            m8354i(sSLSocket, connectionSpec);
                                            connectionUser2.mo8326f();
                                            connectPlan = connectPlanM8356l;
                                        } catch (IOException e) {
                                            e = e;
                                            connectionUser = connectionUser2;
                                        }
                                    }
                                }
                                throw new IOException("TLS tunnel buffered too many bytes!");
                            }
                            this.f12299H = socket3;
                            list = address2.f11912j;
                            protocol = Protocol.H2_PRIOR_KNOWLEDGE;
                            if (list.contains(protocol)) {
                                protocol = Protocol.HTTP_1_1;
                            }
                            this.f12301J = protocol;
                            connectPlan = null;
                            try {
                                try {
                                    taskRunner = this.f12305a;
                                    try {
                                        realConnectionPool = this.f12306b;
                                        route = this.f12315z;
                                        socket2 = this.f12299H;
                                        socket2.getClass();
                                        handshake = this.f12300I;
                                        try {
                                            protocol2 = this.f12301J;
                                            protocol2.getClass();
                                            ll3Var = this.f12302K;
                                            try {
                                                if (ll3Var != null) {
                                                    nz1.m7896L("source");
                                                    throw null;
                                                }
                                                kl3Var = this.f12303L;
                                                if (kl3Var != null) {
                                                    nz1.m7896L("sink");
                                                    throw null;
                                                }
                                                try {
                                                    connectionUser = connectionUser2;
                                                    RealConnection realConnection = new RealConnection(taskRunner, realConnectionPool, route, socket3, socket2, handshake, protocol2, ll3Var, kl3Var, this.f12311v, this.f12306b.f12389b);
                                                    this.f12304M = realConnection;
                                                    realConnection.m8392i();
                                                    connectionUser.mo8337q(route2);
                                                    try {
                                                        RoutePlanner.ConnectResult connectResult = new RoutePlanner.ConnectResult(this, null, null, 6);
                                                        connectionUser.mo8333m(this);
                                                        return connectResult;
                                                    } catch (IOException e2) {
                                                        e = e2;
                                                        connectPlanM8356l = connectPlan;
                                                        z = true;
                                                    } catch (Throwable th) {
                                                        th = th;
                                                        z = true;
                                                        connectionUser.mo8333m(this);
                                                        if (!z) {
                                                            Socket socket5 = this.f12299H;
                                                            if (socket5 != null) {
                                                                _UtilJvmKt.m8275c(socket5);
                                                            }
                                                            _UtilJvmKt.m8275c(socket3);
                                                        }
                                                        throw th;
                                                    }
                                                } catch (IOException e3) {
                                                    e = e3;
                                                    connectionUser = connectionUser2;
                                                    connectPlanM8356l = connectPlan;
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    connectionUser = connectionUser2;
                                                }
                                            } catch (IOException e4) {
                                                e = e4;
                                            }
                                        } catch (IOException e5) {
                                            e = e5;
                                            connectionUser = connectionUser2;
                                        } catch (Throwable th3) {
                                            th = th3;
                                            connectionUser = connectionUser2;
                                        }
                                    } catch (IOException e6) {
                                        e = e6;
                                        connectionUser = connectionUser2;
                                    } catch (Throwable th4) {
                                        th = th4;
                                        connectionUser = connectionUser2;
                                    }
                                } catch (IOException e7) {
                                    e = e7;
                                    connectionUser = connectionUser2;
                                } catch (Throwable th5) {
                                    th = th5;
                                    connectionUser = connectionUser2;
                                }
                            } catch (IOException e8) {
                                e = e8;
                                connectionUser = connectionUser2;
                            }
                            connectPlanM8356l = connectPlan;
                        } catch (IOException e9) {
                            e = e9;
                            connectPlanM8356l = null;
                            connectionUser = connectionUser2;
                            connectionUser.mo8334n(route2, e);
                            if (this.f12312w) {
                                connectPlanM8356l = null;
                            } else {
                                connectPlanM8356l = null;
                            }
                            RoutePlanner.ConnectResult connectResult2 = new RoutePlanner.ConnectResult(this, connectPlanM8356l, e);
                            connectionUser.mo8333m(this);
                            if (!z) {
                                socket = this.f12299H;
                                if (socket != null) {
                                    _UtilJvmKt.m8275c(socket);
                                }
                                _UtilJvmKt.m8275c(socket3);
                            }
                            return connectResult2;
                        }
                    } else {
                        if (address2.f11905c != null) {
                            ll3Var2 = this.f12302K;
                            if (ll3Var2 != null) {
                                nz1.m7896L("source");
                                throw null;
                            }
                            if (ll3Var2.f10045b.mo1224e()) {
                                kl3Var2 = this.f12303L;
                                if (kl3Var2 != null) {
                                    nz1.m7896L("sink");
                                    throw null;
                                }
                                if (kl3Var2.f9333b.mo1224e()) {
                                    connectionUser2.mo8335o();
                                    SSLSocketFactory sSLSocketFactory2 = address2.f11905c;
                                    HttpUrl httpUrl2 = address2.f11911i;
                                    Socket socketCreateSocket2 = sSLSocketFactory2.createSocket(socket3, httpUrl2.f12027d, httpUrl2.f12028e, true);
                                    socketCreateSocket2.getClass();
                                    SSLSocket sSLSocket2 = (SSLSocket) socketCreateSocket2;
                                    ConnectPlan connectPlanM8357m2 = m8357m(list2, sSLSocket2);
                                    ConnectionSpec connectionSpec2 = (ConnectionSpec) list2.get(connectPlanM8357m2.f12295D);
                                    connectPlanM8356l = connectPlanM8357m2.m8356l(list2, sSLSocket2);
                                    connectionSpec2.m8184a(sSLSocket2, connectPlanM8357m2.f12296E);
                                    m8354i(sSLSocket2, connectionSpec2);
                                    connectionUser2.mo8326f();
                                    connectPlan = connectPlanM8356l;
                                }
                            }
                            throw new IOException("TLS tunnel buffered too many bytes!");
                        }
                        this.f12299H = socket3;
                        list = address2.f11912j;
                        protocol = Protocol.H2_PRIOR_KNOWLEDGE;
                        if (list.contains(protocol)) {
                            protocol = Protocol.HTTP_1_1;
                        }
                        this.f12301J = protocol;
                        connectPlan = null;
                        taskRunner = this.f12305a;
                        realConnectionPool = this.f12306b;
                        route = this.f12315z;
                        socket2 = this.f12299H;
                        socket2.getClass();
                        handshake = this.f12300I;
                        protocol2 = this.f12301J;
                        protocol2.getClass();
                        ll3Var = this.f12302K;
                        if (ll3Var != null) {
                            nz1.m7896L("source");
                            throw null;
                        }
                        kl3Var = this.f12303L;
                        if (kl3Var != null) {
                            nz1.m7896L("sink");
                            throw null;
                        }
                        connectionUser = connectionUser2;
                        RealConnection realConnection2 = new RealConnection(taskRunner, realConnectionPool, route, socket3, socket2, handshake, protocol2, ll3Var, kl3Var, this.f12311v, this.f12306b.f12389b);
                        this.f12304M = realConnection2;
                        realConnection2.m8392i();
                        connectionUser.mo8337q(route2);
                        RoutePlanner.ConnectResult connectResult3 = new RoutePlanner.ConnectResult(this, null, null, 6);
                        connectionUser.mo8333m(this);
                        return connectResult3;
                        connectPlanM8356l = connectPlan;
                    }
                } catch (Throwable th6) {
                    th = th6;
                }
            } catch (Throwable th7) {
                th = th7;
                connectionUser = connectionUser2;
            }
        } catch (IOException e10) {
            e = e10;
            connectionUser = connectionUser2;
            connectPlanM8356l = null;
        }
        connectionUser.mo8334n(route2, e);
        if (this.f12312w || (e instanceof ProtocolException) || (e instanceof InterruptedIOException) || (((e instanceof SSLHandshakeException) && (e.getCause() instanceof CertificateException)) || (e instanceof SSLPeerUnverifiedException) || !(e instanceof SSLException))) {
            connectPlanM8356l = null;
        }
        RoutePlanner.ConnectResult connectResult4 = new RoutePlanner.ConnectResult(this, connectPlanM8356l, e);
        connectionUser.mo8333m(this);
        if (!z) {
            socket = this.f12299H;
            if (socket != null) {
                _UtilJvmKt.m8275c(socket);
            }
            _UtilJvmKt.m8275c(socket3);
        }
        return connectResult4;
    }

    @Override // okhttp3.internal.connection.RoutePlanner.Plan, okhttp3.internal.http.ExchangeCodec.Carrier
    public final void cancel() {
        this.f12297F = true;
        Socket socket = this.f12298G;
        if (socket != null) {
            _UtilJvmKt.m8275c(socket);
        }
    }

    @Override // okhttp3.internal.http.ExchangeCodec.Carrier
    /* JADX INFO: renamed from: d */
    public final Route mo8349d() {
        return this.f12315z;
    }

    @Override // okhttp3.internal.connection.RoutePlanner.Plan
    /* JADX INFO: renamed from: e */
    public final RoutePlanner.Plan mo8350e() {
        return new ConnectPlan(this.f12305a, this.f12306b, this.f12307c, this.f12308d, this.f12309e, this.f12310f, this.f12311v, this.f12312w, this.f12313x, this.f12314y, this.f12315z, this.f12292A, this.f12293B, this.f12294C, this.f12295D, this.f12296E);
    }

    @Override // okhttp3.internal.connection.RoutePlanner.Plan
    /* JADX INFO: renamed from: g */
    public final RoutePlanner.ConnectResult mo8352g() {
        Socket socket;
        Socket socket2;
        Route route = this.f12315z;
        if (this.f12298G != null) {
            C0522cg.m1953m("TCP already connected");
            return null;
        }
        ConnectionUser connectionUser = this.f12313x;
        connectionUser.mo8344x(this);
        boolean z = false;
        try {
            try {
                connectionUser.mo8343w(route);
                m8353h();
                z = true;
                RoutePlanner.ConnectResult connectResult = new RoutePlanner.ConnectResult(this, null, null, 6);
                connectionUser.mo8333m(this);
                return connectResult;
            } catch (IOException e) {
                if (route.f12177a.f11909g == null && route.f12178b.type() != Proxy.Type.DIRECT) {
                    Address address = route.f12177a;
                    address.f11910h.connectFailed(address.f11911i.m8220h(), route.f12178b.address(), e);
                }
                connectionUser.mo8334n(route, e);
                RoutePlanner.ConnectResult connectResult2 = new RoutePlanner.ConnectResult(this, null, e, 2);
                connectionUser.mo8333m(this);
                if (!z && (socket2 = this.f12298G) != null) {
                    _UtilJvmKt.m8275c(socket2);
                }
                return connectResult2;
            }
        } catch (Throwable th) {
            connectionUser.mo8333m(this);
            if (!z && (socket = this.f12298G) != null) {
                _UtilJvmKt.m8275c(socket);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m8353h() throws IOException {
        Socket socketCreateSocket;
        Proxy.Type type = this.f12315z.f12178b.type();
        int i = type == null ? -1 : WhenMappings.f12316a[type.ordinal()];
        if (i == 1 || i == 2) {
            socketCreateSocket = this.f12315z.f12177a.f11904b.createSocket();
            socketCreateSocket.getClass();
        } else {
            socketCreateSocket = new Socket(this.f12315z.f12178b);
        }
        this.f12298G = socketCreateSocket;
        if (this.f12297F) {
            gu0.m4318i("canceled");
            return;
        }
        socketCreateSocket.setSoTimeout(this.f12310f);
        try {
            Platform.Companion.getClass();
            Platform.f12639a.mo8497f(socketCreateSocket, this.f12315z.f12179c, this.f12309e);
            try {
                this.f12302K = new ll3(ym4.m11675H(socketCreateSocket));
                this.f12303L = new kl3(ym4.m11673F(socketCreateSocket));
            } catch (NullPointerException e) {
                if (nz1.m7903b(e.getMessage(), "throw with null exception")) {
                    throw new IOException(e);
                }
            }
        } catch (ConnectException e2) {
            ConnectException connectException = new ConnectException("Failed to connect to " + this.f12315z.f12179c);
            connectException.initCause(e2);
            throw connectException;
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m8354i(SSLSocket sSLSocket, ConnectionSpec connectionSpec) {
        Protocol protocolM8232a;
        Address address = this.f12315z.f12177a;
        try {
            if (connectionSpec.f11986b) {
                Platform.Companion.getClass();
                Platform.f12639a.mo8491e(sSLSocket, address.f11911i.f12027d, address.f11912j);
            }
            sSLSocket.startHandshake();
            SSLSession session = sSLSocket.getSession();
            Handshake.Companion companion = Handshake.Companion;
            session.getClass();
            companion.getClass();
            Handshake handshakeM8202a = Handshake.Companion.m8202a(session);
            HostnameVerifier hostnameVerifier = address.f11906d;
            hostnameVerifier.getClass();
            boolean zVerify = hostnameVerifier.verify(address.f11911i.f12027d, session);
            int i = 2;
            if (zVerify) {
                CertificatePinner certificatePinner = address.f11907e;
                certificatePinner.getClass();
                this.f12300I = new Handshake(handshakeM8202a.f12017a, handshakeM8202a.f12018b, handshakeM8202a.f12019c, new yb3(certificatePinner, handshakeM8202a, address, i));
                address.f11911i.f12027d.getClass();
                Iterator it = certificatePinner.f11956a.iterator();
                String strMo8492g = null;
                if (it.hasNext()) {
                    ((CertificatePinner.Pin) it.next()).getClass();
                    v74.m10604R0(null, "**.", false);
                    throw null;
                }
                if (connectionSpec.f11986b) {
                    Platform.Companion.getClass();
                    strMo8492g = Platform.f12639a.mo8492g(sSLSocket);
                }
                this.f12299H = sSLSocket;
                this.f12302K = new ll3(ym4.m11675H(sSLSocket));
                this.f12303L = new kl3(ym4.m11673F(sSLSocket));
                if (strMo8492g != null) {
                    Protocol.Companion.getClass();
                    protocolM8232a = Protocol.Companion.m8232a(strMo8492g);
                } else {
                    protocolM8232a = Protocol.HTTP_1_1;
                }
                this.f12301J = protocolM8232a;
                Platform.Companion.getClass();
                Platform.f12639a.getClass();
                return;
            }
            List listM8201a = handshakeM8202a.m8201a();
            if (listM8201a.isEmpty()) {
                throw new SSLPeerUnverifiedException("Hostname " + address.f11911i.f12027d + " not verified (no certificates)");
            }
            Object obj = listM8201a.get(0);
            obj.getClass();
            X509Certificate x509Certificate = (X509Certificate) obj;
            StringBuilder sb = new StringBuilder("\n            |Hostname ");
            sb.append(address.f11911i.f12027d);
            sb.append(" not verified:\n            |    certificate: ");
            CertificatePinner.Companion.getClass();
            StringBuilder sb2 = new StringBuilder("sha256/");
            C1331du c1331du = C1545hu.Companion;
            byte[] encoded = x509Certificate.getPublicKey().getEncoded();
            encoded.getClass();
            sb2.append(C1331du.m3194e(c1331du, encoded).mo3212c("SHA-256").mo3211a());
            sb.append(sb2.toString());
            sb.append("\n            |    DN: ");
            sb.append(x509Certificate.getSubjectDN().getName());
            sb.append("\n            |    subjectAltNames: ");
            sb.append(h10.m4372N0(OkHostnameVerifier.m8521a(x509Certificate, 2), OkHostnameVerifier.m8521a(x509Certificate, 7)));
            sb.append("\n            ");
            throw new SSLPeerUnverifiedException(p74.m8761E0(sb.toString()));
        } catch (Throwable th) {
            Platform.Companion.getClass();
            Platform.f12639a.getClass();
            _UtilJvmKt.m8275c(sSLSocket);
            throw th;
        }
    }

    @Override // okhttp3.internal.connection.RoutePlanner.Plan
    public final boolean isReady() {
        return this.f12301J != null;
    }

    /* JADX INFO: renamed from: j */
    public final RoutePlanner.ConnectResult m8355j() throws IOException {
        Request request;
        Request request2 = this.f12294C;
        request2.getClass();
        Route route = this.f12315z;
        String str = "CONNECT " + _UtilJvmKt.m8281i(route.f12177a.f11911i, true) + " HTTP/1.1";
        while (true) {
            ll3 ll3Var = this.f12302K;
            if (ll3Var == null) {
                nz1.m7896L("source");
                throw null;
            }
            kl3 kl3Var = this.f12303L;
            if (kl3Var == null) {
                nz1.m7896L("sink");
                throw null;
            }
            Http1ExchangeCodec http1ExchangeCodec = new Http1ExchangeCodec(null, this, ll3Var, kl3Var);
            ll3 ll3Var2 = this.f12302K;
            if (ll3Var2 == null) {
                nz1.m7896L("source");
                throw null;
            }
            ze4 ze4VarMo4418c = ll3Var2.f10044a.mo4418c();
            long j = this.f12307c;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            ze4VarMo4418c.mo6320g(j, timeUnit);
            kl3 kl3Var2 = this.f12303L;
            if (kl3Var2 == null) {
                nz1.m7896L("sink");
                throw null;
            }
            kl3Var2.f9332a.mo3070c().mo6320g(this.f12308d, timeUnit);
            http1ExchangeCodec.m8426l(request2.f12122c, str);
            http1ExchangeCodec.mo8401a();
            Response.Builder builderMo8407g = http1ExchangeCodec.mo8407g(false);
            builderMo8407g.getClass();
            builderMo8407g.f12160a = request2;
            Response responseM8244a = builderMo8407g.m8244a();
            int i = responseM8244a.f12152d;
            http1ExchangeCodec.m8425k(responseM8244a);
            if (i == 200) {
                request = null;
                break;
            }
            if (i != 407) {
                gu0.m4318i(n32.m7629e(i, "Unexpected response code for CONNECT: "));
                return null;
            }
            Request requestMo8163c = route.f12177a.f11908f.mo8163c(route, responseM8244a);
            if (requestMo8163c == null) {
                gu0.m4318i("Failed to authenticate with proxy");
                return null;
            }
            if ("close".equalsIgnoreCase(Response.m8240i(RtspHeaders.CONNECTION, responseM8244a))) {
                request = requestMo8163c;
                break;
            }
            request2 = requestMo8163c;
        }
        if (request == null) {
            return new RoutePlanner.ConnectResult(this, null, null, 6);
        }
        Socket socket = this.f12298G;
        if (socket != null) {
            _UtilJvmKt.m8275c(socket);
        }
        int i2 = this.f12293B + 1;
        ConnectionUser connectionUser = this.f12313x;
        if (i2 < 21) {
            connectionUser.mo8337q(route);
            return new RoutePlanner.ConnectResult(this, m8345k(this, i2, request, 0, false, 12), null, 4);
        }
        ProtocolException protocolException = new ProtocolException("Too many tunnel connections attempted: 21");
        connectionUser.mo8334n(route, protocolException);
        return new RoutePlanner.ConnectResult(this, null, protocolException, 2);
    }

    /* JADX INFO: renamed from: l */
    public final ConnectPlan m8356l(List list, SSLSocket sSLSocket) {
        String[] strArr;
        list.getClass();
        int i = this.f12295D;
        int size = list.size();
        for (int i2 = i + 1; i2 < size; i2++) {
            ConnectionSpec connectionSpec = (ConnectionSpec) list.get(i2);
            connectionSpec.getClass();
            if (connectionSpec.f11985a && ((strArr = connectionSpec.f11988d) == null || _UtilCommonKt.m8263h(strArr, sSLSocket.getEnabledProtocols(), qr2.f14347b))) {
                String[] strArr2 = connectionSpec.f11987c;
                if (strArr2 != null) {
                    String[] enabledCipherSuites = sSLSocket.getEnabledCipherSuites();
                    CipherSuite.Companion.getClass();
                    if (!_UtilCommonKt.m8263h(strArr2, enabledCipherSuites, CipherSuite.f11961b)) {
                    }
                }
                return m8345k(this, 0, null, i2, i != -1, 3);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: m */
    public final ConnectPlan m8357m(List list, SSLSocket sSLSocket) throws UnknownServiceException {
        list.getClass();
        if (this.f12295D != -1) {
            return this;
        }
        ConnectPlan connectPlanM8356l = m8356l(list, sSLSocket);
        if (connectPlanM8356l != null) {
            return connectPlanM8356l;
        }
        StringBuilder sb = new StringBuilder("Unable to find acceptable protocols. isFallback=");
        sb.append(this.f12296E);
        sb.append(", modes=");
        sb.append(list);
        String[] enabledProtocols = sSLSocket.getEnabledProtocols();
        enabledProtocols.getClass();
        String string = Arrays.toString(enabledProtocols);
        string.getClass();
        sb.append(", supported protocols=");
        sb.append(string);
        throw new UnknownServiceException(sb.toString());
    }

    @Override // okhttp3.internal.http.ExchangeCodec.Carrier
    /* JADX INFO: renamed from: b */
    public final void mo8347b() {
    }

    @Override // okhttp3.internal.http.ExchangeCodec.Carrier
    /* JADX INFO: renamed from: f */
    public final void mo8351f(RealCall realCall, IOException iOException) {
    }
}
