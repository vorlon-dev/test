package p000;

import android.content.Context;
import android.util.Log;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class b43 {

    /* JADX INFO: renamed from: c */
    public static volatile gn0 f1299c;

    /* JADX INFO: renamed from: f */
    public static boolean f1302f;

    /* JADX INFO: renamed from: g */
    public static ce3 f1303g;

    /* JADX INFO: renamed from: h */
    public static volatile boolean f1304h;

    /* JADX INFO: renamed from: a */
    public static final b43 f1297a = new b43();

    /* JADX INFO: renamed from: b */
    public static final ThreadLocal f1298b = new ThreadLocal();

    /* JADX INFO: renamed from: d */
    public static final Object f1300d = new Object();

    /* JADX INFO: renamed from: e */
    public static final Object f1301e = new Object();

    /* JADX INFO: renamed from: i */
    public static final Object f1305i = new Object();

    private b43() {
    }

    /* JADX INFO: renamed from: a */
    public static gn0 m1324a() {
        ce3 ce3Var;
        boolean z;
        gn0 gn0Var = f1299c;
        if (gn0Var != null) {
            return gn0Var;
        }
        synchronized (f1300d) {
            try {
                gn0 gn0Var2 = f1299c;
                if (gn0Var2 != null) {
                    return gn0Var2;
                }
                a43 a43Var = new a43(C2829tc.f16030a);
                try {
                    hn0.f6722a.getClass();
                    ce3Var = ee3.m3373a(a43Var);
                } catch (Throwable th) {
                    ce3Var = new ce3(new y52(), "off, choice failed", true, th);
                }
                gn0 gn0Var3 = f1299c;
                if (gn0Var3 != null) {
                    ce3Var.f2210a.shutdown();
                } else {
                    a64 a64Var = a64.f110a;
                    String str = ce3Var.f2210a instanceof y52 ? "lazy" : "bootstrap";
                    String str2 = ce3Var.f2211b;
                    a64Var.getClass();
                    str2.getClass();
                    if (a64.f112c.compareAndSet(-1L, a64.m180d())) {
                        a64.f113d = str;
                        a64.f114e = str2;
                    }
                    f1299c = ce3Var.f2210a;
                }
                if (!Thread.holdsLock(f1300d)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(ce3Var.f2211b);
                    sb.append("; pools=");
                    sb.append(ce3Var.f2210a instanceof y52 ? "lazy" : "bootstrap");
                    m1328e(sb.toString(), ce3Var.f2213d, ce3Var.f2212c);
                    if (ce3Var.f2212c) {
                        synchronized (f1301e) {
                            z = f1302f;
                            hn0.f6722a.getClass();
                            if (!z) {
                                f1303g = ce3Var;
                            }
                        }
                        if (z) {
                            try {
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(ce3Var.f2211b);
                                sb2.append("; pools=");
                                sb2.append(ce3Var.f2210a instanceof y52 ? "lazy" : "bootstrap");
                                String strConcat = "OneSignalDispatchers: sdk_dispatcher_bootstrap ".concat(sb2.toString());
                                Throwable th2 = ce3Var.f2213d;
                                qd2 qd2Var = qd2.f14085a;
                                qd2.m9188c(gc2.WARN, strConcat, th2);
                            } catch (RuntimeException unused) {
                            }
                        }
                    }
                }
                return gn0Var3 == null ? ce3Var.f2210a : gn0Var3;
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static n54 m1325b(n91 n91Var) {
        n91Var.getClass();
        return ym4.m11704s(m1324a().mo3145a(), null, new w33(n91Var, null), 3);
    }

    /* JADX INFO: renamed from: c */
    public static n54 m1326c(n91 n91Var) {
        n91Var.getClass();
        return ym4.m11704s(m1324a().mo3146b(), null, new x33(n91Var, null), 3);
    }

    /* JADX INFO: renamed from: d */
    public static void m1327d(String str, Throwable th) {
        ThreadLocal threadLocal = f1298b;
        Object obj = threadLocal.get();
        Boolean bool = Boolean.TRUE;
        if (nz1.m7903b(obj, bool)) {
            m1328e(str, th, true);
            return;
        }
        threadLocal.set(bool);
        try {
            String strConcat = "OneSignalDispatchers: ".concat(str);
            qd2 qd2Var = qd2.f14085a;
            qd2.m9188c(gc2.WARN, strConcat, th);
        } catch (RuntimeException unused) {
            m1328e(str, th, true);
        } finally {
            threadLocal.remove();
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m1328e(String str, Throwable th, boolean z) {
        String strConcat = "sdk_dispatcher_bootstrap: ".concat(str);
        try {
            if (qd2.m9186a(z ? gc2.WARN : gc2.INFO)) {
                if (z) {
                    Log.w("OneSignal", strConcat, th);
                } else {
                    Log.i("OneSignal", strConcat);
                }
            }
        } catch (RuntimeException unused) {
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m1329f(Context context) {
        Context applicationContext;
        if (context != null) {
            C2829tc.f16030a.getClass();
            if (C2829tc.f16031b == null) {
                try {
                    applicationContext = context.getApplicationContext();
                } catch (Throwable unused) {
                    applicationContext = null;
                }
                C2829tc.f16031b = applicationContext;
            }
        }
        if (f1304h) {
            return;
        }
        synchronized (f1305i) {
            if (f1304h) {
                return;
            }
            f1304h = true;
            Unit unit = Unit.INSTANCE;
            try {
                m1324a().mo3150f();
            } catch (Throwable th) {
                synchronized (f1305i) {
                    f1304h = false;
                    Unit unit2 = Unit.INSTANCE;
                    m1327d("prewarm failed", th);
                }
            }
        }
    }
}
