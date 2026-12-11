package p000;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import dev.fluttercommunity.plus.connectivity.ConnectivityBroadcastReceiver;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class t60 extends ConnectivityManager.NetworkCallback {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ConnectivityBroadcastReceiver f15906a;

    public t60(ConnectivityBroadcastReceiver connectivityBroadcastReceiver) {
        this.f15906a = connectivityBroadcastReceiver;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
        ConnectivityBroadcastReceiver connectivityBroadcastReceiver = this.f15906a;
        connectivityBroadcastReceiver.sendEvent(s60.m9750a(connectivityBroadcastReceiver.connectivity.f15210a.getNetworkCapabilities(network)));
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        ConnectivityBroadcastReceiver connectivityBroadcastReceiver = this.f15906a;
        connectivityBroadcastReceiver.connectivity.getClass();
        connectivityBroadcastReceiver.sendEvent(s60.m9750a(networkCapabilities));
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        this.f15906a.sendCurrentStatusWithDelay();
    }
}
