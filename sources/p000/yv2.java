package p000;

import androidx.media3.exoplayer.upstream.CmcdData;
import java.security.SecureRandom;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class yv2 {

    /* JADX INFO: renamed from: a */
    public final JSONObject f20036a;

    /* JADX INFO: renamed from: b */
    public final ou2 f20037b;

    /* JADX INFO: renamed from: c */
    public boolean f20038c;

    /* JADX INFO: renamed from: d */
    public boolean f20039d;

    /* JADX INFO: renamed from: e */
    public Long f20040e;

    public yv2(ou2 ou2Var, JSONObject jSONObject) {
        ou2Var.getClass();
        jSONObject.getClass();
        this.f20036a = jSONObject;
        if (ou2Var.f12920c == 0) {
            ou2Var.f12920c = new SecureRandom().nextInt();
        }
        this.f20037b = ou2Var;
    }

    /* JADX INFO: renamed from: a */
    public final int m11760a() {
        ou2 ou2Var = this.f20037b;
        ou2Var.getClass();
        return ou2Var.f12920c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX INFO: renamed from: b */
    public final String m11761b() {
        mw2.f10847a.getClass();
        JSONObject jSONObject = this.f20036a;
        String strOptString = 0;
        strOptString = 0;
        strOptString = 0;
        if (jSONObject != null) {
            try {
                JSONObject jSONObject2 = new JSONObject(jSONObject.getString("custom"));
                if (jSONObject2.has(CmcdData.OBJECT_TYPE_INIT_SEGMENT)) {
                    strOptString = jSONObject2.optString(CmcdData.OBJECT_TYPE_INIT_SEGMENT, null);
                } else {
                    qd2 qd2Var = qd2.f14085a;
                    qd2.m9188c(gc2.DEBUG, "Not a OneSignal formatted FCM message. No 'i' field in custom.", null);
                }
            } catch (JSONException unused) {
                qd2 qd2Var2 = qd2.f14085a;
                qd2.m9188c(gc2.DEBUG, "Not a OneSignal formatted FCM message. No 'custom' field in the JSONObject.", strOptString);
            }
        }
        return strOptString == 0 ? "" : strOptString;
    }

    public final String toString() {
        return "NotificationGenerationJob{jsonPayload=" + this.f20036a + ", isRestoring=" + this.f20038c + ", isNotificationToDisplay=" + this.f20039d + ", shownTimeStamp=" + this.f20040e + ", overriddenBodyFromExtender=null, overriddenTitleFromExtender=null, overriddenSound=null, overriddenFlags=null, orgSound=null, notification=" + this.f20037b + '}';
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public yv2(JSONObject jSONObject, mp1 mp1Var) {
        this(new ou2(jSONObject, mp1Var), jSONObject);
        jSONObject.getClass();
        mp1Var.getClass();
    }
}
