package p000;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ol2 implements MethodChannel.MethodCallHandler {

    /* JADX INFO: renamed from: a */
    public final Context f12763a;

    /* JADX INFO: renamed from: b */
    public final ja3 f12764b;

    public ol2(Context context, jg1 jg1Var, ja3 ja3Var, dg3 dg3Var) {
        this.f12763a = context;
        this.f12764b = ja3Var;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        String str = methodCall.method;
        str.getClass();
        byte b = -1;
        switch (str.hashCode()) {
            case -1544053025:
                if (str.equals("checkServiceStatus")) {
                    b = 0;
                }
                break;
            case -1017315255:
                if (str.equals("shouldShowRequestPermissionRationale")) {
                    b = 1;
                }
                break;
            case -576207927:
                if (str.equals("checkPermissionStatus")) {
                    b = 2;
                }
                break;
            case 347240634:
                if (str.equals("openAppSettings")) {
                    b = 3;
                }
                break;
            case 1669188213:
                if (str.equals("requestPermissions")) {
                    b = 4;
                }
                break;
        }
        Context context = this.f12763a;
        ja3 ja3Var = this.f12764b;
        switch (b) {
            case 0:
                int i = Integer.parseInt(methodCall.arguments.toString());
                Objects.requireNonNull(result);
                dg3.m3084a(i, context, new nl2(result), new nl2(result));
                break;
            case 1:
                int i2 = Integer.parseInt(methodCall.arguments.toString());
                Objects.requireNonNull(result);
                Activity activity = ja3Var.f8303c;
                if (activity == null) {
                    Log.d("permissions_handler", "Unable to detect current Activity.");
                    result.error("PermissionHandler.PermissionManager", "Unable to detect current Android Activity.", null);
                } else {
                    ArrayList arrayListM11157d = AbstractC2985x2.m11157d(activity, i2);
                    if (arrayListM11157d == null) {
                        Log.d("permissions_handler", "No android specific permissions needed for: " + i2);
                        result.success(Boolean.FALSE);
                    } else if (arrayListM11157d.isEmpty()) {
                        Log.d("permissions_handler", "No permissions found in manifest for: " + i2 + " no need to show request rationale");
                        result.success(Boolean.FALSE);
                    } else {
                        result.success(Boolean.valueOf(ym4.m11672E(ja3Var.f8303c, (String) arrayListM11157d.get(0))));
                    }
                }
                break;
            case 2:
                int i3 = Integer.parseInt(methodCall.arguments.toString());
                Objects.requireNonNull(result);
                result.success(Integer.valueOf(ja3Var.m6372a(i3)));
                break;
            case 3:
                Objects.requireNonNull(result);
                if (context == null) {
                    Log.d("permissions_handler", "Context cannot be null.");
                    result.error("PermissionHandler.AppSettingsManager", "Android context cannot be null.", null);
                } else {
                    try {
                        Intent intent = new Intent();
                        intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent.addCategory("android.intent.category.DEFAULT");
                        intent.setData(Uri.parse("package:" + context.getPackageName()));
                        intent.addFlags(268435456);
                        intent.addFlags(1073741824);
                        intent.addFlags(8388608);
                        context.startActivity(intent);
                        result.success(Boolean.TRUE);
                    } catch (Exception unused) {
                        result.success(Boolean.FALSE);
                        return;
                    }
                }
                break;
            case 4:
                List<Integer> list = (List) methodCall.arguments();
                Objects.requireNonNull(result);
                nl2 nl2Var = new nl2(result);
                if (ja3Var.f8304d > 0) {
                    result.error("PermissionHandler.PermissionManager", "A request for permissions is already running, please wait for it to finish before doing another request (note that you can request multiple permissions at the same time).", null);
                    break;
                } else if (ja3Var.f8303c == null) {
                    Log.d("permissions_handler", "Unable to detect current Activity.");
                    result.error("PermissionHandler.PermissionManager", "Unable to detect current Android Activity.", null);
                    break;
                } else {
                    ja3Var.f8302b = nl2Var;
                    ja3Var.f8305e = new HashMap();
                    ja3Var.f8304d = 0;
                    ArrayList arrayList = new ArrayList();
                    for (Integer num : list) {
                        if (ja3Var.m6372a(num.intValue()) != 1) {
                            ArrayList arrayListM11157d2 = AbstractC2985x2.m11157d(ja3Var.f8303c, num.intValue());
                            if (arrayListM11157d2 == null || arrayListM11157d2.isEmpty()) {
                                if (!ja3Var.f8305e.containsKey(num)) {
                                    ja3Var.f8305e.put(num, 0);
                                    if (num.intValue() != 22 || Build.VERSION.SDK_INT >= 30) {
                                        ja3Var.f8305e.put(num, 0);
                                    } else {
                                        ja3Var.f8305e.put(num, 2);
                                    }
                                }
                            } else if (num.intValue() == 16) {
                                ja3Var.m6374c(209, "android.settings.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS");
                            } else {
                                int i4 = Build.VERSION.SDK_INT;
                                if (i4 >= 30 && num.intValue() == 22) {
                                    ja3Var.m6374c(210, "android.settings.MANAGE_APP_ALL_FILES_ACCESS_PERMISSION");
                                } else if (num.intValue() == 23) {
                                    ja3Var.m6374c(211, "android.settings.action.MANAGE_OVERLAY_PERMISSION");
                                } else if (i4 >= 26 && num.intValue() == 24) {
                                    ja3Var.m6374c(212, "android.settings.MANAGE_UNKNOWN_APP_SOURCES");
                                } else if (num.intValue() == 27) {
                                    ja3Var.m6374c(213, "android.settings.NOTIFICATION_POLICY_ACCESS_SETTINGS");
                                } else if (i4 >= 31 && num.intValue() == 34) {
                                    ja3Var.m6374c(214, "android.settings.REQUEST_SCHEDULE_EXACT_ALARM");
                                } else if (num.intValue() != 37 && num.intValue() != 0) {
                                    arrayList.addAll(arrayListM11157d2);
                                    ja3Var.f8304d = arrayListM11157d2.size() + ja3Var.f8304d;
                                } else if (ja3Var.m6373b()) {
                                    arrayList.add("android.permission.WRITE_CALENDAR");
                                    arrayList.add("android.permission.READ_CALENDAR");
                                    ja3Var.f8304d += 2;
                                } else {
                                    ja3Var.f8305e.put(num, 0);
                                }
                            }
                        } else if (!ja3Var.f8305e.containsKey(num)) {
                            ja3Var.f8305e.put(num, 1);
                        }
                    }
                    if (arrayList.size() > 0) {
                        ym4.m11669B(ja3Var.f8303c, (String[]) arrayList.toArray(new String[0]), 24);
                    }
                    nl2 nl2Var2 = ja3Var.f8302b;
                    if (nl2Var2 != null && ja3Var.f8304d == 0) {
                        nl2Var2.f11258a.success(ja3Var.f8305e);
                        break;
                    }
                }
                break;
            default:
                result.notImplemented();
                break;
        }
    }
}
