package p000;

import android.app.ActivityManager;
import android.app.Application;
import android.bluetooth.BluetoothManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.location.LocationManager;
import android.net.Uri;
import android.os.Build;
import android.os.Process;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.util.Log;
import io.flutter.plugins.firebase.auth.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class dg3 {

    /* JADX INFO: renamed from: a */
    public static final dg3 f3671a = new dg3();

    /* JADX WARN: Code duplicated, block: B:53:0x00bc  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r8v0, types: [nl2] */
    /* JADX INFO: renamed from: a */
    public static void m3084a(int i, Context context, nl2 nl2Var, nl2 nl2Var2) {
        if (context == null) {
            Log.d("permissions_handler", "Context cannot be null.");
            nl2Var2.f11258a.error("PermissionHandler.ServiceManager", "Android context cannot be null.", null);
            return;
        }
        ?? IsLocationEnabled = 1;
        if (i == 3 || i == 4 || i == 5) {
            if (Build.VERSION.SDK_INT >= 28) {
                LocationManager locationManager = (LocationManager) context.getSystemService(LocationManager.class);
                if (locationManager == null) {
                    IsLocationEnabled = 0;
                } else {
                    IsLocationEnabled = locationManager.isLocationEnabled();
                }
            } else {
                try {
                    if (Settings.Secure.getInt(context.getContentResolver(), "location_mode") == 0) {
                        IsLocationEnabled = 0;
                    }
                } catch (Settings.SettingNotFoundException e) {
                    e.printStackTrace();
                }
            }
            nl2Var.m7792a(IsLocationEnabled);
            return;
        }
        if (i == 21) {
            nl2Var.m7792a(((BluetoothManager) context.getSystemService("bluetooth")).getAdapter().isEnabled() ? 1 : 0);
            return;
        }
        if (i != 8) {
            if (i == 16) {
                nl2Var.m7792a(1);
                return;
            } else {
                nl2Var.m7792a(2);
                return;
            }
        }
        PackageManager packageManager = context.getPackageManager();
        if (!packageManager.hasSystemFeature("android.hardware.telephony")) {
            nl2Var.m7792a(2);
            return;
        }
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService(Constants.SIGN_IN_METHOD_PHONE);
        if (telephonyManager == null || telephonyManager.getPhoneType() == 0) {
            nl2Var.m7792a(2);
            return;
        }
        Intent intent = new Intent("android.intent.action.CALL");
        intent.setData(Uri.parse("tel:123123"));
        if ((Build.VERSION.SDK_INT >= 33 ? packageManager.queryIntentActivities(intent, PackageManager.ResolveInfoFlags.of(0L)) : packageManager.queryIntentActivities(intent, 0)).isEmpty()) {
            nl2Var.m7792a(2);
        } else if (telephonyManager.getSimState() != 5) {
            nl2Var.m7792a(0);
        } else {
            nl2Var.m7792a(1);
        }
    }

    /* JADX INFO: renamed from: b */
    public static ArrayList m3085b(Context context) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        context.getClass();
        int i = context.getApplicationInfo().uid;
        String str = context.getApplicationInfo().processName;
        Object systemService = context.getSystemService("activity");
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        if (activityManager == null || (runningAppProcesses = activityManager.getRunningAppProcesses()) == null) {
            runningAppProcesses = mr0.f10746a;
        }
        ArrayList arrayListM4360B0 = h10.m4360B0(runningAppProcesses);
        ArrayList<ActivityManager.RunningAppProcessInfo> arrayList = new ArrayList();
        for (Object obj : arrayListM4360B0) {
            if (((ActivityManager.RunningAppProcessInfo) obj).uid == i) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(j10.m6215t0(arrayList, 10));
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : arrayList) {
            C2567nk c2567nk = new C2567nk();
            String str2 = runningAppProcessInfo.processName;
            if (str2 == null) {
                C0522cg.m1954n("Null processName");
                return null;
            }
            c2567nk.f11204a = str2;
            c2567nk.f11205b = runningAppProcessInfo.pid;
            byte b = (byte) (c2567nk.f11208e | 1);
            c2567nk.f11206c = runningAppProcessInfo.importance;
            c2567nk.f11208e = (byte) (b | 2);
            c2567nk.f11207d = nz1.m7903b(str2, str);
            c2567nk.f11208e = (byte) (c2567nk.f11208e | 4);
            arrayList2.add(c2567nk.m7761a());
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: c */
    public mc0 m3086c(Context context) {
        Object next;
        String processName;
        context.getClass();
        int iMyPid = Process.myPid();
        Iterator it = m3085b(context).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((C2612ok) ((mc0) next)).f11881b != iMyPid);
        mc0 mc0Var = (mc0) next;
        if (mc0Var != null) {
            return mc0Var;
        }
        int i = Build.VERSION.SDK_INT;
        if (i > 33) {
            processName = Process.myProcessName();
            processName.getClass();
        } else if (i < 28 || (processName = Application.getProcessName()) == null) {
            processName = "";
        }
        C2567nk c2567nk = new C2567nk();
        c2567nk.f11204a = processName;
        c2567nk.f11205b = iMyPid;
        byte b = (byte) (c2567nk.f11208e | 1);
        c2567nk.f11206c = 0;
        c2567nk.f11207d = false;
        c2567nk.f11208e = (byte) (((byte) (b | 2)) | 4);
        return c2567nk.m7761a();
    }
}
