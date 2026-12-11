package okhttp3.internal.connection;

import androidx.media3.exoplayer.rtsp.RtspHeaders;
import java.io.IOException;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.net.UnknownServiceException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import okhttp3.Address;
import okhttp3.ConnectionSpec;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.Route;
import okhttp3.internal._HeadersCommonKt;
import okhttp3.internal._HostnamesCommonKt;
import okhttp3.internal._UtilCommonKt;
import okhttp3.internal._UtilJvmKt;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.platform.Platform;
import p000.C0522cg;
import p000.C2869ud;
import p000.a82;
import p000.gu0;
import p000.h10;
import p000.jd1;
import p000.n32;
import p000.nz1;
import p000.qg1;
import p000.rm3;
import p000.xh2;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class RealRoutePlanner implements RoutePlanner {

    /* JADX INFO: renamed from: a */
    public final TaskRunner f12397a;

    /* JADX INFO: renamed from: b */
    public final RealConnectionPool f12398b;

    /* JADX INFO: renamed from: c */
    public final int f12399c;

    /* JADX INFO: renamed from: d */
    public final int f12400d;

    /* JADX INFO: renamed from: e */
    public final int f12401e;

    /* JADX INFO: renamed from: f */
    public final int f12402f;

    /* JADX INFO: renamed from: g */
    public final int f12403g;

    /* JADX INFO: renamed from: h */
    public final boolean f12404h;

    /* JADX INFO: renamed from: i */
    public final boolean f12405i;

    /* JADX INFO: renamed from: j */
    public final Address f12406j;

    /* JADX INFO: renamed from: k */
    public final RouteDatabase f12407k;

    /* JADX INFO: renamed from: l */
    public final ConnectionUser f12408l;

    /* JADX INFO: renamed from: m */
    public RouteSelector.Selection f12409m;

    /* JADX INFO: renamed from: n */
    public RouteSelector f12410n;

    /* JADX INFO: renamed from: o */
    public Route f12411o;

    /* JADX INFO: renamed from: p */
    public final C2869ud f12412p;

    public RealRoutePlanner(TaskRunner taskRunner, RealConnectionPool realConnectionPool, int i, int i2, int i3, int i4, int i5, boolean z, boolean z2, Address address, RouteDatabase routeDatabase, ConnectionUser connectionUser) {
        taskRunner.getClass();
        realConnectionPool.getClass();
        address.getClass();
        routeDatabase.getClass();
        connectionUser.getClass();
        this.f12397a = taskRunner;
        this.f12398b = realConnectionPool;
        this.f12399c = i;
        this.f12400d = i2;
        this.f12401e = i3;
        this.f12402f = i4;
        this.f12403g = i5;
        this.f12404h = z;
        this.f12405i = z2;
        this.f12406j = address;
        this.f12407k = routeDatabase;
        this.f12408l = connectionUser;
        this.f12412p = new C2869ud();
    }

    @Override // okhttp3.internal.connection.RoutePlanner
    /* JADX INFO: renamed from: a */
    public final boolean mo8371a(RealConnection realConnection) {
        RouteSelector routeSelector;
        Route route;
        if (this.f12412p.isEmpty() && this.f12411o == null) {
            if (realConnection != null) {
                synchronized (realConnection) {
                    route = null;
                    if (realConnection.f12371E == 0 && realConnection.f12369C && _UtilJvmKt.m8273a(realConnection.f12379d.f12177a.f11911i, this.f12406j.f11911i)) {
                        route = realConnection.f12379d;
                    }
                }
                if (route != null) {
                    this.f12411o = route;
                    return true;
                }
            }
            RouteSelector.Selection selection = this.f12409m;
            if ((selection == null || selection.f12427b >= selection.f12426a.size()) && (routeSelector = this.f12410n) != null) {
                return routeSelector.m8399a();
            }
        }
        return true;
    }

    @Override // okhttp3.internal.connection.RoutePlanner
    /* JADX INFO: renamed from: b */
    public final boolean mo8372b() {
        return this.f12408l.mo8322b();
    }

    @Override // okhttp3.internal.connection.RoutePlanner
    /* JADX INFO: renamed from: c */
    public final Address mo8373c() {
        return this.f12406j;
    }

    @Override // okhttp3.internal.connection.RoutePlanner
    /* JADX INFO: renamed from: d */
    public final C2869ud mo8374d() {
        return this.f12412p;
    }

    @Override // okhttp3.internal.connection.RoutePlanner
    /* JADX INFO: renamed from: e */
    public final RoutePlanner.Plan mo8375e() throws IOException {
        boolean z;
        Socket socketMo8336p;
        ReusePlan reusePlan;
        RealConnection realConnectionMo8339s = this.f12408l.mo8339s();
        if (realConnectionMo8339s == null) {
            reusePlan = null;
        } else {
            boolean zM8391h = realConnectionMo8339s.m8391h(this.f12408l.mo8330j());
            synchronized (realConnectionMo8339s) {
                boolean z2 = realConnectionMo8339s.f12369C;
                try {
                    if (!zM8391h) {
                        z = !z2;
                        realConnectionMo8339s.f12369C = true;
                        socketMo8336p = this.f12408l.mo8336p();
                    } else if (z2 || !mo8376f(realConnectionMo8339s.f12379d.f12177a.f11911i)) {
                        z = false;
                        socketMo8336p = this.f12408l.mo8336p();
                    } else {
                        z = false;
                        socketMo8336p = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.f12408l.mo8339s() == null) {
                if (socketMo8336p != null) {
                    _UtilJvmKt.m8275c(socketMo8336p);
                }
                this.f12408l.mo8340t(realConnectionMo8339s);
                this.f12408l.mo8329i(realConnectionMo8339s);
                if (socketMo8336p != null) {
                    this.f12408l.mo8338r(realConnectionMo8339s);
                } else if (z) {
                    this.f12408l.mo8332l(realConnectionMo8339s);
                }
                reusePlan = null;
            } else {
                if (socketMo8336p != null) {
                    C0522cg.m1953m("Check failed.");
                    return null;
                }
                reusePlan = new ReusePlan(realConnectionMo8339s);
            }
        }
        if (reusePlan != null) {
            return reusePlan;
        }
        ReusePlan reusePlanM8398i = m8398i(null, null);
        if (reusePlanM8398i != null) {
            return reusePlanM8398i;
        }
        if (!this.f12412p.isEmpty()) {
            return (RoutePlanner.Plan) this.f12412p.removeFirst();
        }
        ConnectPlan connectPlanM8396g = m8396g();
        ReusePlan reusePlanM8398i2 = m8398i(connectPlanM8396g, connectPlanM8396g.f12292A);
        return reusePlanM8398i2 != null ? reusePlanM8398i2 : connectPlanM8396g;
    }

    @Override // okhttp3.internal.connection.RoutePlanner
    /* JADX INFO: renamed from: f */
    public final boolean mo8376f(HttpUrl httpUrl) {
        httpUrl.getClass();
        HttpUrl httpUrl2 = this.f12406j.f11911i;
        return httpUrl.f12028e == httpUrl2.f12028e && nz1.m7903b(httpUrl.f12027d, httpUrl2.f12027d);
    }

    /* JADX INFO: renamed from: g */
    public final ConnectPlan m8396g() throws IOException {
        String hostAddress;
        int port;
        List listM6422c;
        boolean zContains;
        Route route = this.f12411o;
        if (route != null) {
            this.f12411o = null;
            return m8397h(route, null);
        }
        RouteSelector.Selection selection = this.f12409m;
        if (selection != null && selection.f12427b < selection.f12426a.size()) {
            int i = selection.f12427b;
            ArrayList arrayList = selection.f12426a;
            if (i >= arrayList.size()) {
                qg1.m9207o();
                return null;
            }
            int i2 = selection.f12427b;
            selection.f12427b = i2 + 1;
            return m8397h((Route) arrayList.get(i2), null);
        }
        RouteSelector routeSelector = this.f12410n;
        if (routeSelector == null) {
            routeSelector = new RouteSelector(this.f12406j, this.f12407k, this.f12408l, this.f12405i);
            this.f12410n = routeSelector;
        }
        if (!routeSelector.m8399a()) {
            gu0.m4318i("exhausted all routes");
            return null;
        }
        if (!routeSelector.m8399a()) {
            qg1.m9207o();
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        while (routeSelector.f12423f < routeSelector.f12422e.size()) {
            Address address = routeSelector.f12418a;
            if (routeSelector.f12423f >= routeSelector.f12422e.size()) {
                throw new SocketException("No route to " + address.f11911i.f12027d + "; exhausted proxy configurations: " + routeSelector.f12422e);
            }
            List list = routeSelector.f12422e;
            int i3 = routeSelector.f12423f;
            routeSelector.f12423f = i3 + 1;
            Proxy proxy = (Proxy) list.get(i3);
            ConnectionUser connectionUser = routeSelector.f12420c;
            ArrayList arrayList3 = new ArrayList();
            routeSelector.f12424g = arrayList3;
            if (proxy.type() == Proxy.Type.DIRECT || proxy.type() == Proxy.Type.SOCKS) {
                HttpUrl httpUrl = address.f11911i;
                hostAddress = httpUrl.f12027d;
                port = httpUrl.f12028e;
            } else {
                SocketAddress socketAddressAddress = proxy.address();
                if (!(socketAddressAddress instanceof InetSocketAddress)) {
                    xh2.m11309o(socketAddressAddress.getClass(), "Proxy.address() is not an InetSocketAddress: ");
                    return null;
                }
                InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddressAddress;
                RouteSelector.Companion.getClass();
                InetAddress address2 = inetSocketAddress.getAddress();
                if (address2 == null) {
                    hostAddress = inetSocketAddress.getHostName();
                    hostAddress.getClass();
                } else {
                    hostAddress = address2.getHostAddress();
                    hostAddress.getClass();
                }
                port = inetSocketAddress.getPort();
            }
            if (1 > port || port >= 65536) {
                throw new SocketException("No route to " + hostAddress + ':' + port + "; port is out of range");
            }
            if (proxy.type() == Proxy.Type.SOCKS) {
                arrayList3.add(InetSocketAddress.createUnresolved(hostAddress, port));
            } else {
                rm3 rm3Var = _HostnamesCommonKt.f12191a;
                hostAddress.getClass();
                if (_HostnamesCommonKt.f12191a.m9609b(hostAddress)) {
                    listM6422c = jd1.m6413S(InetAddress.getByName(hostAddress));
                } else {
                    connectionUser.mo8331k(hostAddress);
                    List listMo6499b = address.f11903a.mo6499b(hostAddress);
                    if (listMo6499b.isEmpty()) {
                        throw new UnknownHostException(address.f11903a + " returned no addresses for " + hostAddress);
                    }
                    connectionUser.mo8323c(hostAddress, listMo6499b);
                    listM6422c = listMo6499b;
                }
                if (routeSelector.f12421d && listM6422c.size() >= 2) {
                    ArrayList arrayList4 = new ArrayList();
                    ArrayList arrayList5 = new ArrayList();
                    for (Object obj : listM6422c) {
                        if (((InetAddress) obj) instanceof Inet6Address) {
                            arrayList4.add(obj);
                        } else {
                            arrayList5.add(obj);
                        }
                    }
                    if (!arrayList4.isEmpty() && !arrayList5.isEmpty()) {
                        byte[] bArr = _UtilCommonKt.f12192a;
                        Iterator it = arrayList4.iterator();
                        Iterator it2 = arrayList5.iterator();
                        a82 a82VarM6405E = jd1.m6405E();
                        while (true) {
                            if (!it.hasNext() && !it2.hasNext()) {
                                break;
                            }
                            if (it.hasNext()) {
                                a82VarM6405E.add(it.next());
                            }
                            if (it2.hasNext()) {
                                a82VarM6405E.add(it2.next());
                            }
                        }
                        listM6422c = jd1.m6422c(a82VarM6405E);
                    }
                }
                Iterator it3 = listM6422c.iterator();
                while (it3.hasNext()) {
                    arrayList3.add(new InetSocketAddress((InetAddress) it3.next(), port));
                }
            }
            Iterator it4 = routeSelector.f12424g.iterator();
            while (it4.hasNext()) {
                Route route2 = new Route(routeSelector.f12418a, proxy, (InetSocketAddress) it4.next());
                RouteDatabase routeDatabase = routeSelector.f12419b;
                synchronized (routeDatabase) {
                    zContains = routeDatabase.f12414a.contains(route2);
                }
                if (zContains) {
                    routeSelector.f12425h.add(route2);
                } else {
                    arrayList2.add(route2);
                }
            }
            if (!arrayList2.isEmpty()) {
                break;
            }
        }
        if (arrayList2.isEmpty()) {
            h10.m4392v0(routeSelector.f12425h, arrayList2);
            routeSelector.f12425h.clear();
        }
        RouteSelector.Selection selection2 = new RouteSelector.Selection(arrayList2);
        this.f12409m = selection2;
        if (this.f12408l.mo8322b()) {
            gu0.m4318i("Canceled");
            return null;
        }
        if (selection2.f12427b >= arrayList2.size()) {
            qg1.m9207o();
            return null;
        }
        int i4 = selection2.f12427b;
        selection2.f12427b = i4 + 1;
        return m8397h((Route) arrayList2.get(i4), arrayList2);
    }

    /* JADX INFO: renamed from: h */
    public final ConnectPlan m8397h(Route route, ArrayList arrayList) throws UnknownServiceException {
        Protocol protocol = Protocol.H2_PRIOR_KNOWLEDGE;
        route.getClass();
        Address address = route.f12177a;
        if (address.f11905c == null) {
            if (!address.f11913k.contains(ConnectionSpec.f11984h)) {
                throw new UnknownServiceException("CLEARTEXT communication not enabled for client");
            }
            String str = route.f12177a.f11911i.f12027d;
            Platform.Companion.getClass();
            if (!Platform.f12639a.mo8494i(str)) {
                throw new UnknownServiceException(n32.m7633i("CLEARTEXT communication to ", str, " not permitted by network security policy"));
            }
        } else if (address.f11912j.contains(protocol)) {
            throw new UnknownServiceException("H2_PRIOR_KNOWLEDGE cannot be used with HTTPS");
        }
        Request request = null;
        if (route.f12178b.type() == Proxy.Type.HTTP) {
            Address address2 = route.f12177a;
            if (address2.f11905c != null || address2.f11912j.contains(protocol)) {
                Request.Builder builder = new Request.Builder();
                HttpUrl httpUrl = route.f12177a.f11911i;
                httpUrl.getClass();
                builder.f12126a = httpUrl;
                builder.m8235b("CONNECT", null);
                Address address3 = route.f12177a;
                builder.m8234a("Host", _UtilJvmKt.m8281i(address3.f11911i, true));
                builder.m8234a("Proxy-Connection", "Keep-Alive");
                builder.m8234a(RtspHeaders.USER_AGENT, "okhttp/5.1.0");
                Request request2 = new Request(builder);
                Response.Builder builder2 = new Response.Builder();
                builder2.f12160a = request2;
                builder2.f12161b = Protocol.HTTP_1_1;
                builder2.f12162c = 407;
                builder2.f12163d = "Preemptive Authenticate";
                builder2.f12170k = -1L;
                builder2.f12171l = -1L;
                Headers.Builder builder3 = builder2.f12165f;
                builder3.getClass();
                _HeadersCommonKt.m8252b(RtspHeaders.PROXY_AUTHENTICATE);
                _HeadersCommonKt.m8253c("OkHttp-Preemptive", RtspHeaders.PROXY_AUTHENTICATE);
                builder3.m8212d(RtspHeaders.PROXY_AUTHENTICATE);
                _HeadersCommonKt.m8251a(builder3, RtspHeaders.PROXY_AUTHENTICATE, "OkHttp-Preemptive");
                Request requestMo8163c = address3.f11908f.mo8163c(route, builder2.m8244a());
                request = requestMo8163c == null ? request2 : requestMo8163c;
            }
        }
        return new ConnectPlan(this.f12397a, this.f12398b, this.f12399c, this.f12400d, this.f12401e, this.f12402f, this.f12403g, this.f12404h, this.f12408l, this, route, arrayList, 0, request, -1, false);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x004b A[Catch: all -> 0x0049, TryCatch #0 {all -> 0x0049, blocks: (B:14:0x003e, B:22:0x004b, B:25:0x0052), top: B:51:0x003e }] */
    /* JADX WARN: Code duplicated, block: B:24:0x0051  */
    /* JADX WARN: Code duplicated, block: B:25:0x0052 A[Catch: all -> 0x0049, TRY_LEAVE, TryCatch #0 {all -> 0x0049, blocks: (B:14:0x003e, B:22:0x004b, B:25:0x0052), top: B:51:0x003e }] */
    /* JADX INFO: renamed from: i */
    public final ReusePlan m8398i(ConnectPlan connectPlan, List list) {
        RealConnection realConnection;
        boolean z;
        Socket socketMo8336p;
        RealConnectionPool realConnectionPool = this.f12398b;
        boolean zMo8330j = this.f12408l.mo8330j();
        Address address = this.f12406j;
        ConnectionUser connectionUser = this.f12408l;
        boolean z2 = connectPlan != null && connectPlan.isReady();
        realConnectionPool.getClass();
        address.getClass();
        connectionUser.getClass();
        Iterator it = realConnectionPool.f12394g.iterator();
        it.getClass();
        while (true) {
            if (!it.hasNext()) {
                realConnection = null;
                break;
            }
            realConnection = (RealConnection) it.next();
            realConnection.getClass();
            synchronized (realConnection) {
                if (z2) {
                    try {
                        if (!(realConnection.f12368B != null)) {
                            z = false;
                        } else if (realConnection.m8390g(address, list)) {
                            connectionUser.mo8328h(realConnection);
                            z = true;
                        } else {
                            z = false;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                } else if (realConnection.m8390g(address, list)) {
                    z = false;
                } else {
                    connectionUser.mo8328h(realConnection);
                    z = true;
                }
            }
            if (z) {
                if (realConnection.m8391h(zMo8330j)) {
                    break;
                }
                synchronized (realConnection) {
                    realConnection.f12369C = true;
                    socketMo8336p = connectionUser.mo8336p();
                }
                if (socketMo8336p != null) {
                    _UtilJvmKt.m8275c(socketMo8336p);
                }
            }
        }
        if (realConnection == null) {
            return null;
        }
        if (connectPlan != null) {
            this.f12411o = connectPlan.f12315z;
            Socket socket = connectPlan.f12299H;
            if (socket != null) {
                _UtilJvmKt.m8275c(socket);
            }
        }
        this.f12408l.mo8342v(realConnection);
        this.f12408l.mo8321a(realConnection);
        return new ReusePlan(realConnection);
    }
}
