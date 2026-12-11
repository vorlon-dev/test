package p000;

import android.app.Activity;
import android.app.AlarmManager;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.PowerManager;
import android.provider.Settings;
import android.util.Log;
import androidx.media3.extractor.flac.FlacConstants;
import io.flutter.plugin.common.PluginRegistry;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ja3 implements PluginRegistry.ActivityResultListener, PluginRegistry.RequestPermissionsResultListener {

    /* JADX INFO: renamed from: a */
    public final Context f8301a;

    /* JADX INFO: renamed from: b */
    public nl2 f8302b;

    /* JADX INFO: renamed from: c */
    public Activity f8303c;

    /* JADX INFO: renamed from: d */
    public int f8304d;

    /* JADX INFO: renamed from: e */
    public HashMap f8305e;

    public ja3(Context context) {
        this.f8301a = context;
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0021, code lost:
    
        if (new p000.xx2(r6).f19267b.areNotificationsEnabled() != false) goto L8;
     */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int m6372a(int r18) {
        /*
            Method dump skipped, instruction units count: 485
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.ja3.m6372a(int):int");
    }

    /* JADX INFO: renamed from: b */
    public final boolean m6373b() {
        ArrayList arrayListM11157d = AbstractC2985x2.m11157d(this.f8301a, 37);
        boolean z = arrayListM11157d != null && arrayListM11157d.contains("android.permission.WRITE_CALENDAR");
        boolean z2 = arrayListM11157d != null && arrayListM11157d.contains("android.permission.READ_CALENDAR");
        if (z && z2) {
            return true;
        }
        if (!z) {
            Log.d("permissions_handler", "android.permission.WRITE_CALENDAR missing in manifest");
        }
        if (!z2) {
            Log.d("permissions_handler", "android.permission.READ_CALENDAR missing in manifest");
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public final void m6374c(int i, String str) {
        if (this.f8303c == null) {
            return;
        }
        Intent intent = new Intent(str);
        if (!str.equals("android.settings.NOTIFICATION_POLICY_ACCESS_SETTINGS")) {
            intent.setData(Uri.parse("package:" + this.f8303c.getPackageName()));
        }
        this.f8303c.startActivityForResult(intent, i);
        this.f8304d++;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.flutter.plugin.common.PluginRegistry.ActivityResultListener, com.pichillilorenzo.flutter_inappwebview_android.in_app_browser.ActivityResultListener
    public final boolean onActivityResult(int i, int i2, Intent intent) {
        int i3;
        int iCanScheduleExactAlarms;
        Activity activity = this.f8303c;
        boolean z = false;
        z = false;
        if (activity != null) {
            if (this.f8305e == null) {
                this.f8304d = 0;
                return false;
            }
            if (i == 209) {
                Context context = this.f8301a;
                String packageName = context.getPackageName();
                PowerManager powerManager = (PowerManager) context.getSystemService("power");
                if (powerManager != null && powerManager.isIgnoringBatteryOptimizations(packageName)) {
                    z = true;
                }
                i3 = 16;
                iCanScheduleExactAlarms = z;
            } else if (i == 210) {
                if (Build.VERSION.SDK_INT >= 30) {
                    i3 = 22;
                    iCanScheduleExactAlarms = Environment.isExternalStorageManager();
                }
            } else if (i == 211) {
                i3 = 23;
                iCanScheduleExactAlarms = Settings.canDrawOverlays(activity);
            } else if (i == 212) {
                if (Build.VERSION.SDK_INT >= 26) {
                    i3 = 24;
                    iCanScheduleExactAlarms = activity.getPackageManager().canRequestPackageInstalls();
                }
            } else if (i == 213) {
                i3 = 27;
                iCanScheduleExactAlarms = ((NotificationManager) activity.getSystemService("notification")).isNotificationPolicyAccessGranted();
            } else if (i == 214) {
                i3 = 34;
                iCanScheduleExactAlarms = Build.VERSION.SDK_INT >= 31 ? ((AlarmManager) activity.getSystemService("alarm")).canScheduleExactAlarms() : true;
            }
            this.f8305e.put(Integer.valueOf(i3), Integer.valueOf(iCanScheduleExactAlarms));
            int i4 = this.f8304d - 1;
            this.f8304d = i4;
            nl2 nl2Var = this.f8302b;
            if (nl2Var != null && i4 == 0) {
                nl2Var.f11258a.success(this.f8305e);
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // io.flutter.plugin.common.PluginRegistry.RequestPermissionsResultListener
    public final boolean onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        int i2;
        int i3 = 8;
        if (i != 24) {
            this.f8304d = 0;
            return false;
        }
        if (this.f8305e == null) {
            return false;
        }
        if (strArr.length == 0 && iArr.length == 0) {
            Log.w("permissions_handler", "onRequestPermissionsResult is called without results. This is probably caused by interfering request codes. If you see this error, please file an issue in flutter-permission-handler, including a list of plugins used by this application: https://github.com/Baseflow/flutter-permission-handler/issues");
            return false;
        }
        List listAsList = Arrays.asList(strArr);
        int iIndexOf = listAsList.indexOf("android.permission.WRITE_CALENDAR");
        if (iIndexOf >= 0) {
            int iM11167n = AbstractC2985x2.m11167n(this.f8303c, "android.permission.WRITE_CALENDAR", iArr[iIndexOf]);
            this.f8305e.put(36, Integer.valueOf(iM11167n));
            int iIndexOf2 = listAsList.indexOf("android.permission.READ_CALENDAR");
            if (iIndexOf2 >= 0) {
                int iM11167n2 = AbstractC2985x2.m11167n(this.f8303c, "android.permission.READ_CALENDAR", iArr[iIndexOf2]);
                Integer numValueOf = Integer.valueOf(iM11167n);
                Integer numValueOf2 = Integer.valueOf(iM11167n2);
                HashSet hashSet = new HashSet();
                hashSet.add(numValueOf);
                hashSet.add(numValueOf2);
                Integer numM11166m = AbstractC2985x2.m11166m(hashSet);
                this.f8305e.put(37, numM11166m);
                this.f8305e.put(0, numM11166m);
            }
        }
        int i4 = 0;
        while (i4 < strArr.length) {
            String str = strArr[i4];
            if (!str.equals("android.permission.WRITE_CALENDAR") && !str.equals("android.permission.READ_CALENDAR")) {
                int i5 = -1;
                switch (str.hashCode()) {
                    case -2062386608:
                        if (str.equals("android.permission.READ_SMS")) {
                            i5 = 0;
                        }
                        break;
                    case -1928411001:
                        if (str.equals("android.permission.READ_CALENDAR")) {
                            i5 = 1;
                        }
                        break;
                    case -1925850455:
                        if (str.equals("android.permission.POST_NOTIFICATIONS")) {
                            i5 = 2;
                        }
                        break;
                    case -1921431796:
                        if (str.equals("android.permission.READ_CALL_LOG")) {
                            i5 = 3;
                        }
                        break;
                    case -1888586689:
                        if (str.equals("android.permission.ACCESS_FINE_LOCATION")) {
                            i5 = 4;
                        }
                        break;
                    case -1813079487:
                        if (str.equals("android.permission.MANAGE_EXTERNAL_STORAGE")) {
                            i5 = 5;
                        }
                        break;
                    case -1783097621:
                        if (str.equals("android.permission.ACCESS_NOTIFICATION_POLICY")) {
                            i5 = 6;
                        }
                        break;
                    case -1561629405:
                        if (str.equals("android.permission.SYSTEM_ALERT_WINDOW")) {
                            i5 = 7;
                        }
                        break;
                    case -1479758289:
                        if (str.equals("android.permission.RECEIVE_WAP_PUSH")) {
                            i5 = i3;
                        }
                        break;
                    case -1238066820:
                        if (str.equals("android.permission.BODY_SENSORS")) {
                            i5 = 9;
                        }
                        break;
                    case -1164582768:
                        if (str.equals("android.permission.READ_PHONE_NUMBERS")) {
                            i5 = 10;
                        }
                        break;
                    case -909527021:
                        if (str.equals("android.permission.NEARBY_WIFI_DEVICES")) {
                            i5 = 11;
                        }
                        break;
                    case -895679497:
                        if (str.equals("android.permission.RECEIVE_MMS")) {
                            i5 = 12;
                        }
                        break;
                    case -895673731:
                        if (str.equals("android.permission.RECEIVE_SMS")) {
                            i5 = 13;
                        }
                        break;
                    case -798669607:
                        if (str.equals("android.permission.BLUETOOTH_CONNECT")) {
                            i5 = 14;
                        }
                        break;
                    case -406040016:
                        if (str.equals("android.permission.READ_EXTERNAL_STORAGE")) {
                            i5 = 15;
                        }
                        break;
                    case -63024214:
                        if (str.equals("android.permission.ACCESS_COARSE_LOCATION")) {
                            i5 = 16;
                        }
                        break;
                    case -5573545:
                        if (str.equals("android.permission.READ_PHONE_STATE")) {
                            i5 = 17;
                        }
                        break;
                    case 52602690:
                        if (str.equals("android.permission.SEND_SMS")) {
                            i5 = 18;
                        }
                        break;
                    case 112197485:
                        if (str.equals("android.permission.CALL_PHONE")) {
                            i5 = 19;
                        }
                        break;
                    case 175802396:
                        if (str.equals("android.permission.READ_MEDIA_IMAGES")) {
                            i5 = 20;
                        }
                        break;
                    case 214526995:
                        if (str.equals("android.permission.WRITE_CONTACTS")) {
                            i5 = 21;
                        }
                        break;
                    case 361658321:
                        if (str.equals("android.permission.BODY_SENSORS_BACKGROUND")) {
                            i5 = 22;
                        }
                        break;
                    case 463403621:
                        if (str.equals("android.permission.CAMERA")) {
                            i5 = 23;
                        }
                        break;
                    case 603653886:
                        if (str.equals("android.permission.WRITE_CALENDAR")) {
                            i5 = 24;
                        }
                        break;
                    case 610633091:
                        if (str.equals("android.permission.WRITE_CALL_LOG")) {
                            i5 = 25;
                        }
                        break;
                    case 691260818:
                        if (str.equals("android.permission.READ_MEDIA_AUDIO")) {
                            i5 = 26;
                        }
                        break;
                    case 710297143:
                        if (str.equals("android.permission.READ_MEDIA_VIDEO")) {
                            i5 = 27;
                        }
                        break;
                    case 784519842:
                        if (str.equals("android.permission.USE_SIP")) {
                            i5 = 28;
                        }
                        break;
                    case 970694249:
                        if (str.equals("android.permission.SCHEDULE_EXACT_ALARM")) {
                            i5 = 29;
                        }
                        break;
                    case 1166454870:
                        if (str.equals("android.permission.BLUETOOTH_ADVERTISE")) {
                            i5 = 30;
                        }
                        break;
                    case 1271781903:
                        if (str.equals("android.permission.GET_ACCOUNTS")) {
                            i5 = 31;
                        }
                        break;
                    case 1365911975:
                        if (str.equals("android.permission.WRITE_EXTERNAL_STORAGE")) {
                            i5 = 32;
                        }
                        break;
                    case 1777263169:
                        if (str.equals("android.permission.REQUEST_INSTALL_PACKAGES")) {
                            i5 = 33;
                        }
                        break;
                    case 1780337063:
                        if (str.equals("android.permission.ACTIVITY_RECOGNITION")) {
                            i5 = 34;
                        }
                        break;
                    case 1831139720:
                        if (str.equals("android.permission.RECORD_AUDIO")) {
                            i5 = 35;
                        }
                        break;
                    case 1977429404:
                        if (str.equals("android.permission.READ_CONTACTS")) {
                            i5 = 36;
                        }
                        break;
                    case 2024715147:
                        if (str.equals("android.permission.ACCESS_BACKGROUND_LOCATION")) {
                            i5 = 37;
                        }
                        break;
                    case 2062356686:
                        if (str.equals("android.permission.BLUETOOTH_SCAN")) {
                            i5 = 38;
                        }
                        break;
                    case 2114579147:
                        if (str.equals("android.permission.ACCESS_MEDIA_LOCATION")) {
                            i5 = 39;
                        }
                        break;
                    case 2133799037:
                        if (str.equals("com.android.voicemail.permission.ADD_VOICEMAIL")) {
                            i5 = 40;
                        }
                        break;
                }
                switch (i5) {
                    case 0:
                    case 8:
                    case 12:
                    case 13:
                    case 18:
                        i2 = 13;
                        break;
                    case 1:
                    case 24:
                        i2 = 0;
                        break;
                    case 2:
                        i2 = 17;
                        break;
                    case 3:
                    case 10:
                    case 17:
                    case 19:
                    case 25:
                    case 28:
                    case 40:
                        i2 = i3;
                        break;
                    case 4:
                    case 16:
                        i2 = 3;
                        break;
                    case 5:
                        i2 = 22;
                        break;
                    case 6:
                        i2 = 27;
                        break;
                    case 7:
                        i2 = 23;
                        break;
                    case 9:
                        i2 = 12;
                        break;
                    case 11:
                        i2 = 31;
                        break;
                    case 14:
                        i2 = 30;
                        break;
                    case 15:
                    case 32:
                        i2 = 15;
                        break;
                    case 20:
                        i2 = 9;
                        break;
                    case 21:
                    case 31:
                    case 36:
                        i2 = 2;
                        break;
                    case 22:
                        i2 = 35;
                        break;
                    case 23:
                        i2 = 1;
                        break;
                    case 26:
                        i2 = 33;
                        break;
                    case 27:
                        i2 = 32;
                        break;
                    case 29:
                        i2 = 34;
                        break;
                    case 30:
                        i2 = 29;
                        break;
                    case 33:
                        i2 = 24;
                        break;
                    case 34:
                        i2 = 19;
                        break;
                    case 35:
                        i2 = 7;
                        break;
                    case 37:
                        i2 = 4;
                        break;
                    case FlacConstants.STREAM_INFO_BLOCK_SIZE /* 38 */:
                        i2 = 28;
                        break;
                    case 39:
                        i2 = 18;
                        break;
                    default:
                        i2 = 20;
                        break;
                }
                if (i2 != 20) {
                    int i6 = iArr[i4];
                    if (i2 == i3) {
                        Integer num = (Integer) this.f8305e.get(8);
                        Integer numValueOf3 = Integer.valueOf(AbstractC2985x2.m11167n(this.f8303c, str, i6));
                        HashSet hashSet2 = new HashSet();
                        hashSet2.add(num);
                        hashSet2.add(numValueOf3);
                        this.f8305e.put(8, AbstractC2985x2.m11166m(hashSet2));
                    } else if (i2 == 7) {
                        if (!this.f8305e.containsKey(7)) {
                            this.f8305e.put(7, Integer.valueOf(AbstractC2985x2.m11167n(this.f8303c, str, i6)));
                        }
                        if (!this.f8305e.containsKey(14)) {
                            this.f8305e.put(14, Integer.valueOf(AbstractC2985x2.m11167n(this.f8303c, str, i6)));
                        }
                    } else if (i2 == 4) {
                        int iM11167n3 = AbstractC2985x2.m11167n(this.f8303c, str, i6);
                        if (!this.f8305e.containsKey(4)) {
                            this.f8305e.put(4, Integer.valueOf(iM11167n3));
                        }
                    } else if (i2 == 3) {
                        int iM11167n4 = AbstractC2985x2.m11167n(this.f8303c, str, i6);
                        if (Build.VERSION.SDK_INT < 29 && !this.f8305e.containsKey(4)) {
                            this.f8305e.put(4, Integer.valueOf(iM11167n4));
                        }
                        if (!this.f8305e.containsKey(5)) {
                            this.f8305e.put(5, Integer.valueOf(iM11167n4));
                        }
                        this.f8305e.put(Integer.valueOf(i2), Integer.valueOf(iM11167n4));
                    } else if (i2 == 9 || i2 == 32) {
                        this.f8305e.put(Integer.valueOf(i2), Integer.valueOf(m6372a(i2)));
                    } else if (!this.f8305e.containsKey(Integer.valueOf(i2))) {
                        this.f8305e.put(Integer.valueOf(i2), Integer.valueOf(AbstractC2985x2.m11167n(this.f8303c, str, i6)));
                    }
                }
            }
            i4++;
            i3 = 8;
        }
        int length = this.f8304d - iArr.length;
        this.f8304d = length;
        nl2 nl2Var = this.f8302b;
        if (nl2Var != null && length == 0) {
            nl2Var.f11258a.success(this.f8305e);
        }
        return true;
    }
}
