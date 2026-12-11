package p000;

import com.google.android.gms.tasks.TaskCompletionSource;
import io.flutter.plugins.firebase.analytics.FlutterFirebaseAnalyticsPlugin;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a41 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f68a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ FlutterFirebaseAnalyticsPlugin f69b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ TaskCompletionSource f70c;

    public /* synthetic */ a41(TaskCompletionSource taskCompletionSource, FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin) {
        this.f68a = 1;
        this.f69b = flutterFirebaseAnalyticsPlugin;
        this.f70c = taskCompletionSource;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f68a;
        FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin = this.f69b;
        TaskCompletionSource taskCompletionSource = this.f70c;
        switch (i) {
            case 0:
                FlutterFirebaseAnalyticsPlugin.handleGetAppInstanceId$lambda$0(taskCompletionSource, flutterFirebaseAnalyticsPlugin);
                break;
            case 1:
                FlutterFirebaseAnalyticsPlugin.handleResetAnalyticsData$lambda$0(flutterFirebaseAnalyticsPlugin, taskCompletionSource);
                break;
            default:
                FlutterFirebaseAnalyticsPlugin.handleGetSessionId$lambda$0(taskCompletionSource, flutterFirebaseAnalyticsPlugin);
                break;
        }
    }

    public /* synthetic */ a41(TaskCompletionSource taskCompletionSource, FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin, int i) {
        this.f68a = i;
        this.f70c = taskCompletionSource;
        this.f69b = flutterFirebaseAnalyticsPlugin;
    }
}
