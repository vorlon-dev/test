package okhttp3.internal.connection;

import java.io.IOException;
import java.net.Socket;
import java.util.List;
import okhttp3.Connection;
import okhttp3.HttpUrl;
import okhttp3.Route;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public interface ConnectionUser {
    /* JADX INFO: renamed from: a */
    void mo8321a(RealConnection realConnection);

    /* JADX INFO: renamed from: b */
    boolean mo8322b();

    /* JADX INFO: renamed from: c */
    void mo8323c(String str, List list);

    /* JADX INFO: renamed from: d */
    void mo8324d(HttpUrl httpUrl);

    /* JADX INFO: renamed from: e */
    void mo8325e(HttpUrl httpUrl, List list);

    /* JADX INFO: renamed from: f */
    void mo8326f();

    /* JADX INFO: renamed from: g */
    void mo8327g(Connection connection, Route route);

    /* JADX INFO: renamed from: h */
    void mo8328h(RealConnection realConnection);

    /* JADX INFO: renamed from: i */
    void mo8329i(RealConnection realConnection);

    /* JADX INFO: renamed from: j */
    boolean mo8330j();

    /* JADX INFO: renamed from: k */
    void mo8331k(String str);

    /* JADX INFO: renamed from: l */
    void mo8332l(RealConnection realConnection);

    /* JADX INFO: renamed from: m */
    void mo8333m(ConnectPlan connectPlan);

    /* JADX INFO: renamed from: n */
    void mo8334n(Route route, IOException iOException);

    /* JADX INFO: renamed from: o */
    void mo8335o();

    /* JADX INFO: renamed from: p */
    Socket mo8336p();

    /* JADX INFO: renamed from: q */
    void mo8337q(Route route);

    /* JADX INFO: renamed from: r */
    void mo8338r(RealConnection realConnection);

    /* JADX INFO: renamed from: s */
    RealConnection mo8339s();

    /* JADX INFO: renamed from: t */
    void mo8340t(RealConnection realConnection);

    /* JADX INFO: renamed from: u */
    void mo8341u(Route route);

    /* JADX INFO: renamed from: v */
    void mo8342v(Connection connection);

    /* JADX INFO: renamed from: w */
    void mo8343w(Route route);

    /* JADX INFO: renamed from: x */
    void mo8344x(ConnectPlan connectPlan);
}
