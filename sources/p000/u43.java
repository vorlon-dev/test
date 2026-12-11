package p000;

import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class u43 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ MethodCall f16759a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MethodChannel.Result f16760b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ v43 f16761c;

    public u43(v43 v43Var, MethodCall methodCall, MethodChannel.Result result) {
        this.f16761c = v43Var;
        this.f16759a = methodCall;
        this.f16760b = result;
    }

    @Override // java.lang.Runnable
    public final void run() {
        v43 v43Var = v43.f17458e;
        v43 v43Var2 = this.f16761c;
        v43Var2.getClass();
        MethodCall methodCall = this.f16759a;
        boolean zContentEquals = methodCall.method.contentEquals("OneSignal#addTrigger");
        MethodChannel.Result result = this.f16760b;
        if (zContentEquals) {
            v43Var2.m10561j(methodCall, result);
            return;
        }
        if (methodCall.method.contentEquals("OneSignal#addTriggers")) {
            v43Var2.m10561j(methodCall, result);
            return;
        }
        if (methodCall.method.contentEquals("OneSignal#removeTrigger")) {
            m33.m7369a().mo410n((String) methodCall.arguments);
            v43Var2.m9744g(result, null);
            return;
        }
        if (methodCall.method.contentEquals("OneSignal#removeTriggers")) {
            try {
                m33.m7369a().mo409j((Collection) methodCall.arguments);
                v43Var2.m9744g(result, null);
                return;
            } catch (ClassCastException e) {
                v43Var2.m9742e(result, "Remove triggers for keys failed with error: " + e.getMessage() + "\n" + e.getStackTrace());
                return;
            }
        }
        if (methodCall.method.contentEquals("OneSignal#clearTriggers")) {
            m33.m7369a().mo408i();
            v43Var2.m9744g(result, null);
            return;
        }
        if (methodCall.method.contentEquals("OneSignal#arePaused")) {
            v43Var2.m9744g(result, Boolean.valueOf(m33.m7369a().mo413s()));
            return;
        }
        if (methodCall.method.contentEquals("OneSignal#paused")) {
            m33.m7369a().mo407g(((Boolean) methodCall.arguments).booleanValue());
            v43Var2.m9744g(result, null);
        } else {
            if (!methodCall.method.contentEquals("OneSignal#lifecycleInit")) {
                v43Var2.m9743f(result);
                return;
            }
            m33.m7369a().mo404a(v43Var2);
            m33.m7369a().mo411q(v43Var2);
            m33.m7369a().mo406d(v43Var2);
            m33.m7369a().mo412r(v43Var2);
            v43Var2.m9744g(result, null);
        }
    }
}
