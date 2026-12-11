package p000;

import android.app.NotificationChannel;
import android.app.NotificationChannelGroup;
import android.app.NotificationManager;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC1093a;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class uu2 implements ym1 {
    public static final C2890a Companion = new C2890a(null);

    /* JADX INFO: renamed from: a */
    public final ck1 f17249a;

    /* JADX INFO: renamed from: b */
    public final zl1 f17250b;

    /* JADX INFO: renamed from: c */
    public final Pattern f17251c;

    public uu2(ck1 ck1Var, zl1 zl1Var) {
        ck1Var.getClass();
        zl1Var.getClass();
        this.f17249a = ck1Var;
        this.f17250b = zl1Var;
        this.f17251c = Pattern.compile("^([A-Fa-f0-9]{8})$");
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0049  */
    /* JADX INFO: renamed from: a */
    public final String m10457a(Context context, NotificationManager notificationManager, JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2;
        JSONObject jSONObjectOptJSONObject;
        Object objOpt = jSONObject.opt("chnl");
        if (objOpt instanceof String) {
            jSONObject2 = new JSONObject((String) objOpt);
        } else {
            objOpt.getClass();
            jSONObject2 = (JSONObject) objOpt;
        }
        String strOptString = jSONObject2.optString(TtmlNode.ATTR_ID, "fcm_fallback_notification_channel");
        String str = nz1.m7903b(strOptString, "miscellaneous") ? "fcm_fallback_notification_channel" : strOptString;
        if (jSONObject2.has("langs")) {
            JSONObject jSONObject3 = jSONObject2.getJSONObject("langs");
            String strM10320a = ((u52) this.f17250b).m10320a();
            if (jSONObject3.has(strM10320a)) {
                jSONObjectOptJSONObject = jSONObject3.optJSONObject(strM10320a);
            } else {
                jSONObjectOptJSONObject = jSONObject2;
            }
        } else {
            jSONObjectOptJSONObject = jSONObject2;
        }
        jSONObjectOptJSONObject.getClass();
        String strOptString2 = jSONObjectOptJSONObject.optString("nm", "Miscellaneous");
        int iOptInt = jSONObject.optInt("pri", 6);
        vy2.f17962a.getClass();
        int i = 5;
        if (iOptInt < 9) {
            if (iOptInt >= 7) {
                i = 4;
            } else if (iOptInt >= 5) {
                i = 3;
            } else if (iOptInt >= 3) {
                i = 2;
            } else {
                i = iOptInt >= 1 ? 1 : 0;
            }
        }
        NotificationChannel notificationChannel = new NotificationChannel(str, strOptString2, i);
        notificationChannel.setDescription(jSONObjectOptJSONObject.optString("dscr", null));
        if (jSONObject2.has("grp_id")) {
            String strOptString3 = jSONObject2.optString("grp_id");
            String strOptString4 = jSONObjectOptJSONObject.optString("grp_nm");
            strOptString4.getClass();
            notificationManager.createNotificationChannelGroup(new NotificationChannelGroup(strOptString3, strOptString4));
            notificationChannel.setGroup(strOptString3);
        }
        if (jSONObject.has("ledc")) {
            String strOptString5 = jSONObject.optString("ledc");
            if (!this.f17251c.matcher(strOptString5).matches()) {
                qd2.m9189d("OneSignal LED Color Settings: ARGB Hex value incorrect format (E.g: FF9900FF)");
                strOptString5 = "FFFFFFFF";
            }
            try {
                notificationChannel.setLightColor(new BigInteger(strOptString5, 16).intValue());
            } catch (Throwable th) {
                qd2 qd2Var = qd2.f14085a;
                qd2.m9188c(gc2.WARN, "Couldn't convert ARGB Hex value to BigInteger:", th);
            }
        }
        notificationChannel.enableLights(jSONObject.optInt("led", 1) == 1);
        if (jSONObject.has("vib_pt")) {
            mw2.f10847a.getClass();
            long[] jArrM7595h = mw2.m7595h(jSONObject);
            if (jArrM7595h != null) {
                notificationChannel.setVibrationPattern(jArrM7595h);
            }
        }
        notificationChannel.enableVibration(jSONObject.optInt("vib", 1) == 1);
        if (jSONObject.has("sound")) {
            String strOptString6 = jSONObject.optString("sound", null);
            mw2.f10847a.getClass();
            Uri uriM7593f = mw2.m7593f(context, strOptString6);
            if (uriM7593f != null) {
                notificationChannel.setSound(uriM7593f, null);
            } else if ("null".equals(strOptString6) || "nil".equals(strOptString6)) {
                notificationChannel.setSound(null, null);
            }
        }
        notificationChannel.setLockscreenVisibility(jSONObject.optInt("vis", 0));
        notificationChannel.setShowBadge(jSONObject.optInt("bdg", 1) == 1);
        notificationChannel.setBypassDnd(jSONObject.optInt("bdnd", 0) == 1);
        qd2 qd2Var2 = qd2.f14085a;
        qd2.m9188c(gc2.VERBOSE, "Creating notification channel with channel:\n" + notificationChannel, null);
        try {
            notificationManager.createNotificationChannel(notificationChannel);
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
        }
        str.getClass();
        return str;
    }

    /* JADX INFO: renamed from: b */
    public final String m10458b(yv2 yv2Var) {
        yv2Var.getClass();
        if (Build.VERSION.SDK_INT < 26) {
            return "fcm_fallback_notification_channel";
        }
        Context context = ((ViewTreeObserverOnGlobalLayoutListenerC1093a) this.f17249a).f3046e;
        context.getClass();
        JSONObject jSONObject = yv2Var.f20036a;
        jSONObject.getClass();
        mw2.f10847a.getClass();
        NotificationManager notificationManagerM7592e = mw2.m7592e(context);
        if (yv2Var.f20038c) {
            notificationManagerM7592e.createNotificationChannel(new NotificationChannel("restored_OS_notifications", "Restored", 2));
            return "restored_OS_notifications";
        }
        if (jSONObject.has("oth_chnl")) {
            String strOptString = jSONObject.optString("oth_chnl");
            if (notificationManagerM7592e.getNotificationChannel(strOptString) != null) {
                strOptString.getClass();
                return strOptString;
            }
        }
        if (jSONObject.has("chnl")) {
            try {
                return m10457a(context, notificationManagerM7592e, jSONObject);
            } catch (JSONException e) {
                qd2.m9188c(gc2.ERROR, "Could not create notification channel due to JSON payload error!", e);
                return "fcm_fallback_notification_channel";
            }
        }
        NotificationChannel notificationChannel = new NotificationChannel("fcm_fallback_notification_channel", "Miscellaneous", 3);
        notificationChannel.enableLights(true);
        notificationChannel.enableVibration(true);
        notificationManagerM7592e.createNotificationChannel(notificationChannel);
        return "fcm_fallback_notification_channel";
    }

    /* JADX INFO: renamed from: c */
    public final void m10459c(JSONArray jSONArray) {
        if (Build.VERSION.SDK_INT < 26 || jSONArray == null || jSONArray.length() == 0) {
            return;
        }
        mw2 mw2Var = mw2.f10847a;
        ck1 ck1Var = this.f17249a;
        Context context = ((ViewTreeObserverOnGlobalLayoutListenerC1093a) ck1Var).f3046e;
        context.getClass();
        mw2Var.getClass();
        NotificationManager notificationManagerM7592e = mw2.m7592e(context);
        HashSet hashSet = new HashSet();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            try {
                Context context2 = ((ViewTreeObserverOnGlobalLayoutListenerC1093a) ck1Var).f3046e;
                context2.getClass();
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                jSONObject.getClass();
                hashSet.add(m10457a(context2, notificationManagerM7592e, jSONObject));
            } catch (JSONException e) {
                qd2 qd2Var = qd2.f14085a;
                qd2.m9188c(gc2.ERROR, "Could not create notification channel due to JSON payload error!", e);
            }
        }
        if (hashSet.isEmpty()) {
            return;
        }
        List<NotificationChannel> arrayList = new ArrayList<>();
        try {
            List<NotificationChannel> notificationChannels = notificationManagerM7592e.getNotificationChannels();
            notificationChannels.getClass();
            arrayList = notificationChannels;
        } catch (NullPointerException e2) {
            qd2.m9189d("Error when trying to delete notification channel: " + e2.getMessage());
        }
        Iterator<NotificationChannel> it = arrayList.iterator();
        while (it.hasNext()) {
            String id = it.next().getId();
            id.getClass();
            if (v74.m10604R0(id, "OS_", false) && !hashSet.contains(id)) {
                notificationManagerM7592e.deleteNotificationChannel(id);
            }
        }
    }

    /* JADX INFO: renamed from: uu2$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C2890a {
        public /* synthetic */ C2890a(si0 si0Var) {
            this();
        }

        private C2890a() {
        }
    }
}
