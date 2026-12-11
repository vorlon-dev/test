package p000;

import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class k53 extends s41 implements MethodChannel.MethodCallHandler {

    /* JADX INFO: renamed from: e */
    public static k53 f8961e;

    private k53() {
    }

    /* JADX INFO: renamed from: j */
    public static void m6686j(BinaryMessenger binaryMessenger) {
        if (f8961e == null) {
            f8961e = new k53();
        }
        k53 k53Var = f8961e;
        k53Var.f15186c = binaryMessenger;
        MethodChannel methodChannel = new MethodChannel(binaryMessenger, "OneSignal#session");
        k53Var.f15185b = methodChannel;
        methodChannel.setMethodCallHandler(k53Var);
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        m9745h(result, new j53(this, methodCall, result));
    }
}
