package p000;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import io.grpc.android.C1803b;

/* JADX INFO: renamed from: o8 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2595o8 extends ConnectivityManager.NetworkCallback {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f11656a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f11657b;

    public /* synthetic */ C2595o8(Object obj, int i) {
        this.f11656a = i;
        this.f11657b = obj;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onAvailable(Network network) {
        switch (this.f11656a) {
            case 0:
                ((C1803b) this.f11657b).f7391a.mo3388i();
                break;
            default:
                super.onAvailable(network);
                break;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onBlockedStatusChanged(Network network, boolean z) {
        switch (this.f11656a) {
            case 0:
                if (!z) {
                    ((C1803b) this.f11657b).f7391a.mo3388i();
                }
                break;
            default:
                super.onBlockedStatusChanged(network, z);
                break;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        switch (this.f11656a) {
            case 1:
                network.getClass();
                networkCapabilities.getClass();
                xc2.m11246h().m11249c(rs2.f14987a, "Network capabilities changed: " + networkCapabilities);
                qs2 qs2Var = (qs2) this.f11657b;
                qs2Var.m4061c(rs2.m9648a(qs2Var.f14373f));
                break;
            default:
                super.onCapabilitiesChanged(network, networkCapabilities);
                break;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onLost(Network network) {
        switch (this.f11656a) {
            case 1:
                network.getClass();
                xc2.m11246h().m11249c(rs2.f14987a, "Network connection lost");
                qs2 qs2Var = (qs2) this.f11657b;
                qs2Var.m4061c(rs2.m9648a(qs2Var.f14373f));
                break;
            default:
                super.onLost(network);
                break;
        }
    }
}
