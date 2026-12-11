package p000;

import android.content.Context;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.MethodChannel;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class c14 implements FlutterPlugin, ActivityAware {
    public static final b14 Companion = new b14();

    /* JADX INFO: renamed from: a */
    public kz0 f1951a;

    /* JADX INFO: renamed from: b */
    public e14 f1952b;

    /* JADX INFO: renamed from: c */
    public MethodChannel f1953c;

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onAttachedToActivity(ActivityPluginBinding activityPluginBinding) {
        activityPluginBinding.getClass();
        e14 e14Var = this.f1952b;
        if (e14Var == null) {
            nz1.m7896L("manager");
            throw null;
        }
        activityPluginBinding.addActivityResultListener(e14Var);
        kz0 kz0Var = this.f1951a;
        if (kz0Var != null) {
            kz0Var.f9545b = activityPluginBinding.getActivity();
        } else {
            nz1.m7896L("share");
            throw null;
        }
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        flutterPluginBinding.getClass();
        this.f1953c = new MethodChannel(flutterPluginBinding.getBinaryMessenger(), "dev.fluttercommunity.plus/share");
        flutterPluginBinding.getApplicationContext().getClass();
        e14 e14Var = new e14();
        e14Var.f4023b = new AtomicBoolean(true);
        this.f1952b = e14Var;
        Context applicationContext = flutterPluginBinding.getApplicationContext();
        applicationContext.getClass();
        e14 e14Var2 = this.f1952b;
        if (e14Var2 == null) {
            nz1.m7896L("manager");
            throw null;
        }
        kz0 kz0Var = new kz0(applicationContext, e14Var2);
        this.f1951a = kz0Var;
        e14 e14Var3 = this.f1952b;
        if (e14Var3 == null) {
            nz1.m7896L("manager");
            throw null;
        }
        ml2 ml2Var = new ml2(kz0Var, e14Var3);
        MethodChannel methodChannel = this.f1953c;
        if (methodChannel != null) {
            methodChannel.setMethodCallHandler(ml2Var);
        } else {
            nz1.m7896L("methodChannel");
            throw null;
        }
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onDetachedFromActivity() {
        kz0 kz0Var = this.f1951a;
        if (kz0Var != null) {
            kz0Var.f9545b = null;
        } else {
            nz1.m7896L("share");
            throw null;
        }
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onDetachedFromActivityForConfigChanges() {
        onDetachedFromActivity();
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        flutterPluginBinding.getClass();
        MethodChannel methodChannel = this.f1953c;
        if (methodChannel == null) {
            nz1.m7896L("methodChannel");
            throw null;
        }
        methodChannel.setMethodCallHandler(null);
        kz0 kz0Var = this.f1951a;
        if (kz0Var != null) {
            u30.m10284j((s80) kz0Var.f9547d, null);
        } else {
            nz1.m7896L("share");
            throw null;
        }
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onReattachedToActivityForConfigChanges(ActivityPluginBinding activityPluginBinding) {
        activityPluginBinding.getClass();
        onAttachedToActivity(activityPluginBinding);
    }
}
