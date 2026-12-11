package p000;

import android.content.Context;
import com.google.android.gms.tasks.TaskCompletionSource;
import io.flutter.plugins.firebase.core.FlutterFirebaseCorePlugin;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class i41 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6953a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Context f6954b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ FlutterFirebaseCorePlugin f6955c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ TaskCompletionSource f6956d;

    public /* synthetic */ i41(Context context, TaskCompletionSource taskCompletionSource, FlutterFirebaseCorePlugin flutterFirebaseCorePlugin) {
        this.f6954b = context;
        this.f6956d = taskCompletionSource;
        this.f6955c = flutterFirebaseCorePlugin;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f6953a;
        TaskCompletionSource taskCompletionSource = this.f6956d;
        FlutterFirebaseCorePlugin flutterFirebaseCorePlugin = this.f6955c;
        Context context = this.f6954b;
        switch (i) {
            case 0:
                FlutterFirebaseCorePlugin.optionsFromResource$lambda$0(context, taskCompletionSource, flutterFirebaseCorePlugin);
                break;
            default:
                FlutterFirebaseCorePlugin.initializeCore$lambda$0(context, flutterFirebaseCorePlugin, taskCompletionSource);
                break;
        }
    }

    public /* synthetic */ i41(Context context, FlutterFirebaseCorePlugin flutterFirebaseCorePlugin, TaskCompletionSource taskCompletionSource) {
        this.f6954b = context;
        this.f6955c = flutterFirebaseCorePlugin;
        this.f6956d = taskCompletionSource;
    }
}
