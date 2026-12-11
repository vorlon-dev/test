package p000;

import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class v33 extends s41 implements MethodChannel.MethodCallHandler {

    /* JADX INFO: renamed from: e */
    public static v33 f17446e;

    private v33() {
    }

    /* JADX INFO: renamed from: j */
    public static void m10555j(BinaryMessenger binaryMessenger) {
        if (f17446e == null) {
            f17446e = new v33();
        }
        v33 v33Var = f17446e;
        v33Var.f15186c = binaryMessenger;
        MethodChannel methodChannel = new MethodChannel(binaryMessenger, "OneSignal#debug");
        v33Var.f15185b = methodChannel;
        methodChannel.setMethodCallHandler(v33Var);
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        if (methodCall.method.contentEquals("OneSignal#setLogLevel")) {
            try {
                int iIntValue = ((Integer) methodCall.argument("logLevel")).intValue();
                gc2.Companion.getClass();
                gc2 gc2Var = gc2.values()[iIntValue];
                m33.f10330a.getClass();
                ((f43) m33.m7372d()).f4770e.getClass();
                gc2Var.getClass();
                qd2.f14091g = gc2Var;
                m9744g(result, null);
                return;
            } catch (ClassCastException e) {
                m9742e(result, "failed with error: " + e.getMessage() + "\n" + e.getStackTrace());
                return;
            }
        }
        if (!methodCall.method.contentEquals("OneSignal#setAlertLevel")) {
            m9743f(result);
            return;
        }
        try {
            int iIntValue2 = ((Integer) methodCall.argument("visualLevel")).intValue();
            gc2.Companion.getClass();
            gc2 gc2Var2 = gc2.values()[iIntValue2];
            m33.f10330a.getClass();
            ((f43) m33.m7372d()).f4770e.getClass();
            gc2Var2.getClass();
            qd2.f14092h = gc2Var2;
            m9744g(result, null);
        } catch (ClassCastException e2) {
            m9742e(result, "failed with error: " + e2.getMessage() + "\n" + e2.getStackTrace());
        }
    }
}
