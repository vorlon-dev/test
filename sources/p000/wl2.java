package p000;

import android.os.Handler;
import android.os.Looper;
import io.flutter.plugin.common.MethodChannel;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class wl2 implements MethodChannel.Result {

    /* JADX INFO: renamed from: a */
    public final MethodChannel.Result f18438a;

    /* JADX INFO: renamed from: b */
    public final Handler f18439b = new Handler(Looper.getMainLooper());

    public wl2(MethodChannel.Result result) {
        this.f18438a = result;
    }

    @Override // io.flutter.plugin.common.MethodChannel.Result
    public final void error(String str, String str2, Object obj) {
        str.getClass();
        this.f18439b.post(new RunnableC1395eo(this, str, str2, obj, 12));
    }

    @Override // io.flutter.plugin.common.MethodChannel.Result
    public final void notImplemented() {
        this.f18439b.post(new vl2(this, 0));
    }

    @Override // io.flutter.plugin.common.MethodChannel.Result
    public final void success(Object obj) {
        this.f18439b.post(new ul2(0, this, obj));
    }
}
