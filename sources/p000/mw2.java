package p000;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Build;
import android.service.notification.StatusBarNotification;
import com.onesignal.common.AndroidUtils;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class mw2 {

    /* JADX INFO: renamed from: a */
    public static final mw2 f10847a = new mw2();

    private mw2() {
    }

    /* JADX INFO: renamed from: a */
    public static boolean m7588a(Context context, String str) {
        NotificationChannel notificationChannel;
        context.getClass();
        try {
            if (new xx2(context).f19267b.areNotificationsEnabled()) {
                return str == null || Build.VERSION.SDK_INT < 26 || (notificationChannel = m7592e(context).getNotificationChannel(str)) == null || notificationChannel.getImportance() != 0;
            }
            return false;
        } catch (Throwable unused) {
            return true;
        }
    }

    /* JADX INFO: renamed from: b */
    public static vu2 m7589b(JSONArray jSONArray, mp1 mp1Var) {
        jSONArray.getClass();
        int length = jSONArray.length();
        int iOptInt = jSONArray.optJSONObject(0).optInt("androidNotificationId");
        ArrayList arrayList = new ArrayList();
        boolean z = true;
        JSONObject jSONObject = null;
        String strOptString = null;
        for (int i = 0; i < length; i++) {
            try {
                jSONObject = jSONArray.getJSONObject(i);
                if (strOptString == null && jSONObject.has("actionId")) {
                    strOptString = jSONObject.optString("actionId", null);
                }
                if (z) {
                    z = false;
                } else {
                    arrayList.add(new ou2(jSONObject, mp1Var));
                }
            } catch (Throwable th) {
                qd2 qd2Var = qd2.f14085a;
                qd2.m9188c(gc2.ERROR, "Error parsing JSON item " + i + '/' + length + " for callback.", th);
            }
        }
        jSONObject.getClass();
        ou2 ou2Var = new ou2(arrayList, jSONObject, iOptInt, mp1Var);
        return new vu2(ou2Var, new wu2(strOptString, ou2Var.f12931n));
    }

    /* JADX INFO: renamed from: c */
    public static StatusBarNotification[] m7590c(Context context) {
        context.getClass();
        StatusBarNotification[] statusBarNotificationArr = new StatusBarNotification[0];
        try {
            StatusBarNotification[] activeNotifications = m7592e(context).getActiveNotifications();
            activeNotifications.getClass();
            return activeNotifications;
        } catch (Throwable unused) {
            return statusBarNotificationArr;
        }
    }

    /* JADX INFO: renamed from: d */
    public static String m7591d(ou2 ou2Var) {
        String str;
        String str2 = ou2Var.f12922e;
        if ((str2 == null || str2.length() != 0) && ((str = ou2Var.f12923f) == null || str.length() != 0)) {
            return ou2Var.f12922e + " - " + ou2Var.f12923f;
        }
        String str3 = ou2Var.f12924g;
        if (str3 == null) {
            return "";
        }
        str3.getClass();
        return str3.substring(0, Math.min(10, str3.length()));
    }

    /* JADX INFO: renamed from: e */
    public static NotificationManager m7592e(Context context) {
        context.getClass();
        Object systemService = context.getSystemService("notification");
        systemService.getClass();
        return (NotificationManager) systemService;
    }

    /* JADX INFO: renamed from: f */
    public static Uri m7593f(Context context, String str) {
        int identifier;
        context.getClass();
        Resources resources = context.getResources();
        String packageName = context.getPackageName();
        AndroidUtils.f3031a.getClass();
        if (AndroidUtils.m2598h(str) && (identifier = resources.getIdentifier(str, "raw", packageName)) != 0) {
            return Uri.parse("android.resource://" + packageName + '/' + identifier);
        }
        int identifier2 = resources.getIdentifier("onesignal_default_sound", "raw", packageName);
        if (identifier2 == 0) {
            return null;
        }
        return Uri.parse("android.resource://" + packageName + '/' + identifier2);
    }

    /* JADX INFO: renamed from: g */
    public static boolean m7594g(StatusBarNotification statusBarNotification) {
        statusBarNotification.getClass();
        return (statusBarNotification.getNotification().flags & 512) != 0;
    }

    /* JADX INFO: renamed from: h */
    public static long[] m7595h(JSONObject jSONObject) {
        JSONArray jSONArray;
        jSONObject.getClass();
        try {
            Object objOpt = jSONObject.opt("vib_pt");
            if (objOpt instanceof String) {
                jSONArray = new JSONArray((String) objOpt);
            } else {
                objOpt.getClass();
                jSONArray = (JSONArray) objOpt;
            }
            long[] jArr = new long[jSONArray.length()];
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                jArr[i] = jSONArray.optLong(i);
            }
            return jArr;
        } catch (JSONException unused) {
            return null;
        }
    }
}
