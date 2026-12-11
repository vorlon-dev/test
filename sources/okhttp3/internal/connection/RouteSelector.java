package okhttp3.internal.connection;

import java.net.Proxy;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import okhttp3.Address;
import okhttp3.HttpUrl;
import okhttp3.internal._UtilJvmKt;
import p000.jd1;
import p000.mr0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class RouteSelector {
    public static final Companion Companion = new Companion();

    /* JADX INFO: renamed from: a */
    public final Address f12418a;

    /* JADX INFO: renamed from: b */
    public final RouteDatabase f12419b;

    /* JADX INFO: renamed from: c */
    public final ConnectionUser f12420c;

    /* JADX INFO: renamed from: d */
    public final boolean f12421d;

    /* JADX INFO: renamed from: e */
    public final List f12422e;

    /* JADX INFO: renamed from: f */
    public int f12423f;

    /* JADX INFO: renamed from: g */
    public List f12424g;

    /* JADX INFO: renamed from: h */
    public final ArrayList f12425h;

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Selection {

        /* JADX INFO: renamed from: a */
        public final ArrayList f12426a;

        /* JADX INFO: renamed from: b */
        public int f12427b;

        public Selection(ArrayList arrayList) {
            this.f12426a = arrayList;
        }
    }

    public RouteSelector(Address address, RouteDatabase routeDatabase, ConnectionUser connectionUser, boolean z) {
        List listM8283k;
        address.getClass();
        routeDatabase.getClass();
        connectionUser.getClass();
        this.f12418a = address;
        this.f12419b = routeDatabase;
        this.f12420c = connectionUser;
        this.f12421d = z;
        mr0 mr0Var = mr0.f10746a;
        this.f12422e = mr0Var;
        this.f12424g = mr0Var;
        this.f12425h = new ArrayList();
        HttpUrl httpUrl = address.f11911i;
        Proxy proxy = address.f11909g;
        connectionUser.mo8324d(httpUrl);
        if (proxy != null) {
            listM8283k = jd1.m6413S(proxy);
        } else {
            URI uriM8220h = httpUrl.m8220h();
            if (uriM8220h.getHost() == null) {
                listM8283k = _UtilJvmKt.m8283k(new Proxy[]{Proxy.NO_PROXY});
            } else {
                List<Proxy> listSelect = address.f11910h.select(uriM8220h);
                listM8283k = (listSelect == null || listSelect.isEmpty()) ? _UtilJvmKt.m8283k(new Proxy[]{Proxy.NO_PROXY}) : _UtilJvmKt.m8282j(listSelect);
            }
        }
        this.f12422e = listM8283k;
        this.f12423f = 0;
        connectionUser.mo8325e(httpUrl, listM8283k);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m8399a() {
        return this.f12423f < this.f12422e.size() || !this.f12425h.isEmpty();
    }
}
