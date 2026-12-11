package p000;

import com.google.android.gms.tasks.TaskCompletionSource;
import io.flutter.plugins.firebase.analytics.FlutterFirebaseAnalyticsPlugin;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class y31 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19358a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ FlutterFirebaseAnalyticsPlugin f19359b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Map f19360c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ TaskCompletionSource f19361d;

    public /* synthetic */ y31(FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin, Map map, TaskCompletionSource taskCompletionSource) {
        this.f19358a = 1;
        this.f19359b = flutterFirebaseAnalyticsPlugin;
        this.f19360c = map;
        this.f19361d = taskCompletionSource;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f19358a;
        TaskCompletionSource taskCompletionSource = this.f19361d;
        FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin = this.f19359b;
        Map map = this.f19360c;
        switch (i) {
            case 0:
                FlutterFirebaseAnalyticsPlugin.handleLogEvent$lambda$0(map, flutterFirebaseAnalyticsPlugin, taskCompletionSource);
                break;
            case 1:
                FlutterFirebaseAnalyticsPlugin.handleSetDefaultEventParameters$lambda$0(flutterFirebaseAnalyticsPlugin, map, taskCompletionSource);
                break;
            default:
                FlutterFirebaseAnalyticsPlugin.handleSetConsent$lambda$0(map, flutterFirebaseAnalyticsPlugin, taskCompletionSource);
                break;
        }
    }

    public /* synthetic */ y31(Map map, FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin, TaskCompletionSource taskCompletionSource, int i) {
        this.f19358a = i;
        this.f19360c = map;
        this.f19359b = flutterFirebaseAnalyticsPlugin;
        this.f19361d = taskCompletionSource;
    }
}
