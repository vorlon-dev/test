package p000;

import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.C0618a;
import io.flutter.plugins.firebase.auth.FlutterFirebaseAuthPlugin;
import io.flutter.plugins.firebase.core.FlutterFirebasePluginRegistry;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e41 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4063a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C0618a f4064b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ TaskCompletionSource f4065c;

    public /* synthetic */ e41(C0618a c0618a, TaskCompletionSource taskCompletionSource, int i) {
        this.f4063a = i;
        this.f4064b = c0618a;
        this.f4065c = taskCompletionSource;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f4063a;
        TaskCompletionSource taskCompletionSource = this.f4065c;
        C0618a c0618a = this.f4064b;
        switch (i) {
            case 0:
                FlutterFirebaseAuthPlugin.getPluginConstantsForFirebaseApp$lambda$0(c0618a, taskCompletionSource);
                break;
            default:
                FlutterFirebasePluginRegistry.lambda$getPluginConstantsForFirebaseApp$0(c0618a, taskCompletionSource);
                break;
        }
    }
}
