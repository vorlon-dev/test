package p000;

import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class rs2 {

    /* JADX INFO: renamed from: a */
    public static final String f14987a = xc2.m11247j("NetworkStateTracker");

    /* JADX INFO: renamed from: a */
    public static final ps2 m9648a(ConnectivityManager connectivityManager) {
        boolean zM3870b;
        connectivityManager.getClass();
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        boolean z = activeNetworkInfo != null && activeNetworkInfo.isConnected();
        try {
            NetworkCapabilities networkCapabilitiesM3869a = fs2.m3869a(connectivityManager, gs2.m4299a(connectivityManager));
            zM3870b = networkCapabilitiesM3869a != null ? fs2.m3870b(networkCapabilitiesM3869a, 16) : false;
        } catch (SecurityException e) {
            xc2.m11246h().m11251f(f14987a, "Unable to validate active network", e);
        }
        return new ps2(z, zM3870b, connectivityManager.isActiveNetworkMetered(), (activeNetworkInfo == null || activeNetworkInfo.isRoaming()) ? false : true);
    }
}
