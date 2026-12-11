package okhttp3.internal.connection;

import okhttp3.Address;
import okhttp3.HttpUrl;
import p000.C2869ud;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ForceConnectRoutePlanner implements RoutePlanner {

    /* JADX INFO: renamed from: a */
    public final RealRoutePlanner f12343a;

    public ForceConnectRoutePlanner(RealRoutePlanner realRoutePlanner) {
        this.f12343a = realRoutePlanner;
    }

    @Override // okhttp3.internal.connection.RoutePlanner
    /* JADX INFO: renamed from: a */
    public final boolean mo8371a(RealConnection realConnection) {
        return this.f12343a.mo8371a(realConnection);
    }

    @Override // okhttp3.internal.connection.RoutePlanner
    /* JADX INFO: renamed from: b */
    public final boolean mo8372b() {
        return this.f12343a.f12408l.mo8322b();
    }

    @Override // okhttp3.internal.connection.RoutePlanner
    /* JADX INFO: renamed from: c */
    public final Address mo8373c() {
        return this.f12343a.f12406j;
    }

    @Override // okhttp3.internal.connection.RoutePlanner
    /* JADX INFO: renamed from: d */
    public final C2869ud mo8374d() {
        return this.f12343a.f12412p;
    }

    @Override // okhttp3.internal.connection.RoutePlanner
    /* JADX INFO: renamed from: e */
    public final RoutePlanner.Plan mo8375e() {
        return this.f12343a.m8396g();
    }

    @Override // okhttp3.internal.connection.RoutePlanner
    /* JADX INFO: renamed from: f */
    public final boolean mo8376f(HttpUrl httpUrl) {
        httpUrl.getClass();
        return this.f12343a.mo8376f(httpUrl);
    }
}
