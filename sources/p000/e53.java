package p000;

import android.content.Context;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class e53 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ MethodCall f4077a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MethodChannel.Result f4078b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ f53 f4079c;

    public e53(f53 f53Var, MethodCall methodCall, MethodChannel.Result result) {
        this.f4079c = f53Var;
        this.f4077a = methodCall;
        this.f4078b = result;
    }

    @Override // java.lang.Runnable
    public final void run() throws Exception {
        ie2.C1568a c1568a;
        b94 b94Var;
        f53 f53Var = this.f4079c;
        MethodCall methodCall = this.f4077a;
        MethodChannel.Result result = this.f4078b;
        int i = f53.f4835e;
        f53Var.getClass();
        if (methodCall.method.contentEquals("OneSignal#initialize")) {
            String str = (String) methodCall.argument("appId");
            Context context = f53Var.f15184a;
            m33 m33Var = m33.f10330a;
            context.getClass();
            str.getClass();
            m33.f10330a.getClass();
            f43 f43Var = (f43) m33.m7372d();
            f43Var.getClass();
            gc2 gc2Var = gc2.DEBUG;
            qd2.m9187b(gc2Var, "Calling deprecated initWithContext(context: " + context + ", appId: " + str + ')');
            b43.f1297a.getClass();
            b43.m1329f(context);
            synchronized (f43Var.f4783r) {
                tw1 tw1Var = f43Var.f4767b;
                tw1Var.getClass();
                tw1 tw1Var2 = tw1.IN_PROGRESS;
                if (tw1Var == tw1Var2 || tw1Var == tw1.SUCCESS) {
                    qd2.m9188c(gc2Var, "initWithContext: SDK already initialized or in progress", null);
                } else {
                    f43Var.f4768c = new IllegalStateException("OneSignal initWithContext failed.");
                    f43Var.f4767b = tw1Var2;
                    f43Var.f4766a = tx3.m10176a();
                    a64.f110a.getClass();
                    a64.m178b();
                    Unit unit = Unit.INSTANCE;
                    try {
                        f43Var.m3530e(context);
                        b43.m1324a().mo3147c().getDispatcher();
                        a64.f119j.compareAndSet(-1L, a64.m180d());
                        xd4.m11264f(true, new i43(f43Var, context, str, null));
                    } catch (Exception e) {
                        IllegalStateException illegalStateException = f43Var.f4768c;
                        if (illegalStateException != null) {
                            dc0.m2966G(illegalStateException, e);
                        }
                        f43Var.m3529d(tw1.FAILED);
                        throw e;
                    }
                }
            }
            f53Var.m9744g(result, null);
            return;
        }
        if (methodCall.method.contentEquals("OneSignal#consentRequired")) {
            Boolean bool = (Boolean) methodCall.argument("required");
            bool.getClass();
            m33.f10330a.getClass();
            f43 f43Var2 = (f43) m33.m7372d();
            f43Var2.f4781p = bool;
            if (f43Var2.f4767b == tw1.SUCCESS) {
                e60 e60VarM3531f = f43Var2.m3531f();
                e60VarM3531f.getClass();
                fm2.m3676B(e60VarM3531f, "consentRequired", bool);
            }
            f53Var.m9744g(result, null);
            return;
        }
        if (methodCall.method.contentEquals("OneSignal#consentGiven")) {
            Boolean bool2 = (Boolean) methodCall.argument("granted");
            boolean zBooleanValue = bool2.booleanValue();
            m33.f10330a.getClass();
            f43 f43Var3 = (f43) m33.m7372d();
            Boolean bool3 = f43Var3.f4782q;
            f43Var3.f4782q = bool2;
            if (f43Var3.f4767b == tw1.SUCCESS) {
                e60 e60VarM3531f2 = f43Var3.m3531f();
                e60VarM3531f2.getClass();
                fm2.m3676B(e60VarM3531f2, "consentGiven", bool2);
                if (!nz1.m7903b(bool3, bool2) && zBooleanValue) {
                    ((z53) ((co1) f43Var3.f4771f.getValue())).m11889g();
                }
            }
            f53Var.m9744g(result, null);
            return;
        }
        if (methodCall.method.contentEquals("OneSignal#login")) {
            String str2 = (String) methodCall.argument("externalId");
            m33 m33Var2 = m33.f10330a;
            str2.getClass();
            m33.f10330a.getClass();
            f43 f43Var4 = (f43) m33.m7372d();
            f43Var4.getClass();
            f43Var4.m3534i(str2, null);
            f53Var.m9744g(result, null);
            return;
        }
        if (methodCall.method.contentEquals("OneSignal#loginWithJWT")) {
            String str3 = (String) methodCall.argument("externalId");
            String str4 = (String) methodCall.argument("jwt");
            m33 m33Var3 = m33.f10330a;
            str3.getClass();
            m33.f10330a.getClass();
            ((f43) m33.m7372d()).m3534i(str3, str4);
            f53Var.m9744g(result, null);
            return;
        }
        if (!methodCall.method.contentEquals("OneSignal#logout")) {
            f53Var.m9743f(result);
            return;
        }
        m33.f10330a.getClass();
        f43 f43Var5 = (f43) m33.m7372d();
        f43Var5.getClass();
        qd2.m9187b(gc2.DEBUG, "Calling deprecated logout()");
        f43Var5.m3535j("logout");
        ie2 ie2Var = (ie2) f43Var5.f4789x.getValue();
        synchronized (ie2Var.f7164g) {
            if (((lq1) ie2Var.f7158a.m10556a()).getExternalId() != null) {
                if (ie2Var.f7163f.m9629c()) {
                    yp4 yp4Var = ie2Var.f7159b;
                    c94 c94Var = ie2Var.f7162e;
                    e60 e60Var = ie2Var.f7161d;
                    if (ie2Var.f7163f.m9628a()) {
                        String pushSubscriptionId = e60Var.getPushSubscriptionId();
                        if (pushSubscriptionId != null && (b94Var = (b94) c94Var.m7276f(pushSubscriptionId)) != null) {
                            fm2.m3685v(b94Var, "isDisabledInternally", true, 12);
                        }
                        yp4.m11733a(yp4Var, true, null, 2);
                    }
                }
                yp4.m11733a(ie2Var.f7159b, false, null, 3);
                c1568a = new ie2.C1568a(ie2Var.f7161d.getAppId(), ((lq1) ie2Var.f7158a.m10556a()).getOnesignalId());
            }
            c1568a = null;
        }
        if (c1568a != null) {
            xd4.m11264f(true, new n43(f43Var5, c1568a, null));
        }
        f53Var.m9744g(result, null);
    }
}
