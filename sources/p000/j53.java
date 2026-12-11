package p000;

import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class j53 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ MethodCall f8189a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MethodChannel.Result f8190b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ k53 f8191c;

    public j53(k53 k53Var, MethodCall methodCall, MethodChannel.Result result) {
        this.f8191c = k53Var;
        this.f8189a = methodCall;
        this.f8190b = result;
    }

    @Override // java.lang.Runnable
    public final void run() {
        k53 k53Var = k53.f8961e;
        k53 k53Var2 = this.f8191c;
        k53Var2.getClass();
        MethodCall methodCall = this.f8189a;
        boolean zContentEquals = methodCall.method.contentEquals("OneSignal#addOutcome");
        MethodChannel.Result result = this.f8190b;
        if (zContentEquals) {
            String str = (String) methodCall.arguments;
            if (str == null || str.isEmpty()) {
                k53Var2.m9742e(result, "addOutcome() name must not be null or empty");
                return;
            }
            yy3 yy3Var = (yy3) m33.m7374f();
            qd2.m9187b(gc2.DEBUG, "sendOutcome(name: " + str + ')');
            if (!im4.m4997p(str, "addOutcome: name")) {
                xd4.m11264f(true, new vy3(yy3Var, str, null));
            }
            k53Var2.m9744g(result, null);
            return;
        }
        if (methodCall.method.contentEquals("OneSignal#addUniqueOutcome")) {
            String str2 = (String) methodCall.arguments;
            if (str2 == null || str2.isEmpty()) {
                k53Var2.m9742e(result, "sendUniqueOutcome() name must not be null or empty");
                return;
            }
            yy3 yy3Var2 = (yy3) m33.m7374f();
            qd2.m9187b(gc2.DEBUG, "sendUniqueOutcome(name: " + str2 + ')');
            if (!im4.m4997p(str2, "addUniqueOutcome: name")) {
                xd4.m11264f(true, new xy3(yy3Var2, str2, null));
            }
            k53Var2.m9744g(result, null);
            return;
        }
        if (!methodCall.method.contentEquals("OneSignal#addOutcomeWithValue")) {
            k53Var2.m9743f(result);
            return;
        }
        String str3 = (String) methodCall.argument("outcome_name");
        Double d = (Double) methodCall.argument("outcome_value");
        if (str3 == null || str3.isEmpty()) {
            k53Var2.m9742e(result, "sendOutcomeWithValue() name must not be null or empty");
            return;
        }
        if (d == null) {
            k53Var2.m9742e(result, "sendOutcomeWithValue() value must not be null");
            return;
        }
        bp1 bp1VarM7374f = m33.m7374f();
        float fFloatValue = d.floatValue();
        yy3 yy3Var3 = (yy3) bp1VarM7374f;
        qd2.m9187b(gc2.DEBUG, "sendOutcomeWithValue(name: " + str3 + ", value: " + fFloatValue + ')');
        if (!im4.m4997p(str3, "addOutcomeWithValue: name")) {
            xd4.m11264f(true, new wy3(yy3Var3, str3, fFloatValue, null));
        }
        k53Var2.m9744g(result, null);
    }
}
