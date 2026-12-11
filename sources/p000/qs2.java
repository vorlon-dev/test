package p000;

import android.content.Context;
import android.net.ConnectivityManager;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class qs2 extends g70 {

    /* JADX INFO: renamed from: f */
    public final ConnectivityManager f14373f;

    /* JADX INFO: renamed from: g */
    public final C2595o8 f14374g;

    public qs2(Context context, jf4 jf4Var) {
        super(context, jf4Var);
        Object systemService = this.f5668b.getSystemService("connectivity");
        systemService.getClass();
        this.f14373f = (ConnectivityManager) systemService;
        this.f14374g = new C2595o8(this, 1);
    }

    @Override // p000.g70
    /* JADX INFO: renamed from: a */
    public final Object mo4059a() {
        return rs2.m9648a(this.f14373f);
    }

    @Override // p000.g70
    /* JADX INFO: renamed from: d */
    public final void mo4062d() {
        try {
            xc2.m11246h().m11249c(rs2.f14987a, "Registering network callback");
            hs2.m4549a(this.f14373f, this.f14374g);
        } catch (IllegalArgumentException e) {
            xc2.m11246h().m11251f(rs2.f14987a, "Received exception while registering network callback", e);
        } catch (SecurityException e2) {
            xc2.m11246h().m11251f(rs2.f14987a, "Received exception while registering network callback", e2);
        }
    }

    @Override // p000.g70
    /* JADX INFO: renamed from: e */
    public final void mo4063e() {
        try {
            xc2.m11246h().m11249c(rs2.f14987a, "Unregistering network callback");
            fs2.m3871c(this.f14373f, this.f14374g);
        } catch (IllegalArgumentException e) {
            xc2.m11246h().m11251f(rs2.f14987a, "Received exception while unregistering network callback", e);
        } catch (SecurityException e2) {
            xc2.m11246h().m11251f(rs2.f14987a, "Received exception while unregistering network callback", e2);
        }
    }
}
