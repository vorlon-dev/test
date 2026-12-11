package p000;

import dev.fluttercommunity.plus.share.SharePlusPendingIntent;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ml2 implements MethodChannel.MethodCallHandler {

    /* JADX INFO: renamed from: a */
    public final kz0 f10686a;

    /* JADX INFO: renamed from: b */
    public final e14 f10687b;

    public ml2(kz0 kz0Var, e14 e14Var) {
        e14Var.getClass();
        this.f10686a = kz0Var;
        this.f10687b = e14Var;
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        MethodChannel.Result result2;
        methodCall.getClass();
        result.getClass();
        if (!(methodCall.arguments instanceof Map)) {
            C0522cg.m1952l("Map arguments expected");
            return;
        }
        e14 e14Var = this.f10687b;
        e14Var.getClass();
        AtomicBoolean atomicBoolean = e14Var.f4023b;
        if (!atomicBoolean.compareAndSet(true, false) && (result2 = e14Var.f4022a) != null) {
            result2.success("dev.fluttercommunity.plus/share/unavailable");
        }
        SharePlusPendingIntent.Companion.getClass();
        SharePlusPendingIntent.result = "";
        atomicBoolean.set(false);
        e14Var.f4022a = result;
        if (!nz1.m7903b(methodCall.method, "share")) {
            result.notImplemented();
            return;
        }
        Object objArguments = methodCall.arguments();
        objArguments.getClass();
        C2845ts c2845ts = new C2845ts(12, this, result);
        kz0 kz0Var = this.f10686a;
        ym4.m11704s((s80) kz0Var.f9547d, null, new C2631ow(kz0Var, c2845ts, (Map) objArguments, null, 8), 3);
    }
}
