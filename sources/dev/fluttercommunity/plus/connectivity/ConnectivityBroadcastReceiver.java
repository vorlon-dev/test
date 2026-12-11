package dev.fluttercommunity.plus.connectivity;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.os.Handler;
import android.os.Looper;
import io.flutter.plugin.common.EventChannel;
import java.util.List;
import p000.RunnableC2780s6;
import p000.k61;
import p000.s60;
import p000.t60;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class ConnectivityBroadcastReceiver extends BroadcastReceiver implements EventChannel.StreamHandler {
    public static final String CONNECTIVITY_ACTION = "android.net.conn.CONNECTIVITY_CHANGE";
    private final s60 connectivity;
    private final Context context;
    private EventChannel.EventSink events;
    private final Handler mainHandler = new Handler(Looper.getMainLooper());
    private ConnectivityManager.NetworkCallback networkCallback;

    public ConnectivityBroadcastReceiver(Context context, s60 s60Var) {
        this.context = context;
        this.connectivity = s60Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$sendCurrentStatusWithDelay$1() {
        EventChannel.EventSink eventSink = this.events;
        ConnectivityManager connectivityManager = this.connectivity.f15210a;
        eventSink.success(s60.m9750a(connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$sendEvent$0(List list) {
        this.events.success(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendCurrentStatusWithDelay() {
        this.mainHandler.postDelayed(new k61(this, 15), 500L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendEvent(List<String> list) {
        this.mainHandler.post(new RunnableC2780s6(14, this, list));
    }

    @Override // io.flutter.plugin.common.EventChannel.StreamHandler
    public void onCancel(Object obj) {
        safelyUnregisterNetworkCallback();
    }

    @Override // io.flutter.plugin.common.EventChannel.StreamHandler
    public void onListen(Object obj, EventChannel.EventSink eventSink) {
        this.events = eventSink;
        t60 t60Var = new t60(this);
        this.networkCallback = t60Var;
        this.connectivity.f15210a.registerDefaultNetworkCallback(t60Var);
        ConnectivityManager connectivityManager = this.connectivity.f15210a;
        sendEvent(s60.m9750a(connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork())));
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        EventChannel.EventSink eventSink = this.events;
        if (eventSink != null) {
            ConnectivityManager connectivityManager = this.connectivity.f15210a;
            eventSink.success(s60.m9750a(connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork())));
        }
    }

    public void safelyUnregisterNetworkCallback() {
        ConnectivityManager.NetworkCallback networkCallback = this.networkCallback;
        if (networkCallback != null) {
            try {
                this.connectivity.f15210a.unregisterNetworkCallback(networkCallback);
            } catch (Exception unused) {
            } finally {
                this.networkCallback = null;
            }
        }
    }

    public void safelyUnregisterReceiver() {
        try {
            this.context.unregisterReceiver(this);
        } catch (Exception unused) {
        }
    }
}
