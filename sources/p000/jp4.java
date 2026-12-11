package p000;

import android.content.Context;
import android.content.Intent;
import io.flutter.FlutterInjector;
import io.flutter.plugins.urllauncher.UrlLauncher;
import io.flutter.plugins.videoplayer.VideoPlayerPlugin;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class jp4 implements n91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8606a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f8607b;

    public /* synthetic */ jp4(Object obj, int i) {
        this.f8606a = i;
        this.f8607b = obj;
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        int i = this.f8606a;
        Object obj2 = this.f8607b;
        switch (i) {
            case 0:
                return UrlLauncher._init_$lambda$0((Context) obj2, (Intent) obj);
            default:
                return VideoPlayerPlugin.onAttachedToEngine$lambda$0((FlutterInjector) obj2, (String) obj);
        }
    }
}
