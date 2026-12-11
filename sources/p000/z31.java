package p000;

import com.google.android.gms.tasks.TaskCompletionSource;
import io.flutter.plugins.firebase.analytics.FlutterFirebaseAnalyticsPlugin;
import io.flutter.plugins.firebase.core.FlutterFirebasePluginRegistry;
import io.flutter.plugins.firebase.crashlytics.FlutterFirebaseCrashlyticsPlugin;
import io.flutter.plugins.firebase.firestore.FlutterFirebaseFirestorePlugin;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class z31 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f20265a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ TaskCompletionSource f20266b;

    public /* synthetic */ z31(int i, TaskCompletionSource taskCompletionSource) {
        this.f20265a = i;
        this.f20266b = taskCompletionSource;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f20265a;
        TaskCompletionSource taskCompletionSource = this.f20266b;
        switch (i) {
            case 0:
                FlutterFirebaseAnalyticsPlugin.getPluginConstantsForFirebaseApp$lambda$0(taskCompletionSource);
                break;
            case 1:
                FlutterFirebaseAnalyticsPlugin.didReinitializeFirebaseCore$lambda$0(taskCompletionSource);
                break;
            case 2:
                FlutterFirebaseCrashlyticsPlugin.didReinitializeFirebaseCore$lambda$0(taskCompletionSource);
                break;
            case 3:
                FlutterFirebaseFirestorePlugin.lambda$getPluginConstantsForFirebaseApp$0(taskCompletionSource);
                break;
            default:
                FlutterFirebasePluginRegistry.lambda$didReinitializeFirebaseCore$1(taskCompletionSource);
                break;
        }
    }
}
