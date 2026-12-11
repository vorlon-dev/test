package p000;

import android.content.Context;
import android.os.Bundle;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC1093a;
import java.lang.reflect.Method;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class a01 implements ak1 {
    public static final C0002a Companion = new C0002a(null);

    /* JADX INFO: renamed from: f */
    public static Class f6f;

    /* JADX INFO: renamed from: a */
    public final ck1 f7a;

    /* JADX INFO: renamed from: b */
    public final g60 f8b;

    /* JADX INFO: renamed from: c */
    public AtomicLong f9c;

    /* JADX INFO: renamed from: d */
    public AtomicLong f10d;

    /* JADX INFO: renamed from: e */
    public Object f11e;

    public a01(ck1 ck1Var, g60 g60Var, mp1 mp1Var) {
        ck1Var.getClass();
        g60Var.getClass();
        mp1Var.getClass();
        this.f7a = ck1Var;
        this.f8b = g60Var;
    }

    @Override // p000.ak1
    /* JADX INFO: renamed from: a */
    public final void mo0a(String str, String str2) {
        str.getClass();
        if (((e60) this.f8b.m10556a()).getFirebaseAnalytics()) {
            try {
                Object objM2c = m2c();
                Method methodM3a = C0002a.m3a(Companion, f6f);
                Bundle bundle = new Bundle();
                bundle.putString("source", "OneSignal");
                bundle.putString("medium", "notification");
                bundle.putString("notification_id", str);
                bundle.putString("campaign", str2);
                methodM3a.getClass();
                methodM3a.invoke(objM2c, "os_notification_received", bundle);
                if (this.f9c == null) {
                    this.f9c = new AtomicLong();
                }
                AtomicLong atomicLong = this.f9c;
                atomicLong.getClass();
                atomicLong.set(System.currentTimeMillis());
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    @Override // p000.ak1
    /* JADX INFO: renamed from: b */
    public final void mo1b(String str, String str2) {
        str.getClass();
        if (((e60) this.f8b.m10556a()).getFirebaseAnalytics()) {
            if (this.f10d == null) {
                this.f10d = new AtomicLong();
            }
            AtomicLong atomicLong = this.f10d;
            atomicLong.getClass();
            atomicLong.set(System.currentTimeMillis());
            try {
                Object objM2c = m2c();
                Method methodM3a = C0002a.m3a(Companion, f6f);
                Bundle bundle = new Bundle();
                bundle.putString("source", "OneSignal");
                bundle.putString("medium", "notification");
                bundle.putString("notification_id", str);
                bundle.putString("campaign", str2);
                methodM3a.getClass();
                methodM3a.invoke(objM2c, "os_notification_opened", bundle);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final Object m2c() {
        Method method;
        if (this.f11e == null) {
            C0002a c0002a = Companion;
            Class cls = f6f;
            c0002a.getClass();
            try {
                cls.getClass();
                method = cls.getMethod("getInstance", Context.class);
            } catch (NoSuchMethodException e) {
                e.printStackTrace();
                method = null;
            }
            try {
                method.getClass();
                Context context = ((ViewTreeObserverOnGlobalLayoutListenerC1093a) this.f7a).f3046e;
                context.getClass();
                this.f11e = method.invoke(null, context);
            } catch (Throwable th) {
                th.printStackTrace();
                return null;
            }
        }
        return this.f11e;
    }

    /* JADX INFO: renamed from: a01$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C0002a {
        public /* synthetic */ C0002a(si0 si0Var) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public static final Method m3a(C0002a c0002a, Class cls) {
            c0002a.getClass();
            try {
                cls.getClass();
                return cls.getMethod("logEvent", String.class, Bundle.class);
            } catch (NoSuchMethodException e) {
                e.printStackTrace();
                return null;
            }
        }

        private C0002a() {
        }
    }
}
