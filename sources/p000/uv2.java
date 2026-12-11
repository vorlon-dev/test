package p000;

import android.R;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.onesignal.common.AndroidUtils;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC1093a;
import com.onesignal.notifications.receivers.NotificationDismissReceiver;
import io.ktor.http.LinkHeader;
import java.lang.reflect.Field;
import java.math.BigInteger;
import java.net.URL;
import java.util.Arrays;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class uv2 implements an1 {

    /* JADX INFO: renamed from: a */
    public final ck1 f17270a;

    /* JADX INFO: renamed from: b */
    public final ym1 f17271b;

    /* JADX INFO: renamed from: uv2$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C2892a {

        /* JADX INFO: renamed from: a */
        public bv2 f17272a;

        /* JADX INFO: renamed from: b */
        public boolean f17273b;

        /* JADX INFO: renamed from: c */
        public String f17274c;
    }

    public uv2(ck1 ck1Var, ym1 ym1Var) {
        ck1Var.getClass();
        ym1Var.getClass();
        this.f17270a = ck1Var;
        this.f17271b = ym1Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m10485a(JSONObject jSONObject, gy1 gy1Var, bv2 bv2Var, int i, String str) {
        jSONObject.getClass();
        try {
            JSONObject jSONObject2 = new JSONObject(jSONObject.optString("custom"));
            if (jSONObject2.has(CmcdData.OBJECT_TYPE_AUDIO_ONLY)) {
                JSONObject jSONObject3 = jSONObject2.getJSONObject(CmcdData.OBJECT_TYPE_AUDIO_ONLY);
                if (jSONObject3.has("actionButtons")) {
                    JSONArray jSONArray = jSONObject3.getJSONArray("actionButtons");
                    int length = jSONArray.length();
                    for (int i2 = 0; i2 < length; i2++) {
                        JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i2);
                        JSONObject jSONObject4 = new JSONObject(jSONObject.toString());
                        Intent intentM4348a = gy1Var.m4348a(i);
                        intentM4348a.setAction("" + i2);
                        intentM4348a.putExtra("action_button", true);
                        jSONObject4.put("actionId", jSONObjectOptJSONObject.optString(TtmlNode.ATTR_ID));
                        intentM4348a.putExtra("onesignalData", jSONObject4.toString());
                        if (str != null) {
                            intentM4348a.putExtra("summary", str);
                        } else if (jSONObject.has("grp")) {
                            intentM4348a.putExtra("grp", jSONObject.optString("grp"));
                        }
                        PendingIntent activity = PendingIntent.getActivity(gy1Var.f6234a, i, intentM4348a, 201326592);
                        int iM10497m = jSONObjectOptJSONObject.has("icon") ? m10497m(jSONObjectOptJSONObject.optString("icon")) : 0;
                        bv2Var.getClass();
                        bv2Var.f1768b.add(new xu2(jSONObjectOptJSONObject.optString("text"), iM10497m, activity));
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m10486b(C2892a c2892a, Notification notification) {
        notification.getClass();
        c2892a.getClass();
        if (c2892a.f17273b) {
            try {
                Object objNewInstance = Class.forName("android.app.MiuiNotification").newInstance();
                Field declaredField = objNewInstance.getClass().getDeclaredField("customizedIcon");
                declaredField.setAccessible(true);
                declaredField.set(objNewInstance, Boolean.TRUE);
                Field field = notification.getClass().getField("extraNotification");
                field.setAccessible(true);
                field.set(notification, objNewInstance);
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final BigInteger m10487c(JSONObject jSONObject) {
        ck1 ck1Var = this.f17270a;
        try {
            if (jSONObject.has("bgac")) {
                return new BigInteger(jSONObject.optString("bgac", null), 16);
            }
        } catch (Throwable unused) {
        }
        try {
            AndroidUtils androidUtils = AndroidUtils.f3031a;
            Context context = ((ViewTreeObserverOnGlobalLayoutListenerC1093a) ck1Var).f3046e;
            context.getClass();
            androidUtils.getClass();
            String strM2594d = AndroidUtils.m2594d(context, "onesignal_notification_accent_color", null);
            if (strM2594d != null) {
                return new BigInteger(strM2594d, 16);
            }
        } catch (Throwable unused2) {
        }
        try {
            AndroidUtils androidUtils2 = AndroidUtils.f3031a;
            Context context2 = ((ViewTreeObserverOnGlobalLayoutListenerC1093a) ck1Var).f3046e;
            context2.getClass();
            androidUtils2.getClass();
            Bundle bundleM2593c = AndroidUtils.m2593c(context2);
            String string = bundleM2593c != null ? bundleM2593c.getString("com.onesignal.NotificationAccentColor.DEFAULT") : null;
            if (string != null) {
                return new BigInteger(string, 16);
            }
        } catch (Throwable unused3) {
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public final C2892a m10488d(yv2 yv2Var) {
        int i;
        int i2;
        yv2Var.getClass();
        JSONObject jSONObject = yv2Var.f20036a;
        jSONObject.getClass();
        C2892a c2892a = new C2892a();
        String strM10458b = ((uu2) this.f17271b).m10458b(yv2Var);
        c2892a.f17274c = strM10458b;
        bv2 bv2Var = new bv2(m10492h(), strM10458b);
        String strOptString = jSONObject.optString("alert", null);
        bv2Var.m1655d(16, true);
        int iM10497m = m10497m(jSONObject.optString("sicon", null));
        if (iM10497m == 0) {
            iM10497m = m10493i();
        }
        Notification notification = bv2Var.f1765A;
        notification.icon = iM10497m;
        int i3 = 0;
        av2 av2Var = new av2(0);
        av2Var.f1126b = bv2.m1652b(strOptString);
        bv2Var.m1658g(av2Var);
        bv2Var.f1772f = bv2.m1652b(strOptString);
        notification.tickerText = bv2.m1652b(strOptString);
        if (!nz1.m7903b(jSONObject.optString(LinkHeader.Parameters.Title), "")) {
            bv2Var.f1771e = bv2.m1652b(m10498n(jSONObject));
        }
        try {
            BigInteger bigIntegerM10487c = m10487c(jSONObject);
            if (bigIntegerM10487c != null) {
                bv2Var.f1787u = bigIntegerM10487c.intValue();
            }
        } catch (Throwable unused) {
        }
        try {
            if (jSONObject.has("vis")) {
                String strOptString2 = jSONObject.optString("vis");
                strOptString2.getClass();
                i2 = Integer.parseInt(strOptString2);
            } else {
                i2 = 1;
            }
            bv2Var.f1788v = i2;
        } catch (Throwable unused2) {
        }
        Bitmap bitmapM10489e = m10489e(jSONObject.optString("licon"));
        if (bitmapM10489e == null) {
            bitmapM10489e = m10490f("ic_onesignal_large_icon_default");
        }
        Bitmap bitmapM10499o = bitmapM10489e == null ? null : m10499o(bitmapM10489e);
        if (bitmapM10499o != null) {
            c2892a.f17273b = true;
            bv2Var.m1656e(bitmapM10499o);
        }
        Bitmap bitmapM10489e2 = m10489e(jSONObject.optString("bicon", null));
        if (bitmapM10489e2 != null) {
            zu2 zu2Var = new zu2();
            IconCompat iconCompat = new IconCompat(1);
            iconCompat.f631b = bitmapM10489e2;
            zu2Var.f20752a = iconCompat;
            zu2Var.mSummaryText = bv2.m1652b(strOptString);
            zu2Var.mSummaryTextSet = true;
            bv2Var.m1658g(zu2Var);
        }
        Long l = yv2Var.f20040e;
        if (l != null) {
            try {
                notification.when = l.longValue() * 1000;
            } catch (Throwable unused3) {
            }
        }
        int iOptInt = jSONObject.optInt("pri", 6);
        vy2.f17962a.getClass();
        if (iOptInt >= 9) {
            i = 2;
        } else if (iOptInt >= 7) {
            i = 1;
        } else if (iOptInt >= 5) {
            i = 0;
        } else {
            i = iOptInt >= 3 ? -1 : -2;
        }
        bv2Var.f1776j = i;
        if (i >= 0) {
            if (jSONObject.has("ledc") && jSONObject.optInt("led", 1) == 1) {
                try {
                    notification.ledARGB = new BigInteger(jSONObject.optString("ledc"), 16).intValue();
                    notification.ledOnMS = 2000;
                    notification.ledOffMS = 5000;
                    notification.flags = (notification.flags & (-2)) | 1;
                } catch (Throwable unused4) {
                    i3 = 4;
                }
            } else {
                i3 = 4;
            }
            if (jSONObject.optInt("vib", 1) == 1) {
                if (jSONObject.has("vib_pt")) {
                    mw2.f10847a.getClass();
                    long[] jArrM7595h = mw2.m7595h(jSONObject);
                    if (jArrM7595h != null) {
                        notification.vibrate = jArrM7595h;
                    }
                } else {
                    i3 |= 2;
                }
            }
            String strOptString3 = jSONObject.optString("sound", null);
            if (!"null".equals(strOptString3) && !"nil".equals(strOptString3)) {
                mw2 mw2Var = mw2.f10847a;
                Context contextM10492h = m10492h();
                String strOptString4 = jSONObject.optString("sound", null);
                mw2Var.getClass();
                Uri uriM7593f = mw2.m7593f(contextM10492h, strOptString4);
                if (uriM7593f != null) {
                    bv2Var.m1657f(uriM7593f);
                } else {
                    i3 |= 1;
                }
            }
            bv2Var.m1654c(i3);
        }
        c2892a.f17272a = bv2Var;
        return c2892a;
    }

    /* JADX INFO: renamed from: e */
    public final Bitmap m10489e(String str) {
        if (str == null) {
            return null;
        }
        int length = str.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = nz1.m7911j(str.charAt(!z ? i : length), 32) <= 0;
            if (z) {
                if (!z2) {
                    break;
                }
                length--;
            } else if (z2) {
                i++;
            } else {
                z = true;
            }
        }
        String string = str.subSequence(i, length + 1).toString();
        if (!v74.m10604R0(string, "http://", false) && !v74.m10604R0(string, "https://", false)) {
            return m10490f(str);
        }
        try {
            return BitmapFactory.decodeStream(new URL(string).openConnection().getInputStream());
        } catch (Throwable th) {
            qd2 qd2Var = qd2.f14085a;
            qd2.m9188c(gc2.WARN, "Could not download image!", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: f */
    public final Bitmap m10490f(String str) {
        Bitmap bitmapDecodeStream;
        try {
            bitmapDecodeStream = BitmapFactory.decodeStream(m10492h().getAssets().open(str));
        } catch (Throwable unused) {
            bitmapDecodeStream = null;
        }
        if (bitmapDecodeStream != null) {
            return bitmapDecodeStream;
        }
        try {
            for (String str2 : Arrays.asList(".png", ".webp", ".jpg", ".gif", ".bmp")) {
                try {
                    bitmapDecodeStream = BitmapFactory.decodeStream(m10492h().getAssets().open(str + str2));
                } catch (Throwable unused2) {
                }
                if (bitmapDecodeStream != null) {
                    return bitmapDecodeStream;
                }
            }
            int iM10497m = m10497m(str);
            if (iM10497m != 0) {
                return BitmapFactory.decodeResource(m10491g(), iM10497m);
            }
        } catch (Throwable unused3) {
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public final Resources m10491g() {
        Context context = ((ViewTreeObserverOnGlobalLayoutListenerC1093a) this.f17270a).f3046e;
        context.getClass();
        return context.getResources();
    }

    /* JADX INFO: renamed from: h */
    public final Context m10492h() {
        Context context = ((ViewTreeObserverOnGlobalLayoutListenerC1093a) this.f17270a).f3046e;
        context.getClass();
        return context;
    }

    /* JADX INFO: renamed from: i */
    public final int m10493i() {
        int iM10494j = m10494j("ic_stat_onesignal_default");
        if (iM10494j != 0) {
            return iM10494j;
        }
        int iM10494j2 = m10494j("corona_statusbar_icon_default");
        if (iM10494j2 != 0) {
            return iM10494j2;
        }
        int iM10494j3 = m10494j("ic_os_notification_fallback_white_24dp");
        return iM10494j3 != 0 ? iM10494j3 : R.drawable.ic_popup_reminder;
    }

    /* JADX INFO: renamed from: j */
    public final int m10494j(String str) {
        Resources resourcesM10491g = m10491g();
        resourcesM10491g.getClass();
        Context context = ((ViewTreeObserverOnGlobalLayoutListenerC1093a) this.f17270a).f3046e;
        context.getClass();
        return resourcesM10491g.getIdentifier(str, "drawable", context.getPackageName());
    }

    /* JADX INFO: renamed from: k */
    public final Intent m10495k(int i) {
        Intent intentPutExtra = new Intent(m10492h(), (Class<?>) NotificationDismissReceiver.class).putExtra("androidNotificationId", i).putExtra("dismissed", true);
        intentPutExtra.getClass();
        return intentPutExtra;
    }

    /* JADX INFO: renamed from: l */
    public final PendingIntent m10496l(Intent intent, int i) {
        PendingIntent broadcast = PendingIntent.getBroadcast(m10492h(), i, intent, 201326592);
        broadcast.getClass();
        return broadcast;
    }

    /* JADX INFO: renamed from: m */
    public final int m10497m(String str) {
        if (str != null) {
            int length = str.length() - 1;
            int i = 0;
            boolean z = false;
            while (i <= length) {
                boolean z2 = nz1.m7911j(str.charAt(!z ? i : length), 32) <= 0;
                if (z) {
                    if (!z2) {
                        break;
                    }
                    length--;
                } else if (z2) {
                    i++;
                } else {
                    z = true;
                }
            }
            String string = str.subSequence(i, length + 1).toString();
            AndroidUtils.f3031a.getClass();
            if (AndroidUtils.m2598h(string)) {
                int iM10494j = m10494j(string);
                if (iM10494j != 0) {
                    return iM10494j;
                }
                try {
                    return R.drawable.class.getField(str).getInt(null);
                } catch (Throwable unused) {
                }
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: n */
    public final CharSequence m10498n(JSONObject jSONObject) {
        jSONObject.getClass();
        String strOptString = jSONObject.optString(LinkHeader.Parameters.Title, null);
        if (strOptString != null) {
            return strOptString;
        }
        CharSequence applicationLabel = m10492h().getPackageManager().getApplicationLabel(m10492h().getApplicationInfo());
        applicationLabel.getClass();
        return applicationLabel;
    }

    /* JADX INFO: renamed from: o */
    public final Bitmap m10499o(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        try {
            Resources resourcesM10491g = m10491g();
            resourcesM10491g.getClass();
            int dimension = (int) resourcesM10491g.getDimension(R.dimen.notification_large_icon_height);
            Resources resourcesM10491g2 = m10491g();
            resourcesM10491g2.getClass();
            int dimension2 = (int) resourcesM10491g2.getDimension(R.dimen.notification_large_icon_width);
            int height = bitmap.getHeight();
            int width = bitmap.getWidth();
            if (width > dimension2 || height > dimension) {
                if (height > width) {
                    dimension2 = (int) (dimension * (width / height));
                } else if (width > height) {
                    dimension = (int) (dimension2 * (height / width));
                }
                return Bitmap.createScaledBitmap(bitmap, dimension2, dimension, true);
            }
        } catch (Throwable unused) {
        }
        return bitmap;
    }
}
