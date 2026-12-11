package p000;

import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class x43 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ MethodCall f18710a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MethodChannel.Result f18711b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ y43 f18712c;

    public x43(y43 y43Var, MethodCall methodCall, MethodChannel.Result result) {
        this.f18712c = y43Var;
        this.f18710a = methodCall;
        this.f18711b = result;
    }

    @Override // java.lang.Runnable
    public final void run() {
        y43 y43Var = y43.f19377e;
        y43 y43Var2 = this.f18712c;
        y43Var2.getClass();
        MethodCall methodCall = this.f18710a;
        boolean zContentEquals = methodCall.method.contentEquals("OneSignal#requestPermission");
        MethodChannel.Result result = this.f18711b;
        if (zContentEquals) {
            try {
                cm1 cm1VarM7370b = m33.m7370b();
                int i = u90.f16837a;
                ha0 ha0VarM11261c = xd4.m11261c();
                if (ha0VarM11261c == null) {
                    ha0VarM11261c = in0.f7320a;
                }
                cm1VarM7370b.mo1573a(new t90(ha0VarM11261c));
            } catch (Throwable th) {
                qd2 qd2Var = qd2.f14085a;
                qd2.m9188c(gc2.ERROR, "OneSignal location module is not available. Add the location dependency to use OneSignal.Location.", th);
            }
            y43Var2.m9744g(result, null);
            return;
        }
        if (methodCall.method.contentEquals("OneSignal#setShared")) {
            try {
                m33.m7370b().mo1574b(((Boolean) methodCall.arguments).booleanValue());
            } catch (Throwable th2) {
                qd2 qd2Var2 = qd2.f14085a;
                qd2.m9188c(gc2.ERROR, "OneSignal location module is not available. Add the location dependency to use OneSignal.Location.", th2);
            }
            y43Var2.m9744g(result, null);
            return;
        }
        if (!methodCall.method.contentEquals("OneSignal#isShared")) {
            y43Var2.m9743f(result);
            return;
        }
        try {
            y43Var2.m9744g(result, Boolean.valueOf(m33.m7370b().mo1575c()));
        } catch (Throwable th3) {
            qd2 qd2Var3 = qd2.f14085a;
            qd2.m9188c(gc2.ERROR, "OneSignal location module is not available. Add the location dependency to use OneSignal.Location.", th3);
            y43Var2.m9744g(result, Boolean.FALSE);
        }
    }
}
