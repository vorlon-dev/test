package p000;

import android.content.Context;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class f53 extends s41 implements FlutterPlugin, MethodChannel.MethodCallHandler, ActivityAware {

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ int f4835e = 0;

    /* JADX INFO: renamed from: j */
    public final void m3548j() {
        d53 d53VarM2905j = d53.m2905j();
        d53VarM2905j.m9741d(this.f15186c, "OneSignal#notifications", d53VarM2905j);
        if (d53VarM2905j.f3450v) {
            m33.f10330a.getClass();
            if (((f43) m33.m7372d()).f4767b == tw1.SUCCESS) {
                m33.m7371c().mo2004c(d53VarM2905j);
                m33.m7371c().mo2007f(d53VarM2905j);
            }
        }
        m53 m53VarM7386j = m53.m7386j();
        m53VarM7386j.m9741d(this.f15186c, "OneSignal#user", m53VarM7386j);
        h53 h53VarM4426j = h53.m4426j();
        h53VarM4426j.m9741d(this.f15186c, "OneSignal#pushsubscription", h53VarM4426j);
        v43 v43VarM10560k = v43.m10560k();
        v43VarM10560k.m9741d(this.f15186c, "OneSignal#inappmessages", v43VarM10560k);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onAttachedToActivity(ActivityPluginBinding activityPluginBinding) {
        this.f15184a = activityPluginBinding.getActivity();
        m3548j();
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        Context applicationContext = flutterPluginBinding.getApplicationContext();
        BinaryMessenger binaryMessenger = flutterPluginBinding.getBinaryMessenger();
        this.f15184a = applicationContext;
        this.f15186c = binaryMessenger;
        p53.f13168a = "flutter";
        p53.f13169b = "050801";
        MethodChannel methodChannel = new MethodChannel(binaryMessenger, "OneSignal");
        this.f15185b = methodChannel;
        methodChannel.setMethodCallHandler(this);
        v33.m10555j(binaryMessenger);
        y43.m11487j(binaryMessenger);
        k53.m6686j(binaryMessenger);
        v43 v43VarM10560k = v43.m10560k();
        v43VarM10560k.m9739b(binaryMessenger, "OneSignal#inappmessages", v43VarM10560k);
        m53 m53VarM7386j = m53.m7386j();
        m53VarM7386j.m9739b(binaryMessenger, "OneSignal#user", m53VarM7386j);
        h53 h53VarM4426j = h53.m4426j();
        h53VarM4426j.m9739b(binaryMessenger, "OneSignal#pushsubscription", h53VarM4426j);
        d53 d53VarM2905j = d53.m2905j();
        d53VarM2905j.m9739b(binaryMessenger, "OneSignal#notifications", d53VarM2905j);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onDetachedFromActivity() {
        d53 d53VarM2905j = d53.m2905j();
        d53VarM2905j.getClass();
        m33.f10330a.getClass();
        if (((f43) m33.m7372d()).f4767b == tw1.SUCCESS) {
            m33.m7371c().mo2004c(d53VarM2905j);
        }
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onDetachedFromActivityForConfigChanges() {
        d53 d53VarM2905j = d53.m2905j();
        d53VarM2905j.getClass();
        m33.f10330a.getClass();
        if (((f43) m33.m7372d()).f4767b == tw1.SUCCESS) {
            m33.m7371c().mo2004c(d53VarM2905j);
        }
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        d53 d53VarM2905j = d53.m2905j();
        BinaryMessenger binaryMessenger = flutterPluginBinding.getBinaryMessenger();
        if (binaryMessenger == null) {
            d53VarM2905j.getClass();
        } else if (binaryMessenger != d53VarM2905j.f15186c) {
            return;
        }
        m33.f10330a.getClass();
        if (((f43) m33.m7372d()).f4767b == tw1.SUCCESS) {
            m33.m7371c().mo2004c(d53VarM2905j);
        }
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        m9745h(result, new e53(this, methodCall, result));
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onReattachedToActivityForConfigChanges(ActivityPluginBinding activityPluginBinding) {
        this.f15184a = activityPluginBinding.getActivity();
        m3548j();
    }
}
