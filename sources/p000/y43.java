package p000;

import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class y43 extends s41 implements MethodChannel.MethodCallHandler {

    /* JADX INFO: renamed from: e */
    public static y43 f19377e;

    private y43() {
    }

    /* JADX INFO: renamed from: j */
    public static void m11487j(BinaryMessenger binaryMessenger) {
        if (f19377e == null) {
            f19377e = new y43();
        }
        y43 y43Var = f19377e;
        y43Var.f15186c = binaryMessenger;
        MethodChannel methodChannel = new MethodChannel(binaryMessenger, "OneSignal#location");
        y43Var.f15185b = methodChannel;
        methodChannel.setMethodCallHandler(y43Var);
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        m9745h(result, new x43(this, methodCall, result));
    }
}
