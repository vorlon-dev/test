package p000;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import io.flutter.plugins.firebase.analytics.FlutterFirebaseAnalyticsPlugin;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class x31 implements OnCompleteListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18692a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ FlutterFirebaseAnalyticsPlugin f18693b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ n91 f18694c;

    public /* synthetic */ x31(FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin, n91 n91Var, int i) {
        this.f18692a = i;
        this.f18693b = flutterFirebaseAnalyticsPlugin;
        this.f18694c = n91Var;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        int i = this.f18692a;
        n91 n91Var = this.f18694c;
        FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin = this.f18693b;
        switch (i) {
            case 0:
                FlutterFirebaseAnalyticsPlugin.getSessionId$lambda$0(flutterFirebaseAnalyticsPlugin, n91Var, task);
                break;
            case 1:
                FlutterFirebaseAnalyticsPlugin.setDefaultEventParameters$lambda$0(flutterFirebaseAnalyticsPlugin, n91Var, task);
                break;
            case 2:
                FlutterFirebaseAnalyticsPlugin.resetAnalyticsData$lambda$0(flutterFirebaseAnalyticsPlugin, n91Var, task);
                break;
            case 3:
                FlutterFirebaseAnalyticsPlugin.logEvent$lambda$0(flutterFirebaseAnalyticsPlugin, n91Var, task);
                break;
            case 4:
                FlutterFirebaseAnalyticsPlugin.setUserProperty$lambda$0(flutterFirebaseAnalyticsPlugin, n91Var, task);
                break;
            case 5:
                FlutterFirebaseAnalyticsPlugin.setAnalyticsCollectionEnabled$lambda$0(flutterFirebaseAnalyticsPlugin, n91Var, task);
                break;
            case 6:
                FlutterFirebaseAnalyticsPlugin.setUserId$lambda$0(flutterFirebaseAnalyticsPlugin, n91Var, task);
                break;
            case 7:
                FlutterFirebaseAnalyticsPlugin.setSessionTimeoutDuration$lambda$0(flutterFirebaseAnalyticsPlugin, n91Var, task);
                break;
            case 8:
                FlutterFirebaseAnalyticsPlugin.getAppInstanceId$lambda$0(flutterFirebaseAnalyticsPlugin, n91Var, task);
                break;
            default:
                FlutterFirebaseAnalyticsPlugin.setConsent$lambda$0(flutterFirebaseAnalyticsPlugin, n91Var, task);
                break;
        }
    }
}
