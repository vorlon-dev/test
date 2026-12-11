package p000;

import android.content.Intent;
import dev.fluttercommunity.plus.share.SharePlusPendingIntent;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.PluginRegistry;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class e14 implements PluginRegistry.ActivityResultListener {
    public static final d14 Companion = new d14();

    /* JADX INFO: renamed from: a */
    public MethodChannel.Result f4022a;

    /* JADX INFO: renamed from: b */
    public AtomicBoolean f4023b;

    @Override // io.flutter.plugin.common.PluginRegistry.ActivityResultListener, com.pichillilorenzo.flutter_inappwebview_android.in_app_browser.ActivityResultListener
    public final boolean onActivityResult(int i, int i2, Intent intent) {
        MethodChannel.Result result;
        if (i != 22643) {
            return false;
        }
        SharePlusPendingIntent.Companion.getClass();
        String str = SharePlusPendingIntent.result;
        if (this.f4023b.compareAndSet(false, true) && (result = this.f4022a) != null) {
            result.success(str);
            this.f4022a = null;
        }
        return true;
    }
}
