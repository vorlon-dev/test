package p000;

import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class m53 extends s41 implements MethodChannel.MethodCallHandler, zp1 {

    /* JADX INFO: renamed from: e */
    public static m53 f10350e;

    private m53() {
    }

    /* JADX INFO: renamed from: j */
    public static m53 m7386j() {
        if (f10350e == null) {
            f10350e = new m53();
        }
        return f10350e;
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        m9745h(result, new l53(this, methodCall, result));
    }
}
