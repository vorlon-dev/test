package p000;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.SystemClock;
import android.util.Log;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class wh3 {

    /* JADX INFO: renamed from: a */
    public static final de1 f18352a = de1.f3609b;

    /* JADX INFO: renamed from: b */
    public static final Object f18353b = new Object();

    /* JADX INFO: renamed from: c */
    public static Method f18354c = null;

    /* JADX INFO: renamed from: d */
    public static boolean f18355d = false;

    /* JADX WARN: Code duplicated, block: B:32:0x0095  */
    /* JADX WARN: Code duplicated, block: B:41:0x00e4 A[Catch: all -> 0x0066, TryCatch #0 {, blocks: (B:12:0x0054, B:15:0x005b, B:22:0x007e, B:23:0x0083, B:20:0x006a, B:25:0x0085, B:27:0x008a, B:33:0x0096, B:35:0x009a, B:38:0x00d4, B:41:0x00e4, B:42:0x00e9, B:44:0x00eb, B:45:0x00f7), top: B:48:0x0054, inners: #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00eb A[Catch: all -> 0x0066, TryCatch #0 {, blocks: (B:12:0x0054, B:15:0x005b, B:22:0x007e, B:23:0x0083, B:20:0x006a, B:25:0x0085, B:27:0x008a, B:33:0x0096, B:35:0x009a, B:38:0x00d4, B:41:0x00e4, B:42:0x00e9, B:44:0x00eb, B:45:0x00f7), top: B:48:0x0054, inners: #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x009a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public static void m11022a(Context context) {
        boolean z;
        Context contextCreatePackageContext;
        Context context2;
        lh0.m7229l(context, "Context must not be null");
        f18352a.getClass();
        int i = oe1.f11779e;
        de1 de1Var = de1.f3609b;
        int iM3058c = de1Var.m3058c(context, 11925000);
        if (iM3058c != 0) {
            Intent intentM3057a = de1Var.m3057a(iM3058c, context, "e");
            StringBuilder sb = new StringBuilder(String.valueOf(iM3058c).length() + 46);
            sb.append("GooglePlayServices not available due to error ");
            sb.append(iM3058c);
            Log.e("GooglePlayServicesUtil", sb.toString());
            if (intentM3057a != null) {
                throw new ke1("Google Play Services not available");
            }
            throw new je1();
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        synchronized (f18353b) {
            Context context3 = null;
            if (f18355d) {
                z = f18355d;
                contextCreatePackageContext = context.createPackageContext("com.google.android.gms", 3);
                if (contextCreatePackageContext != null) {
                    f18355d = true;
                    if (!z) {
                        long jUptimeMillis2 = SystemClock.uptimeMillis();
                        ClassLoader classLoader = contextCreatePackageContext.getClassLoader();
                        kx4 kx4Var = new kx4(Context.class, context, false);
                        Class cls = Long.TYPE;
                        i15.m4772F(classLoader.loadClass("com.google.android.gms.common.security.ProviderInstallerImpl"), "reportRequestStats2", kx4Var, new ns5(cls, Long.valueOf(jUptimeMillis), false), new ns5(cls, Long.valueOf(jUptimeMillis2), false));
                    }
                    context3 = contextCreatePackageContext;
                }
                if (context3 != null) {
                    m11023b(context3, "com.google.android.gms.common.security.ProviderInstallerImpl");
                    return;
                } else {
                    Log.e("ProviderInstaller", "Failed to get remote context");
                    throw new je1();
                }
            }
            try {
                context2 = tp0.m10092c(context, tp0.f16312d, "com.google.android.gms.providerinstaller.dynamite").f16323a;
            } catch (qp0 e) {
                Log.w("ProviderInstaller", "Failed to load providerinstaller module: ".concat(String.valueOf(e.getMessage())));
                context2 = null;
            }
            if (context2 != null) {
                m11023b(context2, "com.google.android.gms.providerinstaller.ProviderInstallerImpl");
                return;
            }
            z = f18355d;
            try {
                contextCreatePackageContext = context.createPackageContext("com.google.android.gms", 3);
            } catch (PackageManager.NameNotFoundException unused) {
                contextCreatePackageContext = null;
            }
            if (contextCreatePackageContext != null) {
                f18355d = true;
                if (!z) {
                    try {
                        long jUptimeMillis3 = SystemClock.uptimeMillis();
                        ClassLoader classLoader2 = contextCreatePackageContext.getClassLoader();
                        kx4 kx4Var2 = new kx4(Context.class, context, false);
                        Class cls2 = Long.TYPE;
                        i15.m4772F(classLoader2.loadClass("com.google.android.gms.common.security.ProviderInstallerImpl"), "reportRequestStats2", kx4Var2, new ns5(cls2, Long.valueOf(jUptimeMillis), false), new ns5(cls2, Long.valueOf(jUptimeMillis3), false));
                    } catch (Exception e2) {
                        Log.w("ProviderInstaller", "Failed to report request stats: ".concat(e2.toString()));
                    }
                }
                context3 = contextCreatePackageContext;
            }
            if (context3 != null) {
                m11023b(context3, "com.google.android.gms.common.security.ProviderInstallerImpl");
                return;
            } else {
                Log.e("ProviderInstaller", "Failed to get remote context");
                throw new je1();
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m11023b(Context context, String str) throws je1 {
        try {
            if (f18354c == null) {
                f18354c = context.getClassLoader().loadClass(str).getMethod("insertProvider", Context.class);
            }
            f18354c.invoke(null, context);
        } catch (Exception e) {
            Throwable cause = e.getCause();
            if (Log.isLoggable("ProviderInstaller", 6)) {
                Log.e("ProviderInstaller", "Failed to install provider: ".concat(String.valueOf(cause == null ? e.toString() : cause.toString())));
            }
            throw new je1();
        }
    }
}
