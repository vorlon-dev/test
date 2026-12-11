package p000;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import androidx.media3.common.C0104C;
import com.google.firebase.messaging.FirebaseMessagingService;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class s30 {

    /* JADX INFO: renamed from: a */
    public static final AtomicInteger f15152a = new AtomicInteger((int) SystemClock.elapsedRealtime());

    /* JADX WARN: Code duplicated, block: B:131:0x0304  */
    /* JADX WARN: Code duplicated, block: B:13:0x003f  */
    /* JADX WARN: Code duplicated, block: B:224:0x015b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:228:0x02f6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x008a  */
    /* JADX WARN: Code duplicated, block: B:28:0x0091  */
    /* JADX WARN: Code duplicated, block: B:29:0x0097  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:35:0x00be  */
    /* JADX WARN: Code duplicated, block: B:67:0x017a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v101 */
    /* JADX WARN: Type inference failed for: r0v139 */
    /* JADX WARN: Type inference failed for: r0v140 */
    /* JADX INFO: renamed from: a */
    public static wx4 m9731a(FirebaseMessagingService firebaseMessagingService, kd1 kd1Var) {
        Bundle bundle;
        int identifier;
        String string;
        int identifier2;
        Uri defaultUri;
        Intent launchIntentForPackage;
        PendingIntent activity;
        Integer numValueOf;
        Long lValueOf;
        long[] jArr;
        int[] iArr;
        int i;
        try {
            ApplicationInfo applicationInfo = firebaseMessagingService.getPackageManager().getApplicationInfo(firebaseMessagingService.getPackageName(), 128);
            if (applicationInfo == null || (bundle = applicationInfo.metaData) == null) {
                bundle = Bundle.EMPTY;
            }
        } catch (PackageManager.NameNotFoundException e) {
            Log.w("FirebaseMessaging", "Couldn't get own application info: " + e);
        }
        Bundle bundle2 = bundle;
        String strM6742s = kd1Var.m6742s("gcm.n.android_channel_id");
        int i2 = 0;
        if (Build.VERSION.SDK_INT < 26) {
            strM6742s = null;
        } else {
            try {
                if (firebaseMessagingService.getPackageManager().getApplicationInfo(firebaseMessagingService.getPackageName(), 0).targetSdkVersion < 26) {
                    strM6742s = null;
                } else {
                    NotificationManager notificationManager = (NotificationManager) firebaseMessagingService.getSystemService(NotificationManager.class);
                    if (TextUtils.isEmpty(strM6742s)) {
                        strM6742s = bundle2.getString("com.google.firebase.messaging.default_notification_channel_id");
                        if (!TextUtils.isEmpty(strM6742s)) {
                            Log.w("FirebaseMessaging", "Missing Default Notification Channel metadata in AndroidManifest. Default value will be used.");
                        } else if (notificationManager.getNotificationChannel(strM6742s) == null) {
                            Log.w("FirebaseMessaging", "Notification Channel set in AndroidManifest.xml has not been created by the app. Default value will be used.");
                        }
                        strM6742s = "fcm_fallback_notification_channel";
                        if (notificationManager.getNotificationChannel("fcm_fallback_notification_channel") == null) {
                            identifier = firebaseMessagingService.getResources().getIdentifier("fcm_fallback_notification_channel_label", "string", firebaseMessagingService.getPackageName());
                            if (identifier == 0) {
                                Log.e("FirebaseMessaging", "String resource \"fcm_fallback_notification_channel_label\" is not found. Using default string channel name.");
                                string = "Misc";
                            } else {
                                string = firebaseMessagingService.getString(identifier);
                            }
                            notificationManager.createNotificationChannel(new NotificationChannel("fcm_fallback_notification_channel", string, 3));
                        }
                    } else if (notificationManager.getNotificationChannel(strM6742s) == null) {
                        Log.w("FirebaseMessaging", "Notification Channel requested (" + strM6742s + ") has not been created by the app. Manifest configuration, or default, value will be used.");
                        strM6742s = bundle2.getString("com.google.firebase.messaging.default_notification_channel_id");
                        if (!TextUtils.isEmpty(strM6742s)) {
                            Log.w("FirebaseMessaging", "Missing Default Notification Channel metadata in AndroidManifest. Default value will be used.");
                        } else if (notificationManager.getNotificationChannel(strM6742s) == null) {
                            Log.w("FirebaseMessaging", "Notification Channel set in AndroidManifest.xml has not been created by the app. Default value will be used.");
                        }
                        strM6742s = "fcm_fallback_notification_channel";
                        if (notificationManager.getNotificationChannel("fcm_fallback_notification_channel") == null) {
                            identifier = firebaseMessagingService.getResources().getIdentifier("fcm_fallback_notification_channel_label", "string", firebaseMessagingService.getPackageName());
                            if (identifier == 0) {
                                Log.e("FirebaseMessaging", "String resource \"fcm_fallback_notification_channel_label\" is not found. Using default string channel name.");
                                string = "Misc";
                            } else {
                                string = firebaseMessagingService.getString(identifier);
                            }
                            notificationManager.createNotificationChannel(new NotificationChannel("fcm_fallback_notification_channel", string, 3));
                        }
                    }
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        String packageName = firebaseMessagingService.getPackageName();
        Resources resources = firebaseMessagingService.getResources();
        PackageManager packageManager = firebaseMessagingService.getPackageManager();
        bv2 bv2Var = new bv2(firebaseMessagingService, strM6742s);
        String strM6741r = kd1Var.m6741r(resources, packageName, "gcm.n.title");
        if (!TextUtils.isEmpty(strM6741r)) {
            bv2Var.f1771e = bv2.m1652b(strM6741r);
        }
        String strM6741r2 = kd1Var.m6741r(resources, packageName, "gcm.n.body");
        if (!TextUtils.isEmpty(strM6741r2)) {
            bv2Var.f1772f = bv2.m1652b(strM6741r2);
            av2 av2Var = new av2(0);
            av2Var.f1126b = bv2.m1652b(strM6741r2);
            bv2Var.m1658g(av2Var);
        }
        String strM6742s2 = kd1Var.m6742s("gcm.n.icon");
        if (TextUtils.isEmpty(strM6742s2)) {
            identifier2 = bundle2.getInt("com.google.firebase.messaging.default_notification_icon", 0);
            if (identifier2 != 0 || !m9732b(resources, identifier2)) {
                try {
                } catch (PackageManager.NameNotFoundException e2) {
                    Log.w("FirebaseMessaging", "Couldn't get own application info: " + e2);
                }
            }
            if (identifier2 != 0 || !m9732b(resources, identifier2)) {
                identifier2 = 17301651;
            }
        } else {
            identifier2 = resources.getIdentifier(strM6742s2, "drawable", packageName);
            if ((identifier2 == 0 || !m9732b(resources, identifier2)) && ((identifier2 = resources.getIdentifier(strM6742s2, "mipmap", packageName)) == 0 || !m9732b(resources, identifier2))) {
                Log.w("FirebaseMessaging", "Icon resource " + strM6742s2 + " not found. Notification will use default icon.");
                identifier2 = bundle2.getInt("com.google.firebase.messaging.default_notification_icon", 0);
                identifier2 = identifier2 != 0 ? packageManager.getApplicationInfo(packageName, 0).icon : packageManager.getApplicationInfo(packageName, 0).icon;
                if (identifier2 != 0) {
                    identifier2 = 17301651;
                } else {
                    identifier2 = 17301651;
                }
            }
        }
        Notification notification = bv2Var.f1765A;
        notification.icon = identifier2;
        String strM6742s3 = kd1Var.m6742s("gcm.n.sound2");
        if (TextUtils.isEmpty(strM6742s3)) {
            strM6742s3 = kd1Var.m6742s("gcm.n.sound");
        }
        if (TextUtils.isEmpty(strM6742s3)) {
            defaultUri = null;
        } else if ("default".equals(strM6742s3) || resources.getIdentifier(strM6742s3, "raw", packageName) == 0) {
            defaultUri = RingtoneManager.getDefaultUri(2);
        } else {
            defaultUri = Uri.parse("android.resource://" + packageName + "/raw/" + strM6742s3);
        }
        if (defaultUri != null) {
            bv2Var.m1657f(defaultUri);
        }
        String strM6742s4 = kd1Var.m6742s("gcm.n.click_action");
        if (TextUtils.isEmpty(strM6742s4)) {
            String strM6742s5 = kd1Var.m6742s("gcm.n.link_android");
            if (TextUtils.isEmpty(strM6742s5)) {
                strM6742s5 = kd1Var.m6742s("gcm.n.link");
            }
            Uri uri = !TextUtils.isEmpty(strM6742s5) ? Uri.parse(strM6742s5) : null;
            if (uri != null) {
                launchIntentForPackage = new Intent("android.intent.action.VIEW");
                launchIntentForPackage.setPackage(packageName);
                launchIntentForPackage.setData(uri);
            } else {
                launchIntentForPackage = packageManager.getLaunchIntentForPackage(packageName);
                if (launchIntentForPackage == null) {
                    Log.w("FirebaseMessaging", "No activity found to launch app");
                }
            }
        } else {
            launchIntentForPackage = new Intent(strM6742s4);
            launchIntentForPackage.setPackage(packageName);
            launchIntentForPackage.setFlags(268435456);
        }
        AtomicInteger atomicInteger = f15152a;
        if (launchIntentForPackage == null) {
            activity = null;
        } else {
            launchIntentForPackage.addFlags(C0104C.BUFFER_FLAG_NOT_DEPENDED_ON);
            Bundle bundle3 = (Bundle) kd1Var.f9110b;
            Bundle bundle4 = new Bundle(bundle3);
            for (String str : bundle3.keySet()) {
                if (str.startsWith("google.c.") || str.startsWith("gcm.n.") || str.startsWith("gcm.notification.")) {
                    bundle4.remove(str);
                }
            }
            launchIntentForPackage.putExtras(bundle4);
            if (kd1Var.m6738o("google.c.a.e")) {
                launchIntentForPackage.putExtra("gcm.n.analytics_data", kd1Var.m6743v());
            }
            activity = PendingIntent.getActivity(firebaseMessagingService, atomicInteger.incrementAndGet(), launchIntentForPackage, 1140850688);
        }
        bv2Var.f1773g = activity;
        PendingIntent broadcast = !kd1Var.m6738o("google.c.a.e") ? null : PendingIntent.getBroadcast(firebaseMessagingService, atomicInteger.incrementAndGet(), new Intent("com.google.android.c2dm.intent.RECEIVE").setPackage(firebaseMessagingService.getPackageName()).putExtra("wrapped_intent", new Intent("com.google.firebase.messaging.NOTIFICATION_DISMISS").putExtras(kd1Var.m6743v())), 1140850688);
        if (broadcast != null) {
            notification.deleteIntent = broadcast;
        }
        String strM6742s6 = kd1Var.m6742s("gcm.n.color");
        if (TextUtils.isEmpty(strM6742s6)) {
            i = bundle2.getInt("com.google.firebase.messaging.default_notification_color", 0);
            if (i != 0) {
                numValueOf = Integer.valueOf(firebaseMessagingService.getColor(i));
            } else {
                numValueOf = null;
            }
        } else {
            try {
                numValueOf = Integer.valueOf(Color.parseColor(strM6742s6));
            } catch (IllegalArgumentException unused2) {
                Log.w("FirebaseMessaging", "Color is invalid: " + strM6742s6 + ". Notification will use default color.");
                i = bundle2.getInt("com.google.firebase.messaging.default_notification_color", 0);
                if (i != 0) {
                    try {
                        numValueOf = Integer.valueOf(firebaseMessagingService.getColor(i));
                    } catch (Resources.NotFoundException unused3) {
                        Log.w("FirebaseMessaging", "Cannot find the color resource referenced in AndroidManifest.");
                        numValueOf = null;
                    }
                } else {
                    numValueOf = null;
                }
            }
        }
        if (numValueOf != null) {
            bv2Var.f1787u = numValueOf.intValue();
        }
        bv2Var.m1655d(16, !kd1Var.m6738o("gcm.n.sticky"));
        bv2Var.f1785s = kd1Var.m6738o("gcm.n.local_only");
        String strM6742s7 = kd1Var.m6742s("gcm.n.ticker");
        if (strM6742s7 != null) {
            notification.tickerText = bv2.m1652b(strM6742s7);
        }
        Integer numM6739p = kd1Var.m6739p("gcm.n.notification_priority");
        if (numM6739p == null) {
            numM6739p = null;
        } else if (numM6739p.intValue() < -2 || numM6739p.intValue() > 2) {
            Log.w("FirebaseMessaging", "notificationPriority is invalid " + numM6739p + ". Skipping setting notificationPriority.");
            numM6739p = null;
        }
        if (numM6739p != null) {
            bv2Var.f1776j = numM6739p.intValue();
        }
        Integer numM6739p2 = kd1Var.m6739p("gcm.n.visibility");
        if (numM6739p2 == null) {
            numM6739p2 = null;
        } else if (numM6739p2.intValue() < -1 || numM6739p2.intValue() > 1) {
            Log.w("NotificationParams", "visibility is invalid: " + numM6739p2 + ". Skipping setting visibility.");
            numM6739p2 = null;
        }
        if (numM6739p2 != null) {
            bv2Var.f1788v = numM6739p2.intValue();
        }
        Integer numM6739p3 = kd1Var.m6739p("gcm.n.notification_count");
        if (numM6739p3 == null) {
            numM6739p3 = null;
        } else if (numM6739p3.intValue() < 0) {
            Log.w("FirebaseMessaging", "notificationCount is invalid: " + numM6739p3 + ". Skipping setting notificationCount.");
            numM6739p3 = null;
        }
        if (numM6739p3 != null) {
            bv2Var.f1775i = numM6739p3.intValue();
        }
        String strM6742s8 = kd1Var.m6742s("gcm.n.event_time");
        if (TextUtils.isEmpty(strM6742s8)) {
            lValueOf = null;
        } else {
            try {
                lValueOf = Long.valueOf(Long.parseLong(strM6742s8));
            } catch (NumberFormatException unused4) {
                Log.w("NotificationParams", "Couldn't parse value of " + kd1.m6735w("gcm.n.event_time") + "(" + strM6742s8 + ") into a long");
                lValueOf = null;
            }
        }
        if (lValueOf != null) {
            bv2Var.f1777k = true;
            notification.when = lValueOf.longValue();
        }
        JSONArray jSONArrayM6740q = kd1Var.m6740q("gcm.n.vibrate_timings");
        if (jSONArrayM6740q == null) {
            jArr = null;
        } else {
            try {
                if (jSONArrayM6740q.length() <= 1) {
                    throw new JSONException("vibrateTimings have invalid length");
                }
                int length = jSONArrayM6740q.length();
                jArr = new long[length];
                for (int i3 = 0; i3 < length; i3++) {
                    jArr[i3] = jSONArrayM6740q.optLong(i3);
                }
            } catch (NumberFormatException | JSONException unused5) {
                Log.w("NotificationParams", "User defined vibrateTimings is invalid: " + jSONArrayM6740q + ". Skipping setting vibrateTimings.");
                jArr = null;
            }
        }
        if (jArr != null) {
            notification.vibrate = jArr;
        }
        JSONArray jSONArrayM6740q2 = kd1Var.m6740q("gcm.n.light_settings");
        if (jSONArrayM6740q2 == null) {
            iArr = null;
        } else {
            int[] iArr2 = new int[3];
            try {
                if (jSONArrayM6740q2.length() != 3) {
                    throw new JSONException("lightSettings don't have all three fields");
                }
                int color = Color.parseColor(jSONArrayM6740q2.optString(0));
                if (color == -16777216) {
                    throw new IllegalArgumentException("Transparent color is invalid");
                }
                iArr2[0] = color;
                iArr2[1] = jSONArrayM6740q2.optInt(1);
                iArr2[2] = jSONArrayM6740q2.optInt(2);
                iArr = iArr2;
            } catch (IllegalArgumentException e3) {
                Log.w("NotificationParams", "LightSettings is invalid: " + jSONArrayM6740q2 + ". " + e3.getMessage() + ". Skipping setting LightSettings");
                iArr = null;
            } catch (JSONException unused6) {
                Log.w("NotificationParams", "LightSettings is invalid: " + jSONArrayM6740q2 + ". Skipping setting LightSettings");
                iArr = null;
            }
        }
        if (iArr != null) {
            int i4 = iArr[0];
            int i5 = iArr[1];
            int i6 = iArr[2];
            notification.ledARGB = i4;
            notification.ledOnMS = i5;
            notification.ledOffMS = i6;
            if (i5 != 0 && i6 != 0) {
                i2 = 1;
            }
            notification.flags = (notification.flags & (-2)) | i2;
        }
        boolean zM6738o = kd1Var.m6738o("gcm.n.default_sound");
        ?? r0 = zM6738o;
        if (kd1Var.m6738o("gcm.n.default_vibrate_timings")) {
            r0 = (zM6738o ? 1 : 0) | 2;
        }
        int i7 = r0;
        if (kd1Var.m6738o("gcm.n.default_light_settings")) {
            i7 = (r0 == true ? 1 : 0) | 4;
        }
        bv2Var.m1654c(i7);
        String strM6742s9 = kd1Var.m6742s("gcm.n.tag");
        if (TextUtils.isEmpty(strM6742s9)) {
            strM6742s9 = "FCM-Notification:" + SystemClock.uptimeMillis();
        }
        return new wx4(4, bv2Var, strM6742s9);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m9732b(Resources resources, int i) {
        if (Build.VERSION.SDK_INT != 26) {
            return true;
        }
        try {
            if (!(resources.getDrawable(i, null) instanceof AdaptiveIconDrawable)) {
                return true;
            }
            Log.e("FirebaseMessaging", "Adaptive icons cannot be used in notifications. Ignoring icon id: " + i);
            return false;
        } catch (Resources.NotFoundException unused) {
            Log.e("FirebaseMessaging", "Couldn't find resource " + i + ", treating it as an invalid icon");
            return false;
        }
    }
}
