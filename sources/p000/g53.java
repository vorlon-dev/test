package p000;

import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class g53 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ MethodCall f5630a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MethodChannel.Result f5631b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ h53 f5632c;

    public g53(h53 h53Var, MethodCall methodCall, MethodChannel.Result result) {
        this.f5632c = h53Var;
        this.f5630a = methodCall;
        this.f5631b = result;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h53 h53Var = this.f5632c;
        MethodCall methodCall = this.f5630a;
        MethodChannel.Result result = this.f5631b;
        h53 h53Var2 = h53.f6369e;
        h53Var.getClass();
        if (methodCall.method.contentEquals("OneSignal#optIn")) {
            dj3 dj3Var = (dj3) ((tp4) m33.m7375g()).m10101d();
            dj3Var.f8260a.f1390e = true;
            if (dj3Var.f8260a.getRemoteDisabledReason() != 0) {
                fm2.m3686w(dj3Var.f8260a, "remoteDisabledReason", 0, null, 12);
            }
            fm2.m3685v(dj3Var.f8260a, "optedIn", true, 4);
            h53Var.m9744g(result, null);
            return;
        }
        if (methodCall.method.contentEquals("OneSignal#optOut")) {
            ((dj3) ((tp4) m33.m7375g()).m10101d()).f8260a.m1348G(false);
            h53Var.m9744g(result, null);
            return;
        }
        if (methodCall.method.contentEquals("OneSignal#pushSubscriptionId")) {
            h53Var.m9744g(result, ((j84) ((tp4) m33.m7375g()).m10101d()).m6356a());
            return;
        }
        if (methodCall.method.contentEquals("OneSignal#pushSubscriptionToken")) {
            h53Var.m9744g(result, ((dj3) ((tp4) m33.m7375g()).m10101d()).f8260a.getAddress());
            return;
        }
        if (methodCall.method.contentEquals("OneSignal#pushSubscriptionOptedIn")) {
            b94 b94Var = ((dj3) ((tp4) m33.m7375g()).m10101d()).f8260a;
            h53Var.m9744g(result, Boolean.valueOf(b94Var.getOptedIn() && b94Var.getStatus() != o94.NO_PERMISSION && b94Var.getRemoteDisabledReason() == 0));
        } else {
            if (!methodCall.method.contentEquals("OneSignal#lifecycleInit")) {
                h53Var.m9743f(result);
                return;
            }
            ((dj3) ((tp4) m33.m7375g()).m10101d()).f3740b.m9400e(h53Var);
            ((dj3) ((tp4) m33.m7375g()).m10101d()).f3740b.mo237d(h53Var);
            h53Var.m9744g(result, null);
        }
    }
}
