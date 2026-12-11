package p000;

import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class v43 extends s41 implements MethodChannel.MethodCallHandler, ql1, rl1 {

    /* JADX INFO: renamed from: e */
    public static v43 f17458e;

    private v43() {
    }

    /* JADX INFO: renamed from: k */
    public static v43 m10560k() {
        if (f17458e == null) {
            f17458e = new v43();
        }
        return f17458e;
    }

    /* JADX INFO: renamed from: j */
    public final void m10561j(MethodCall methodCall, MethodChannel.Result result) {
        try {
            m33.m7369a().mo405c((Map) methodCall.arguments);
            m9744g(result, null);
        } catch (ClassCastException e) {
            m9742e(result, "Add triggers failed with error: " + e.getMessage() + "\n" + e.getStackTrace());
        }
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        m9745h(result, new u43(this, methodCall, result));
    }
}
