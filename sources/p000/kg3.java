package p000;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.util.Log;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class kg3 {

    /* JADX INFO: renamed from: a */
    public static final String f9194a = xc2.m11247j("ProcessUtils");

    /* JADX INFO: renamed from: a */
    public static final boolean m6762a(Context context, k04 k04Var) {
        String strM9479a;
        Object next;
        context.getClass();
        k04Var.getClass();
        if (Build.VERSION.SDK_INT >= 28) {
            strM9479a = C2734r9.f14659a.m9479a();
        } else {
            strM9479a = null;
            try {
                Method declaredMethod = Class.forName("android.app.ActivityThread", false, ix4.class.getClassLoader()).getDeclaredMethod("currentProcessName", null);
                declaredMethod.setAccessible(true);
                Object objInvoke = declaredMethod.invoke(null, null);
                objInvoke.getClass();
                if (objInvoke instanceof String) {
                    strM9479a = (String) objInvoke;
                } else {
                    int iMyPid = Process.myPid();
                    Object systemService = context.getSystemService("activity");
                    systemService.getClass();
                    List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) systemService).getRunningAppProcesses();
                    if (runningAppProcesses != null) {
                        Iterator<T> it = runningAppProcesses.iterator();
                        do {
                            if (!it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                        } while (((ActivityManager.RunningAppProcessInfo) next).pid != iMyPid);
                        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) next;
                        if (runningAppProcessInfo != null) {
                            strM9479a = runningAppProcessInfo.processName;
                        }
                    }
                }
            } catch (Throwable th) {
                if (xc2.m11246h().f18893b <= 3) {
                    Log.d(f9194a, "Unable to check ActivityThread for processName", th);
                }
            }
        }
        return nz1.m7903b(strM9479a, context.getApplicationInfo().processName);
    }
}
