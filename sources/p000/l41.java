package p000;

import io.flutter.plugins.firebase.crashlytics.FlutterFirebaseCrashlyticsPlugin;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class l41 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f9669a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f9670b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ n91 f9671c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ FlutterFirebaseCrashlyticsPlugin f9672d;

    public /* synthetic */ l41(String str, n91 n91Var, FlutterFirebaseCrashlyticsPlugin flutterFirebaseCrashlyticsPlugin, int i) {
        this.f9669a = i;
        this.f9670b = str;
        this.f9671c = n91Var;
        this.f9672d = flutterFirebaseCrashlyticsPlugin;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f9669a;
        FlutterFirebaseCrashlyticsPlugin flutterFirebaseCrashlyticsPlugin = this.f9672d;
        n91 n91Var = this.f9671c;
        String str = this.f9670b;
        switch (i) {
            case 0:
                FlutterFirebaseCrashlyticsPlugin.setUserIdentifier$lambda$0(str, n91Var, flutterFirebaseCrashlyticsPlugin);
                break;
            default:
                FlutterFirebaseCrashlyticsPlugin.log$lambda$0(str, n91Var, flutterFirebaseCrashlyticsPlugin);
                break;
        }
    }
}
