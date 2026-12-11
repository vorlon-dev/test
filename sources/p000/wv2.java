package p000;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.widget.RemoteViews;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.onesignal.common.AndroidUtils;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC1093a;
import com.zen.music.zenmusic.C1261R;
import java.math.BigInteger;
import java.net.URL;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class wv2 implements bn1 {

    /* JADX INFO: renamed from: a */
    public final ck1 f18564a;

    /* JADX INFO: renamed from: b */
    public final hn1 f18565b;

    /* JADX INFO: renamed from: c */
    public final lp1 f18566c;

    /* JADX INFO: renamed from: d */
    public final an1 f18567d;

    public wv2(ck1 ck1Var, hn1 hn1Var, lp1 lp1Var, an1 an1Var) {
        ck1Var.getClass();
        hn1Var.getClass();
        lp1Var.getClass();
        an1Var.getClass();
        this.f18564a = ck1Var;
        this.f18565b = hn1Var;
        this.f18566c = lp1Var;
        this.f18567d = an1Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m11096a(JSONObject jSONObject, bv2 bv2Var) throws JSONException {
        Bitmap bitmapM11097b;
        JSONObject jSONObject2;
        String string;
        int i = Build.VERSION.SDK_INT;
        if (i >= 31) {
            String strM7629e = n32.m7629e(i, "Cannot use background images in notifications for device on version: ");
            qd2 qd2Var = qd2.f14085a;
            qd2.m9188c(gc2.VERBOSE, strM7629e, null);
            return;
        }
        String strOptString = jSONObject.optString("bg_img", null);
        if (strOptString != null) {
            JSONObject jSONObject3 = new JSONObject(strOptString);
            String strOptString2 = jSONObject3.optString("img", null);
            if (strOptString2 == null) {
                bitmapM11097b = null;
            } else {
                int length = strOptString2.length() - 1;
                int i2 = 0;
                boolean z = false;
                while (i2 <= length) {
                    boolean z2 = nz1.m7911j(strOptString2.charAt(!z ? i2 : length), 32) <= 0;
                    if (z) {
                        if (!z2) {
                            break;
                        } else {
                            length--;
                        }
                    } else if (z2) {
                        i2++;
                    } else {
                        z = true;
                    }
                }
                String string2 = strOptString2.subSequence(i2, length + 1).toString();
                if (v74.m10604R0(string2, "http://", false) || v74.m10604R0(string2, "https://", false)) {
                    try {
                        bitmapM11097b = BitmapFactory.decodeStream(new URL(string2).openConnection().getInputStream());
                    } catch (Throwable th) {
                        qd2 qd2Var2 = qd2.f14085a;
                        qd2.m9188c(gc2.WARN, "Could not download image!", th);
                        bitmapM11097b = null;
                    }
                } else {
                    bitmapM11097b = m11097b(strOptString2);
                }
            }
            jSONObject2 = jSONObject3;
        } else {
            bitmapM11097b = null;
            jSONObject2 = null;
        }
        if (bitmapM11097b == null) {
            bitmapM11097b = m11097b("onesignal_bgimage_default_image");
        }
        if (bitmapM11097b != null) {
            RemoteViews remoteViews = new RemoteViews(m11099d().getPackageName(), C1261R.layout.onesignal_bgimage_notif_layout);
            remoteViews.setTextViewText(C1261R.id.os_bgimage_notif_title, ((uv2) this.f18567d).m10498n(jSONObject));
            remoteViews.setTextViewText(C1261R.id.os_bgimage_notif_body, jSONObject.optString("alert"));
            m11101f(remoteViews, jSONObject2, C1261R.id.os_bgimage_notif_title, "tc", "onesignal_bgimage_notif_title_color");
            m11101f(remoteViews, jSONObject2, C1261R.id.os_bgimage_notif_body, "bc", "onesignal_bgimage_notif_body_color");
            if (jSONObject2 == null || !jSONObject2.has("img_align")) {
                Resources resourcesM11098c = m11098c();
                resourcesM11098c.getClass();
                Context context = ((ViewTreeObserverOnGlobalLayoutListenerC1093a) this.f18564a).f3046e;
                context.getClass();
                int identifier = resourcesM11098c.getIdentifier("onesignal_bgimage_notif_image_align", "string", context.getPackageName());
                if (identifier != 0) {
                    Resources resourcesM11098c2 = m11098c();
                    resourcesM11098c2.getClass();
                    string = resourcesM11098c2.getString(identifier);
                } else {
                    string = null;
                }
            } else {
                string = jSONObject2.getString("img_align");
            }
            if (TtmlNode.RIGHT.equals(string)) {
                remoteViews.setViewPadding(C1261R.id.os_bgimage_notif_bgimage_align_layout, -5000, 0, 0, 0);
                remoteViews.setImageViewBitmap(C1261R.id.os_bgimage_notif_bgimage_right_aligned, bitmapM11097b);
                remoteViews.setViewVisibility(C1261R.id.os_bgimage_notif_bgimage_right_aligned, 0);
                remoteViews.setViewVisibility(C1261R.id.os_bgimage_notif_bgimage, 8);
            } else {
                remoteViews.setImageViewBitmap(C1261R.id.os_bgimage_notif_bgimage, bitmapM11097b);
            }
            bv2Var.getClass();
            bv2Var.f1765A.contentView = remoteViews;
            bv2Var.m1658g(null);
        }
    }

    /* JADX INFO: renamed from: b */
    public final Bitmap m11097b(String str) {
        Bitmap bitmapDecodeStream;
        try {
            bitmapDecodeStream = BitmapFactory.decodeStream(m11099d().getAssets().open(str));
        } catch (Throwable unused) {
            bitmapDecodeStream = null;
        }
        if (bitmapDecodeStream != null) {
            return bitmapDecodeStream;
        }
        try {
            for (String str2 : Arrays.asList(".png", ".webp", ".jpg", ".gif", ".bmp")) {
                try {
                    bitmapDecodeStream = BitmapFactory.decodeStream(m11099d().getAssets().open(str + str2));
                } catch (Throwable unused2) {
                }
                if (bitmapDecodeStream != null) {
                    return bitmapDecodeStream;
                }
            }
            int iM11100e = m11100e(str);
            if (iM11100e != 0) {
                return BitmapFactory.decodeResource(m11098c(), iM11100e);
            }
        } catch (Throwable unused3) {
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final Resources m11098c() {
        Context context = ((ViewTreeObserverOnGlobalLayoutListenerC1093a) this.f18564a).f3046e;
        context.getClass();
        return context.getResources();
    }

    /* JADX INFO: renamed from: d */
    public final Context m11099d() {
        Context context = ((ViewTreeObserverOnGlobalLayoutListenerC1093a) this.f18564a).f3046e;
        context.getClass();
        return context;
    }

    /* JADX INFO: renamed from: e */
    public final int m11100e(String str) {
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
            Resources resourcesM11098c = m11098c();
            resourcesM11098c.getClass();
            Context context = ((ViewTreeObserverOnGlobalLayoutListenerC1093a) this.f18564a).f3046e;
            context.getClass();
            int identifier = resourcesM11098c.getIdentifier(string, "drawable", context.getPackageName());
            if (identifier != 0) {
                return identifier;
            }
            try {
                return R.drawable.class.getField(str).getInt(null);
            } catch (Throwable unused) {
            }
        }
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    /* JADX INFO: renamed from: f */
    public final void m11101f(RemoteViews remoteViews, JSONObject jSONObject, int i, String str, String str2) {
        Integer numValueOf;
        if (jSONObject != null) {
            try {
                if (jSONObject.has(str)) {
                    numValueOf = Integer.valueOf(new BigInteger(jSONObject.optString(str), 16).intValue());
                } else {
                    numValueOf = null;
                }
            } catch (Throwable unused) {
            }
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            remoteViews.setTextColor(i, numValueOf.intValue());
            return;
        }
        Resources resourcesM11098c = m11098c();
        resourcesM11098c.getClass();
        Context context = ((ViewTreeObserverOnGlobalLayoutListenerC1093a) this.f18564a).f3046e;
        context.getClass();
        int identifier = resourcesM11098c.getIdentifier(str2, TtmlNode.ATTR_TTS_COLOR, context.getPackageName());
        if (identifier != 0) {
            remoteViews.setTextColor(i, m11099d().getColor(identifier));
        }
    }

    /* JADX WARN: Code duplicated, block: B:81:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:82:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x025b, code lost:
    
        if (r11.m10339a(r24, r6, r7, 2, r9) == r3) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x025e, code lost:
    
        r4 = r1;
        r3 = r10;
        r1 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0285, code lost:
    
        if (r11.m10340b(r24, r10, 2, r9) == r3) goto L77;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [wv2] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, wv2] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v3, types: [wv2] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v2, types: [bv2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v3, types: [bv2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2, types: [android.net.Uri, java.lang.CharSequence, long[]] */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX INFO: renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m11102g(p000.yv2 r24, p000.z80 r25) {
        /*
            Method dump skipped, instruction units count: 767
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.wv2.m11102g(yv2, z80):java.lang.Object");
    }
}
