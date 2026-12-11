package p000;

import androidx.media3.exoplayer.video.VideoRendererEventListener;
import com.google.android.gms.tasks.TaskCompletionSource;
import io.flutter.plugins.firebase.analytics.FlutterFirebaseAnalyticsPlugin;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class rb0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f14678a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ long f14679b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f14680c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f14681d;

    public /* synthetic */ rb0(VideoRendererEventListener.EventDispatcher eventDispatcher, Object obj, long j) {
        this.f14678a = 2;
        this.f14680c = eventDispatcher;
        this.f14681d = obj;
        this.f14679b = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f14678a;
        long j = this.f14679b;
        Object obj = this.f14681d;
        Object obj2 = this.f14680c;
        switch (i) {
            case 0:
                String str = (String) obj;
                mb0 mb0Var = ((tb0) obj2).f16007h;
                cd0 cd0Var = mb0Var.f10452n;
                if (cd0Var == null || !cd0Var.f2182e.get()) {
                    ((ry0) mb0Var.f10447i.f9528b).mo6395s(j, str);
                }
                break;
            case 1:
                FlutterFirebaseAnalyticsPlugin.handleSetSessionTimeoutDuration$lambda$0((FlutterFirebaseAnalyticsPlugin) obj2, j, (TaskCompletionSource) obj);
                break;
            default:
                ((VideoRendererEventListener.EventDispatcher) obj2).lambda$renderedFirstFrame$6(obj, j);
                break;
        }
    }

    public /* synthetic */ rb0(Object obj, long j, Object obj2, int i) {
        this.f14678a = i;
        this.f14680c = obj;
        this.f14679b = j;
        this.f14681d = obj2;
    }
}
