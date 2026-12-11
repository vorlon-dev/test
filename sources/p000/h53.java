package p000;

import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class h53 extends s41 implements MethodChannel.MethodCallHandler, qo1 {

    /* JADX INFO: renamed from: e */
    public static h53 f6369e;

    private h53() {
    }

    /* JADX INFO: renamed from: j */
    public static h53 m4426j() {
        if (f6369e == null) {
            f6369e = new h53();
        }
        return f6369e;
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        m9745h(result, new g53(this, methodCall, result));
    }
}
