package p000;

import com.google.android.gms.tasks.TaskCompletionSource;
import io.flutter.plugins.firebase.analytics.FlutterFirebaseAnalyticsPlugin;
import io.flutter.plugins.firebase.auth.AuthPigeonFirebaseApp;
import io.flutter.plugins.firebase.auth.FlutterFirebaseAuthUser;
import io.flutter.plugins.firebase.crashlytics.FlutterFirebaseCrashlyticsPlugin;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b41 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1293a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f1294b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f1295c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f1296d;

    public /* synthetic */ b41(FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin, boolean z, TaskCompletionSource taskCompletionSource) {
        this.f1295c = flutterFirebaseAnalyticsPlugin;
        this.f1294b = z;
        this.f1296d = taskCompletionSource;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f1293a;
        Object obj = this.f1296d;
        Object obj2 = this.f1295c;
        boolean z = this.f1294b;
        switch (i) {
            case 0:
                FlutterFirebaseAnalyticsPlugin.handleSetAnalyticsCollectionEnabled$lambda$0((FlutterFirebaseAnalyticsPlugin) obj2, z, (TaskCompletionSource) obj);
                break;
            case 1:
                FlutterFirebaseAuthUser.getIdToken$lambda$0((AuthPigeonFirebaseApp) obj2, (n91) obj, z);
                break;
            default:
                FlutterFirebaseCrashlyticsPlugin.setCrashlyticsCollectionEnabled$lambda$0(z, (n91) obj2, (FlutterFirebaseCrashlyticsPlugin) obj);
                break;
        }
    }

    public /* synthetic */ b41(AuthPigeonFirebaseApp authPigeonFirebaseApp, n91 n91Var, boolean z) {
        this.f1295c = authPigeonFirebaseApp;
        this.f1296d = n91Var;
        this.f1294b = z;
    }

    public /* synthetic */ b41(boolean z, n91 n91Var, FlutterFirebaseCrashlyticsPlugin flutterFirebaseCrashlyticsPlugin) {
        this.f1294b = z;
        this.f1295c = n91Var;
        this.f1296d = flutterFirebaseCrashlyticsPlugin;
    }
}
