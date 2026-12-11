package p000;

import com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver;
import io.flutter.plugins.firebase.crashlytics.FlutterFirebaseCrashlyticsPlugin;

/* JADX INFO: renamed from: n7 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2554n7 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f11006a;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f11006a) {
            case 0:
                AlarmManagerSchedulerBroadcastReceiver.lambda$onReceive$0();
                break;
            case 2:
                FlutterFirebaseCrashlyticsPlugin.crash$lambda$0();
                break;
        }
    }

    public /* synthetic */ RunnableC2554n7(int i) {
        this.f11006a = i;
    }

    /* JADX INFO: renamed from: a */
    private final void m7675a() {
    }

    /* JADX INFO: renamed from: b */
    private final void m7676b() {
    }
}
