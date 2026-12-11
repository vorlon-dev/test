package io.grpc.android;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
class AndroidChannelBuilder$AndroidChannel$NetworkReceiver extends BroadcastReceiver {
    private boolean isConnected;
    final /* synthetic */ C1803b this$0;

    private AndroidChannelBuilder$AndroidChannel$NetworkReceiver(C1803b c1803b) {
        this.this$0 = c1803b;
        this.isConnected = false;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        boolean z = this.isConnected;
        boolean z2 = activeNetworkInfo != null && activeNetworkInfo.isConnected();
        this.isConnected = z2;
        if (!z2 || z) {
            return;
        }
        this.this$0.f7391a.mo3388i();
    }
}
