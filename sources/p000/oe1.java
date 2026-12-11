package p000;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageInstaller;
import android.content.pm.PackageManager;
import android.os.Build;
import android.util.Log;
import io.flutter.plugins.firebase.auth.Constants;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class oe1 {

    /* JADX INFO: renamed from: b */
    public static boolean f11776b = false;

    /* JADX INFO: renamed from: c */
    public static boolean f11777c = false;

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ int f11779e = 0;

    /* JADX INFO: renamed from: a */
    public static final AtomicBoolean f11775a = new AtomicBoolean();

    /* JADX INFO: renamed from: d */
    public static final AtomicBoolean f11778d = new AtomicBoolean();

    /* JADX INFO: renamed from: a */
    public static boolean m8111a(Context context) {
        try {
            if (!f11777c) {
                PackageInfo packageInfoM11532b = cy4.m2831a(context).m11532b(Build.VERSION.SDK_INT >= 28 ? 134217792 : 64, "com.google.android.gms");
                re1.m9504a(context);
                if (packageInfoM11532b == null || re1.m9505c(packageInfoM11532b, false) || !re1.m9505c(packageInfoM11532b, true)) {
                    f11776b = false;
                } else {
                    f11776b = true;
                }
            }
        } catch (PackageManager.NameNotFoundException e) {
            Log.w("GooglePlayServicesUtil", "Cannot find Google Play services package name.", e);
        } finally {
            f11777c = true;
        }
        return f11776b || !Constants.USER.equals(Build.TYPE);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m8112b(Context context) {
        try {
            Iterator<PackageInstaller.SessionInfo> it = context.getPackageManager().getPackageInstaller().getAllSessions().iterator();
            while (it.hasNext()) {
                if ("com.google.android.gms".equals(it.next().getAppPackageName())) {
                    return true;
                }
            }
            return context.getPackageManager().getApplicationInfo("com.google.android.gms", 8192).enabled;
        } catch (PackageManager.NameNotFoundException | Exception unused) {
            return false;
        }
    }
}
