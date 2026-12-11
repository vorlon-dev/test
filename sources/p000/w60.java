package p000;

import android.content.Context;
import android.net.ConnectivityManager;
import dev.fluttercommunity.plus.connectivity.ConnectivityBroadcastReceiver;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.EventChannel;
import io.flutter.plugin.common.MethodChannel;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class w60 implements FlutterPlugin {

    /* JADX INFO: renamed from: a */
    public MethodChannel f18076a;

    /* JADX INFO: renamed from: b */
    public EventChannel f18077b;

    /* JADX INFO: renamed from: c */
    public ConnectivityBroadcastReceiver f18078c;

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        BinaryMessenger binaryMessenger = flutterPluginBinding.getBinaryMessenger();
        Context applicationContext = flutterPluginBinding.getApplicationContext();
        this.f18076a = new MethodChannel(binaryMessenger, "dev.fluttercommunity.plus/connectivity");
        this.f18077b = new EventChannel(binaryMessenger, "dev.fluttercommunity.plus/connectivity_status");
        s60 s60Var = new s60((ConnectivityManager) applicationContext.getSystemService("connectivity"));
        u60 u60Var = new u60(s60Var);
        this.f18078c = new ConnectivityBroadcastReceiver(applicationContext, s60Var);
        this.f18076a.setMethodCallHandler(u60Var);
        this.f18077b.setStreamHandler(this.f18078c);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        this.f18076a.setMethodCallHandler(null);
        this.f18077b.setStreamHandler(null);
        this.f18078c.onCancel(null);
        this.f18076a = null;
        this.f18077b = null;
        this.f18078c = null;
    }
}
