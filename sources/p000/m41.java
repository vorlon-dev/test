package p000;

import io.flutter.plugins.firebase.crashlytics.FlutterFirebaseCrashlyticsPlugin;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class m41 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f10339a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ n91 f10340b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ FlutterFirebaseCrashlyticsPlugin f10341c;

    public /* synthetic */ m41(n91 n91Var, FlutterFirebaseCrashlyticsPlugin flutterFirebaseCrashlyticsPlugin, int i) {
        this.f10339a = i;
        this.f10340b = n91Var;
        this.f10341c = flutterFirebaseCrashlyticsPlugin;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f10339a;
        FlutterFirebaseCrashlyticsPlugin flutterFirebaseCrashlyticsPlugin = this.f10341c;
        n91 n91Var = this.f10340b;
        switch (i) {
            case 0:
                FlutterFirebaseCrashlyticsPlugin.sendUnsentReports$lambda$0(n91Var, flutterFirebaseCrashlyticsPlugin);
                break;
            case 1:
                FlutterFirebaseCrashlyticsPlugin.checkForUnsentReports$lambda$0(n91Var, flutterFirebaseCrashlyticsPlugin);
                break;
            case 2:
                FlutterFirebaseCrashlyticsPlugin.didCrashOnPreviousExecution$lambda$0(n91Var, flutterFirebaseCrashlyticsPlugin);
                break;
            default:
                FlutterFirebaseCrashlyticsPlugin.deleteUnsentReports$lambda$0(n91Var, flutterFirebaseCrashlyticsPlugin);
                break;
        }
    }
}
