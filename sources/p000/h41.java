package p000;

import com.google.android.gms.tasks.TaskCompletionSource;
import io.flutter.plugins.firebase.core.FlutterFirebaseCorePlugin;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class h41 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6341a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f6342b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ boolean f6343c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ TaskCompletionSource f6344d;

    public /* synthetic */ h41(String str, boolean z, TaskCompletionSource taskCompletionSource, int i) {
        this.f6341a = i;
        this.f6342b = str;
        this.f6343c = z;
        this.f6344d = taskCompletionSource;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f6341a;
        TaskCompletionSource taskCompletionSource = this.f6344d;
        boolean z = this.f6343c;
        String str = this.f6342b;
        switch (i) {
            case 0:
                FlutterFirebaseCorePlugin.setAutomaticResourceManagementEnabled$lambda$0(str, z, taskCompletionSource);
                break;
            default:
                FlutterFirebaseCorePlugin.setAutomaticDataCollectionEnabled$lambda$0(str, z, taskCompletionSource);
                break;
        }
    }
}
