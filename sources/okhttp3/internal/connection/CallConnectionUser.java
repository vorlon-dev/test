package okhttp3.internal.connection;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.List;
import java.util.TimeZone;
import okhttp3.Connection;
import okhttp3.EventListener;
import okhttp3.HttpUrl;
import okhttp3.Route;
import okhttp3.internal._UtilJvmKt;
import okhttp3.internal.http.RealInterceptorChain;
import p000.C0522cg;
import p000.nz1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class CallConnectionUser implements ConnectionUser {

    /* JADX INFO: renamed from: a */
    public final RealCall f12289a;

    /* JADX INFO: renamed from: b */
    public final RealInterceptorChain f12290b;

    public CallConnectionUser(RealCall realCall, ConnectionListener connectionListener, RealInterceptorChain realInterceptorChain) {
        this.f12289a = realCall;
        this.f12290b = realInterceptorChain;
    }

    @Override // okhttp3.internal.connection.ConnectionUser
    /* JADX INFO: renamed from: a */
    public final void mo8321a(RealConnection realConnection) {
        realConnection.getClass();
    }

    @Override // okhttp3.internal.connection.ConnectionUser
    /* JADX INFO: renamed from: b */
    public final boolean mo8322b() {
        return this.f12289a.f12348E;
    }

    @Override // okhttp3.internal.connection.ConnectionUser
    /* JADX INFO: renamed from: c */
    public final void mo8323c(String str, List list) {
        this.f12289a.f12355e.getClass();
    }

    @Override // okhttp3.internal.connection.ConnectionUser
    /* JADX INFO: renamed from: d */
    public final void mo8324d(HttpUrl httpUrl) {
        httpUrl.getClass();
        this.f12289a.f12355e.getClass();
    }

    @Override // okhttp3.internal.connection.ConnectionUser
    /* JADX INFO: renamed from: e */
    public final void mo8325e(HttpUrl httpUrl, List list) {
        httpUrl.getClass();
        this.f12289a.f12355e.getClass();
    }

    @Override // okhttp3.internal.connection.ConnectionUser
    /* JADX INFO: renamed from: f */
    public final void mo8326f() {
        this.f12289a.f12355e.getClass();
    }

    @Override // okhttp3.internal.connection.ConnectionUser
    /* JADX INFO: renamed from: g */
    public final void mo8327g(Connection connection, Route route) {
        connection.getClass();
        route.getClass();
    }

    @Override // okhttp3.internal.connection.ConnectionUser
    /* JADX INFO: renamed from: h */
    public final void mo8328h(RealConnection realConnection) {
        realConnection.getClass();
        TimeZone timeZone = _UtilJvmKt.f12194a;
        RealCall realCall = this.f12289a;
        if (realCall.f12360y != null) {
            C0522cg.m1953m("Check failed.");
        } else {
            realCall.f12360y = realConnection;
            realConnection.f12375I.add(new RealCall.CallReference(realCall, realCall.f12358w));
        }
    }

    @Override // okhttp3.internal.connection.ConnectionUser
    /* JADX INFO: renamed from: j */
    public final boolean mo8330j() {
        return !nz1.m7903b(this.f12290b.f12441e.f12121b, "GET");
    }

    @Override // okhttp3.internal.connection.ConnectionUser
    /* JADX INFO: renamed from: k */
    public final void mo8331k(String str) {
        this.f12289a.f12355e.getClass();
    }

    @Override // okhttp3.internal.connection.ConnectionUser
    /* JADX INFO: renamed from: m */
    public final void mo8333m(ConnectPlan connectPlan) {
        this.f12289a.f12350G.remove(connectPlan);
    }

    @Override // okhttp3.internal.connection.ConnectionUser
    /* JADX INFO: renamed from: n */
    public final void mo8334n(Route route, IOException iOException) {
        route.getClass();
        EventListener eventListener = this.f12289a.f12355e;
        InetSocketAddress inetSocketAddress = route.f12179c;
        eventListener.getClass();
        inetSocketAddress.getClass();
    }

    @Override // okhttp3.internal.connection.ConnectionUser
    /* JADX INFO: renamed from: o */
    public final void mo8335o() {
        this.f12289a.f12355e.getClass();
    }

    @Override // okhttp3.internal.connection.ConnectionUser
    /* JADX INFO: renamed from: p */
    public final Socket mo8336p() {
        return this.f12289a.m8385j();
    }

    @Override // okhttp3.internal.connection.ConnectionUser
    /* JADX INFO: renamed from: q */
    public final void mo8337q(Route route) {
        route.getClass();
        EventListener eventListener = this.f12289a.f12355e;
        InetSocketAddress inetSocketAddress = route.f12179c;
        eventListener.getClass();
        inetSocketAddress.getClass();
    }

    @Override // okhttp3.internal.connection.ConnectionUser
    /* JADX INFO: renamed from: s */
    public final RealConnection mo8339s() {
        return this.f12289a.f12360y;
    }

    @Override // okhttp3.internal.connection.ConnectionUser
    /* JADX INFO: renamed from: t */
    public final void mo8340t(RealConnection realConnection) {
        this.f12289a.f12355e.getClass();
    }

    @Override // okhttp3.internal.connection.ConnectionUser
    /* JADX INFO: renamed from: u */
    public final void mo8341u(Route route) {
        route.getClass();
        RouteDatabase routeDatabase = this.f12289a.f12351a.f12051C;
        synchronized (routeDatabase) {
            routeDatabase.f12414a.remove(route);
        }
    }

    @Override // okhttp3.internal.connection.ConnectionUser
    /* JADX INFO: renamed from: v */
    public final void mo8342v(Connection connection) {
        connection.getClass();
        this.f12289a.f12355e.getClass();
    }

    @Override // okhttp3.internal.connection.ConnectionUser
    /* JADX INFO: renamed from: w */
    public final void mo8343w(Route route) {
        route.getClass();
        EventListener eventListener = this.f12289a.f12355e;
        InetSocketAddress inetSocketAddress = route.f12179c;
        eventListener.getClass();
        inetSocketAddress.getClass();
    }

    @Override // okhttp3.internal.connection.ConnectionUser
    /* JADX INFO: renamed from: x */
    public final void mo8344x(ConnectPlan connectPlan) {
        this.f12289a.f12350G.add(connectPlan);
    }

    @Override // okhttp3.internal.connection.ConnectionUser
    /* JADX INFO: renamed from: i */
    public final void mo8329i(RealConnection realConnection) {
    }

    @Override // okhttp3.internal.connection.ConnectionUser
    /* JADX INFO: renamed from: l */
    public final void mo8332l(RealConnection realConnection) {
    }

    @Override // okhttp3.internal.connection.ConnectionUser
    /* JADX INFO: renamed from: r */
    public final void mo8338r(RealConnection realConnection) {
    }
}
