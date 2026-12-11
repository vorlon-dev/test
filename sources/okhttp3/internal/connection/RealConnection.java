package okhttp3.internal.connection;

import java.io.IOException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.TimeZone;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.Unit;
import okhttp3.Address;
import okhttp3.CertificatePinner;
import okhttp3.Connection;
import okhttp3.Handshake;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Route;
import okhttp3.internal._UtilJvmKt;
import okhttp3.internal.concurrent.Lockable;
import okhttp3.internal.concurrent.TaskQueue;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.http.ExchangeCodec;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.internal.http2.FlowControlListener;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.http2.Http2Connection;
import okhttp3.internal.http2.Http2Stream;
import okhttp3.internal.http2.Http2Writer;
import okhttp3.internal.http2.Settings;
import okhttp3.internal.http2.StreamResetException;
import okhttp3.internal.tls.OkHostnameVerifier;
import p000.InterfaceC0444at;
import p000.InterfaceC3105zs;
import p000.kl3;
import p000.ll3;
import p000.nz1;
import p000.v74;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class RealConnection extends Http2Connection.Listener implements Connection, ExchangeCodec.Carrier, Lockable {
    public static final Companion Companion = new Companion();

    /* JADX INFO: renamed from: A */
    public final ConnectionListener f12367A;

    /* JADX INFO: renamed from: B */
    public Http2Connection f12368B;

    /* JADX INFO: renamed from: C */
    public boolean f12369C;

    /* JADX INFO: renamed from: D */
    public boolean f12370D;

    /* JADX INFO: renamed from: E */
    public int f12371E;

    /* JADX INFO: renamed from: F */
    public int f12372F;

    /* JADX INFO: renamed from: G */
    public int f12373G;

    /* JADX INFO: renamed from: H */
    public int f12374H;

    /* JADX INFO: renamed from: I */
    public final ArrayList f12375I;

    /* JADX INFO: renamed from: J */
    public long f12376J;

    /* JADX INFO: renamed from: b */
    public final TaskRunner f12377b;

    /* JADX INFO: renamed from: c */
    public final RealConnectionPool f12378c;

    /* JADX INFO: renamed from: d */
    public final Route f12379d;

    /* JADX INFO: renamed from: e */
    public final Socket f12380e;

    /* JADX INFO: renamed from: f */
    public final Socket f12381f;

    /* JADX INFO: renamed from: v */
    public final Handshake f12382v;

    /* JADX INFO: renamed from: w */
    public final Protocol f12383w;

    /* JADX INFO: renamed from: x */
    public final InterfaceC0444at f12384x;

    /* JADX INFO: renamed from: y */
    public final InterfaceC3105zs f12385y;

    /* JADX INFO: renamed from: z */
    public final int f12386z;

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
    }

    public RealConnection(TaskRunner taskRunner, RealConnectionPool realConnectionPool, Route route, Socket socket, Socket socket2, Handshake handshake, Protocol protocol, ll3 ll3Var, kl3 kl3Var, int i, ConnectionListener connectionListener) {
        taskRunner.getClass();
        realConnectionPool.getClass();
        route.getClass();
        socket.getClass();
        socket2.getClass();
        protocol.getClass();
        ll3Var.getClass();
        kl3Var.getClass();
        this.f12377b = taskRunner;
        this.f12378c = realConnectionPool;
        this.f12379d = route;
        this.f12380e = socket;
        this.f12381f = socket2;
        this.f12382v = handshake;
        this.f12383w = protocol;
        this.f12384x = ll3Var;
        this.f12385y = kl3Var;
        this.f12386z = i;
        this.f12367A = connectionListener;
        this.f12374H = 1;
        this.f12375I = new ArrayList();
        this.f12376J = Long.MAX_VALUE;
    }

    /* JADX INFO: renamed from: e */
    public static void m8387e(OkHttpClient okHttpClient, Route route, IOException iOException) {
        okHttpClient.getClass();
        route.getClass();
        iOException.getClass();
        if (route.f12178b.type() != Proxy.Type.DIRECT) {
            Address address = route.f12177a;
            address.f11910h.connectFailed(address.f11911i.m8220h(), route.f12178b.address(), iOException);
        }
        RouteDatabase routeDatabase = okHttpClient.f12051C;
        synchronized (routeDatabase) {
            routeDatabase.f12414a.add(route);
        }
    }

    @Override // okhttp3.internal.http2.Http2Connection.Listener
    /* JADX INFO: renamed from: a */
    public final void mo8388a(Http2Connection http2Connection, Settings settings) {
        settings.getClass();
        synchronized (this) {
            try {
                int i = this.f12374H;
                int i2 = (settings.f12612a & 8) != 0 ? settings.f12613b[3] : Integer.MAX_VALUE;
                this.f12374H = i2;
                if (i2 < i) {
                    RealConnectionPool realConnectionPool = this.f12378c;
                    Address address = this.f12379d.f12177a;
                    realConnectionPool.getClass();
                    address.getClass();
                    RealConnectionPool.AddressState addressState = (RealConnectionPool.AddressState) realConnectionPool.f12391d.get(address);
                    if (addressState != null) {
                        realConnectionPool.m8395b(addressState);
                        throw null;
                    }
                } else if (i2 > i) {
                    RealConnectionPool realConnectionPool2 = this.f12378c;
                    realConnectionPool2.f12392e.m8313d(realConnectionPool2.f12393f, 0L);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // okhttp3.internal.http.ExchangeCodec.Carrier
    /* JADX INFO: renamed from: b */
    public final void mo8347b() {
        synchronized (this) {
            this.f12369C = true;
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // okhttp3.internal.http2.Http2Connection.Listener
    /* JADX INFO: renamed from: c */
    public final void mo8389c(Http2Stream http2Stream) {
        http2Stream.m8463c(ErrorCode.REFUSED_STREAM, null);
    }

    @Override // okhttp3.internal.http.ExchangeCodec.Carrier
    public final void cancel() {
        _UtilJvmKt.m8275c(this.f12380e);
    }

    @Override // okhttp3.internal.http.ExchangeCodec.Carrier
    /* JADX INFO: renamed from: d */
    public final Route mo8349d() {
        return this.f12379d;
    }

    @Override // okhttp3.internal.http.ExchangeCodec.Carrier
    /* JADX INFO: renamed from: f */
    public final void mo8351f(RealCall realCall, IOException iOException) {
        synchronized (this) {
            try {
                if (!(iOException instanceof StreamResetException)) {
                    if (!(this.f12368B != null) || (iOException instanceof ConnectionShutdownException)) {
                        this.f12369C = true;
                        if (this.f12372F == 0) {
                            if (iOException != null) {
                                m8387e(realCall.f12351a, this.f12379d, iOException);
                            }
                            this.f12371E++;
                        }
                    }
                } else if (((StreamResetException) iOException).f12614a == ErrorCode.REFUSED_STREAM) {
                    int i = this.f12373G + 1;
                    this.f12373G = i;
                    if (i > 1) {
                        this.f12369C = true;
                        this.f12371E++;
                    }
                } else if (((StreamResetException) iOException).f12614a != ErrorCode.CANCEL || !realCall.f12348E) {
                    this.f12369C = true;
                    this.f12371E++;
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final boolean m8390g(Address address, List list) {
        address.getClass();
        HttpUrl httpUrl = address.f11911i;
        TimeZone timeZone = _UtilJvmKt.f12194a;
        if (this.f12375I.size() < this.f12374H && !this.f12369C) {
            Route route = this.f12379d;
            Address address2 = route.f12177a;
            Address address3 = route.f12177a;
            if (address2.m8162a(address)) {
                String str = httpUrl.f12027d;
                String str2 = httpUrl.f12027d;
                if (!nz1.m7903b(str, address3.f11911i.f12027d)) {
                    if (this.f12368B != null && list != null && !list.isEmpty()) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            Route route2 = (Route) it.next();
                            Proxy.Type type = route2.f12178b.type();
                            Proxy.Type type2 = Proxy.Type.DIRECT;
                            if (type == type2 && route.f12178b.type() == type2 && nz1.m7903b(route.f12179c, route2.f12179c)) {
                                if (address.f11906d != OkHostnameVerifier.f12677a) {
                                    break;
                                }
                                TimeZone timeZone2 = _UtilJvmKt.f12194a;
                                HttpUrl httpUrl2 = address3.f11911i;
                                if (httpUrl.f12028e != httpUrl2.f12028e) {
                                    break;
                                }
                                boolean zM7903b = nz1.m7903b(str2, httpUrl2.f12027d);
                                Handshake handshake = this.f12382v;
                                if (!zM7903b) {
                                    if (!this.f12370D && handshake != null) {
                                        List listM8201a = handshake.m8201a();
                                        if (!listM8201a.isEmpty()) {
                                            Object obj = listM8201a.get(0);
                                            obj.getClass();
                                            if (!OkHostnameVerifier.m8523c(str2, (X509Certificate) obj)) {
                                                break;
                                            }
                                        } else {
                                            break;
                                        }
                                    } else {
                                        break;
                                        break;
                                    }
                                }
                                try {
                                    CertificatePinner certificatePinner = address.f11907e;
                                    certificatePinner.getClass();
                                    handshake.getClass();
                                    List listM8201a2 = handshake.m8201a();
                                    str2.getClass();
                                    listM8201a2.getClass();
                                    Iterator it2 = certificatePinner.f11956a.iterator();
                                    if (!it2.hasNext()) {
                                        return true;
                                    }
                                    ((CertificatePinner.Pin) it2.next()).getClass();
                                    v74.m10604R0(null, "**.", false);
                                    throw null;
                                } catch (SSLPeerUnverifiedException unused) {
                                    break;
                                }
                            }
                        }
                    }
                } else {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m8391h(boolean z) {
        long j;
        TimeZone timeZone = _UtilJvmKt.f12194a;
        long jNanoTime = System.nanoTime();
        if (this.f12380e.isClosed() || this.f12381f.isClosed() || this.f12381f.isInputShutdown() || this.f12381f.isOutputShutdown()) {
            return false;
        }
        Http2Connection http2Connection = this.f12368B;
        if (http2Connection != null) {
            synchronized (http2Connection) {
                if (http2Connection.f12538f) {
                    return false;
                }
                return http2Connection.f12521D >= http2Connection.f12520C || jNanoTime < http2Connection.f12522E;
            }
        }
        synchronized (this) {
            j = jNanoTime - this.f12376J;
        }
        if (j < 10000000000L || !z) {
            return true;
        }
        Socket socket = this.f12381f;
        InterfaceC0444at interfaceC0444at = this.f12384x;
        socket.getClass();
        interfaceC0444at.getClass();
        try {
            int soTimeout = socket.getSoTimeout();
            try {
                socket.setSoTimeout(1);
                return !interfaceC0444at.mo1224e();
            } finally {
                socket.setSoTimeout(soTimeout);
            }
        } catch (SocketTimeoutException unused) {
            return true;
        } catch (IOException unused2) {
            return false;
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m8392i() throws SocketException {
        this.f12376J = System.nanoTime();
        Protocol protocol = this.f12383w;
        if (protocol == Protocol.HTTP_2 || protocol == Protocol.H2_PRIOR_KNOWLEDGE) {
            this.f12381f.setSoTimeout(0);
            Object obj = this.f12367A;
            FlowControlListener flowControlListener = obj instanceof FlowControlListener ? (FlowControlListener) obj : null;
            if (flowControlListener == null) {
                flowControlListener = FlowControlListener.None.f12486a;
            }
            Http2Connection.Builder builder = new Http2Connection.Builder(this.f12377b);
            Socket socket = this.f12381f;
            String str = this.f12379d.f12177a.f11911i.f12027d;
            InterfaceC0444at interfaceC0444at = this.f12384x;
            InterfaceC3105zs interfaceC3105zs = this.f12385y;
            socket.getClass();
            str.getClass();
            interfaceC0444at.getClass();
            interfaceC3105zs.getClass();
            builder.f12545b = socket;
            builder.f12546c = _UtilJvmKt.f12195b + ' ' + str;
            builder.f12547d = interfaceC0444at;
            builder.f12548e = interfaceC3105zs;
            builder.f12549f = this;
            builder.f12551h = this.f12386z;
            builder.f12552i = flowControlListener;
            Http2Connection http2Connection = new Http2Connection(builder);
            this.f12368B = http2Connection;
            Http2Connection.Companion.getClass();
            Settings settings = Http2Connection.f12517P;
            this.f12374H = (settings.f12612a & 8) != 0 ? settings.f12613b[3] : Integer.MAX_VALUE;
            Http2Writer http2Writer = http2Connection.f12530M;
            synchronized (http2Writer) {
                try {
                    if (http2Writer.f12602d) {
                        throw new IOException("closed");
                    }
                    Logger logger = Http2Writer.f12598f;
                    if (logger.isLoggable(Level.FINE)) {
                        logger.fine(_UtilJvmKt.m8276d(">> CONNECTION " + Http2.f12513a.mo3214e(), new Object[0]));
                    }
                    http2Writer.f12599a.mo6863w(Http2.f12513a);
                    http2Writer.f12599a.flush();
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    throw th;
                }
            }
            Http2Writer http2Writer2 = http2Connection.f12530M;
            Settings settings2 = http2Connection.f12524G;
            http2Writer2.getClass();
            settings2.getClass();
            synchronized (http2Writer2) {
                try {
                    if (http2Writer2.f12602d) {
                        throw new IOException("closed");
                    }
                    http2Writer2.m8477o(0, Integer.bitCount(settings2.f12612a) * 6, 4, 0);
                    for (int i = 0; i < 10; i++) {
                        boolean z = true;
                        if (((1 << i) & settings2.f12612a) == 0) {
                            z = false;
                        }
                        if (z) {
                            http2Writer2.f12599a.writeShort(i);
                            http2Writer2.f12599a.writeInt(settings2.f12613b[i]);
                        }
                    }
                    http2Writer2.f12599a.flush();
                    Unit unit2 = Unit.INSTANCE;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            int iM8480a = http2Connection.f12524G.m8480a();
            if (iM8480a != 65535) {
                http2Connection.f12530M.m8474S(0, iM8480a - 65535);
            }
            TaskQueue.m8309c(http2Connection.f12539v.m8319d(), http2Connection.f12535c, 0L, http2Connection.f12531N, 6);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Connection{");
        Route route = this.f12379d;
        sb.append(route.f12177a.f11911i.f12027d);
        sb.append(':');
        sb.append(route.f12177a.f11911i.f12028e);
        sb.append(", proxy=");
        sb.append(route.f12178b);
        sb.append(" hostAddress=");
        sb.append(route.f12179c);
        sb.append(" cipherSuite=");
        Handshake handshake = this.f12382v;
        sb.append(handshake != null ? handshake.f12018b : "none");
        sb.append(" protocol=");
        sb.append(this.f12383w);
        sb.append('}');
        return sb.toString();
    }
}
