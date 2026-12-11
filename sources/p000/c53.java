package p000;

import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import p000.d53.C1301a;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class c53 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ MethodCall f2055a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MethodChannel.Result f2056b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ d53 f2057c;

    public c53(d53 d53Var, MethodCall methodCall, MethodChannel.Result result) {
        this.f2057c = d53Var;
        this.f2055a = methodCall;
        this.f2056b = result;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d53 d53Var = this.f2057c;
        MethodCall methodCall = this.f2055a;
        MethodChannel.Result result = this.f2056b;
        d53 d53Var2 = d53.f3447w;
        d53Var.getClass();
        if (methodCall.method.contentEquals("OneSignal#permission")) {
            d53Var.m9744g(result, Boolean.valueOf(m33.m7371c().mo2010i()));
            return;
        }
        if (methodCall.method.contentEquals("OneSignal#canRequest")) {
            d53Var.m9744g(result, Boolean.valueOf(m33.m7371c().mo2013l()));
            return;
        }
        if (methodCall.method.contentEquals("OneSignal#requestPermission")) {
            boolean zBooleanValue = ((Boolean) methodCall.argument("fallbackToSettings")).booleanValue();
            if (m33.m7371c().mo2010i()) {
                d53Var.m9744g(result, Boolean.TRUE);
                return;
            } else {
                m33.m7371c().mo2003b(zBooleanValue, d53Var.new C1301a(result));
                return;
            }
        }
        if (methodCall.method.contentEquals("OneSignal#removeNotification")) {
            m33.m7371c().mo2012k(((Integer) methodCall.argument("notificationId")).intValue());
            d53Var.m9744g(result, null);
            return;
        }
        if (methodCall.method.contentEquals("OneSignal#removeGroupedNotifications")) {
            m33.m7371c().mo2011j((String) methodCall.argument("notificationGroup"));
            d53Var.m9744g(result, null);
            return;
        }
        if (methodCall.method.contentEquals("OneSignal#clearAll")) {
            m33.m7371c().mo2006e();
            d53Var.m9744g(result, null);
            return;
        }
        if (!methodCall.method.contentEquals("OneSignal#lifecycleInit")) {
            if (!methodCall.method.contentEquals("OneSignal#addNativeClickListener")) {
                d53Var.m9743f(result);
                return;
            }
            d53Var.f3450v = true;
            m33.m7371c().mo2004c(d53Var);
            m33.m7371c().mo2007f(d53Var);
            return;
        }
        m33.m7371c().mo2002a(d53Var);
        m33.m7371c().mo2009h(d53Var);
        m33.m7371c().mo2005d(d53Var);
        m33.m7371c().mo2008g(d53Var);
        d53Var.f3448e.clear();
        d53Var.f3449f.clear();
        d53Var.m9744g(result, null);
    }
}
