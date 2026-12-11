package p000;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.onesignal.common.AndroidUtils;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC1093a;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class jm0 implements xk1 {
    public static final C2372a Companion = new C2372a(null);

    /* JADX INFO: renamed from: a */
    public final ck1 f8556a;

    public jm0(ck1 ck1Var) {
        ck1Var.getClass();
        this.f8556a = ck1Var;
    }

    /* JADX INFO: renamed from: a */
    public final vk1 m6544a() {
        ck1 ck1Var = this.f8556a;
        try {
            Class.forName("com.amazon.device.messaging.ADM");
            return vk1.Fire;
        } catch (ClassNotFoundException unused) {
            boolean z = false;
            try {
                Class.forName("com.huawei.hms.api.HuaweiApiAvailability");
                Class.forName("com.huawei.agconnect.config.AGConnectServicesConfig");
                Class.forName("com.huawei.hms.aaid.HmsInstanceId");
                Class<?> cls = Class.forName("com.huawei.hms.api.HuaweiApiAvailability");
                Method method = cls.getMethod("getInstance", null);
                Method method2 = cls.getMethod("isHuaweiMobileServicesAvailable", Context.class);
                Object objInvoke = method.invoke(null, null);
                Context context = ((ViewTreeObserverOnGlobalLayoutListenerC1093a) ck1Var).f3046e;
                context.getClass();
                Object objInvoke2 = method2.invoke(objInvoke, context);
                objInvoke2.getClass();
                if (((Integer) objInvoke2).intValue() == 0) {
                    z = true;
                }
            } catch (ClassNotFoundException unused2) {
            }
            boolean zM6545b = m6545b("com.google.android.gms");
            if (zM6545b && z) {
                Context context2 = ((ViewTreeObserverOnGlobalLayoutListenerC1093a) ck1Var).f3046e;
                context2.getClass();
                AndroidUtils.f3031a.getClass();
                return AndroidUtils.m2592b(context2, "com.onesignal.preferHMS") ? vk1.Huawei : vk1.Android;
            }
            if (zM6545b) {
                return vk1.Android;
            }
            if (z) {
                return vk1.Huawei;
            }
            if (m6545b("com.google.android.gms")) {
                return vk1.Android;
            }
            return m6545b("com.huawei.hwid") ? vk1.Huawei : vk1.Android;
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m6545b(String str) {
        ApplicationInfo applicationInfo;
        try {
            Context context = ((ViewTreeObserverOnGlobalLayoutListenerC1093a) this.f8556a).f3046e;
            context.getClass();
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(str, 128);
            return (packageInfo == null || (applicationInfo = packageInfo.applicationInfo) == null || !applicationInfo.enabled) ? false : true;
        } catch (PackageManager.NameNotFoundException | NullPointerException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: jm0$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C2372a {
        public /* synthetic */ C2372a(si0 si0Var) {
            this();
        }

        private C2372a() {
        }
    }
}
