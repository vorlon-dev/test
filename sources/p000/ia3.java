package p000;

import android.app.Activity;
import android.content.Context;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.MethodChannel;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ia3 implements FlutterPlugin, ActivityAware {

    /* JADX INFO: renamed from: a */
    public ja3 f7098a;

    /* JADX INFO: renamed from: b */
    public MethodChannel f7099b;

    /* JADX INFO: renamed from: c */
    public ActivityPluginBinding f7100c;

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onAttachedToActivity(ActivityPluginBinding activityPluginBinding) {
        Activity activity = activityPluginBinding.getActivity();
        ja3 ja3Var = this.f7098a;
        if (ja3Var != null) {
            ja3Var.f8303c = activity;
        }
        this.f7100c = activityPluginBinding;
        activityPluginBinding.addActivityResultListener(ja3Var);
        this.f7100c.addRequestPermissionsResultListener(this.f7098a);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        this.f7098a = new ja3(flutterPluginBinding.getApplicationContext());
        Context applicationContext = flutterPluginBinding.getApplicationContext();
        MethodChannel methodChannel = new MethodChannel(flutterPluginBinding.getBinaryMessenger(), "flutter.baseflow.com/permissions/methods");
        this.f7099b = methodChannel;
        methodChannel.setMethodCallHandler(new ol2(applicationContext, new jg1(9), this.f7098a, new dg3()));
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onDetachedFromActivity() {
        ja3 ja3Var = this.f7098a;
        if (ja3Var != null) {
            ja3Var.f8303c = null;
        }
        ActivityPluginBinding activityPluginBinding = this.f7100c;
        if (activityPluginBinding != null) {
            activityPluginBinding.removeActivityResultListener(ja3Var);
            this.f7100c.removeRequestPermissionsResultListener(this.f7098a);
        }
        this.f7100c = null;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onDetachedFromActivityForConfigChanges() {
        onDetachedFromActivity();
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        this.f7099b.setMethodCallHandler(null);
        this.f7099b = null;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onReattachedToActivityForConfigChanges(ActivityPluginBinding activityPluginBinding) {
        onAttachedToActivity(activityPluginBinding);
    }
}
