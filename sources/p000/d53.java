package p000;

import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class d53 extends s41 implements MethodChannel.MethodCallHandler, zm1, en1, io1 {

    /* JADX INFO: renamed from: w */
    public static d53 f3447w;

    /* JADX INFO: renamed from: e */
    public final ConcurrentHashMap f3448e = new ConcurrentHashMap();

    /* JADX INFO: renamed from: f */
    public final ConcurrentHashMap f3449f = new ConcurrentHashMap();

    /* JADX INFO: renamed from: v */
    public volatile boolean f3450v = false;

    /* JADX INFO: renamed from: d53$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public class C1301a implements Continuation {

        /* JADX INFO: renamed from: a */
        public final MethodChannel.Result f3451a;

        public C1301a(MethodChannel.Result result) {
            this.f3451a = result;
        }

        @Override // kotlin.coroutines.Continuation
        public final fa0 getContext() {
            kj0 kj0Var = in0.f7320a;
            return mf2.f10544a;
        }

        @Override // kotlin.coroutines.Continuation
        public final void resumeWith(Object obj) {
            boolean z = obj instanceof Result.Failure;
            MethodChannel.Result result = this.f3451a;
            d53 d53Var = d53.this;
            if (!z) {
                d53Var.m9744g(result, obj);
                return;
            }
            Throwable th = ((Result.Failure) obj).exception;
            d53Var.m9742e(result, "requestPermission failed with error: " + th.getMessage() + "\n" + th.getStackTrace());
        }
    }

    private d53() {
    }

    /* JADX INFO: renamed from: j */
    public static d53 m2905j() {
        if (f3447w == null) {
            f3447w = new d53();
        }
        return f3447w;
    }

    @Override // p000.io1
    /* JADX INFO: renamed from: a */
    public final void mo2906a(boolean z) {
        HashMap map = new HashMap();
        map.put("permission", Boolean.valueOf(z));
        m9740c("OneSignal#onNotificationPermissionDidChange", map);
    }

    /* JADX INFO: renamed from: k */
    public final void m2907k(vu2 vu2Var) {
        try {
            m9740c("OneSignal#onClickNotification", i53.m4818e(vu2Var));
        } catch (JSONException e) {
            e.getStackTrace();
            String str = "Encountered an error attempting to convert INotificationClickEvent object to hash map:" + e.toString();
            qd2 qd2Var = qd2.f14085a;
            qd2.m9188c(gc2.ERROR, str, null);
        }
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) throws Exception {
        boolean zContentEquals = methodCall.method.contentEquals("OneSignal#displayNotification");
        ConcurrentHashMap concurrentHashMap = this.f3448e;
        if (zContentEquals) {
            String str = (String) methodCall.argument("notificationId");
            wn1 wn1Var = (wn1) concurrentHashMap.get(str);
            if (wn1Var != null) {
                ((n03) wn1Var).f10910a.f12918a.m8987a(Boolean.TRUE);
                m9744g(result, null);
                return;
            } else {
                String strM7632h = n32.m7632h("Could not find onWillDisplayNotification event for notification with id: ", str);
                qd2 qd2Var = qd2.f14085a;
                qd2.m9188c(gc2.ERROR, strM7632h, null);
                return;
            }
        }
        boolean zContentEquals2 = methodCall.method.contentEquals("OneSignal#preventDefault");
        ConcurrentHashMap concurrentHashMap2 = this.f3449f;
        if (zContentEquals2) {
            String str2 = (String) methodCall.argument("notificationId");
            wn1 wn1Var2 = (wn1) concurrentHashMap.get(str2);
            if (wn1Var2 == null) {
                String strM7632h2 = n32.m7632h("Could not find onWillDisplayNotification event for notification with id: ", str2);
                qd2 qd2Var2 = qd2.f14085a;
                qd2.m9188c(gc2.ERROR, strM7632h2, null);
                return;
            } else {
                qd2 qd2Var3 = qd2.f14085a;
                qd2.m9188c(gc2.DEBUG, "NotificationWillDisplayEvent.preventDefault(false)", null);
                ((n03) wn1Var2).f10911b = true;
                concurrentHashMap2.put(str2, wn1Var2);
                m9744g(result, null);
                return;
            }
        }
        if (!methodCall.method.contentEquals("OneSignal#proceedWithWillDisplay")) {
            m9745h(result, new c53(this, methodCall, result));
            return;
        }
        String str3 = (String) methodCall.argument("notificationId");
        wn1 wn1Var3 = (wn1) concurrentHashMap.get(str3);
        if (wn1Var3 == null) {
            String strM7632h3 = n32.m7632h("Could not find onWillDisplayNotification event for notification with id: ", str3);
            qd2 qd2Var4 = qd2.f14085a;
            qd2.m9188c(gc2.ERROR, strM7632h3, null);
        } else if (concurrentHashMap2.containsKey(str3)) {
            m9744g(result, null);
        } else {
            ((n03) wn1Var3).f10910a.f12918a.m8987a(Boolean.TRUE);
            m9744g(result, null);
        }
    }
}
